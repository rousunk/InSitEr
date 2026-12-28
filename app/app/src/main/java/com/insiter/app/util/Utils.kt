package com.insiter.app.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.pdf.PdfDocument
import android.graphics.pdf.PdfRenderer
import android.media.ExifInterface
import android.net.Uri
import androidx.core.content.FileProvider
import com.insiter.app.data.Building
import com.insiter.app.data.CrackRecord
import com.insiter.app.data.CrackUpdate
import com.insiter.app.data.InSitErDao
import com.insiter.app.data.InSitErDatabase
import androidx.room.withTransaction
import com.insiter.app.data.Member
import com.insiter.app.data.PhotoRecord
import com.insiter.app.data.Pour
import com.insiter.app.data.ProgressNote
import com.insiter.app.data.Reminder
import com.insiter.app.data.Sample
import com.insiter.app.data.Specimen
import com.insiter.app.R
import com.insiter.app.domain.Logic
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.UUID
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

const val BLOG_URL = "https://insiterapp.blogspot.com"
const val PRIVACY_URL = "https://insiterapp.blogspot.com/2026/12/privacy-policy.html"
const val TERMS_URL = "https://insiterapp.blogspot.com/2026/12/terms-and-conditions.html"
const val DISCLAIMER =
    "This record is for documentation only. It does not declare any site, element/member or " +
        "concrete safe or unsafe. The final decision must be taken by a qualified engineer " +
        "after proper inspection and testing."

// Light / fast / offline limits. No image or PDF library is used anywhere:
// only Android Bitmap, PdfDocument and PdfRenderer from the platform.
const val MAX_PHOTO_DIMENSION = 1920
const val PHOTO_JPEG_QUALITY = 82
const val THUMBNAIL_MAX_DIMENSION = 1024
const val CACHE_LIMIT_BYTES: Long = 50L * 1024 * 1024
const val GENERATED_LIMIT_BYTES: Long = 100L * 1024 * 1024
const val GENERATED_KEEP_FILES = 30

/**
 * Quality choice for report PDFs, images-to-PDF and compression.
 * Balanced (1600 px, JPEG 80) keeps site photos clearly readable while
 * keeping file size small; High is for close crack detail.
 */
enum class PdfQuality(
    val maxDimension: Int,
    val jpegQuality: Int,
    val pdfRenderWidth: Int
) {
    HIGH(2000, 90, 1240),
    BALANCED(1600, 80, 1240),
    SMALL(1024, 65, 850)
}

/** A generated file the UI can open in a viewer or share. */
data class OutputFile(val file: File, val mimeType: String, val label: String)

fun startOfToday(): Long {
    val c = Calendar.getInstance()
    c.set(Calendar.HOUR_OF_DAY, 0); c.set(Calendar.MINUTE, 0)
    c.set(Calendar.SECOND, 0); c.set(Calendar.MILLISECOND, 0)
    return c.timeInMillis
}

fun formatDate(ms: Long?): String {
    if (ms == null) return "-"
    return SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).format(ms)
}

/** "2026-12-28" -> start-of-day millis, or null. */
fun parseDate(text: String): Long? {
    return try {
        val parsed = SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).apply {
            isLenient = false
        }.parse(text.trim()) ?: return null
        val c = Calendar.getInstance()
        c.time = parsed
        c.set(Calendar.HOUR_OF_DAY, 0); c.set(Calendar.MINUTE, 0)
        c.set(Calendar.SECOND, 0); c.set(Calendar.MILLISECOND, 0)
        c.timeInMillis
    } catch (e: Exception) {
        null
    }
}

fun dateInputText(ms: Long): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(ms)

fun openUrl(context: Context, url: String) {
    // Learn / legal only. All site data work is offline; no in-app WebView.
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (e: Exception) {
        // No browser available; nothing else sensible to do here.
    }
}

fun photoDir(context: Context): File =
    File(context.filesDir, "photos").apply { mkdirs() }

fun fileUri(context: Context, file: File): Uri =
    FileProvider.getUriForFile(context, "com.insiter.app.fileprovider", file)

fun shareFile(context: Context, file: File, mimeType: String, title: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = mimeType
        putExtra(Intent.EXTRA_STREAM, fileUri(context, file))
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(intent, title))
}

/** Open a generated file in an external viewer (PDF reader, image viewer...). */
fun openFile(context: Context, file: File, mimeType: String): Boolean {
    return try {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(fileUri(context, file), mimeType)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(intent)
        true
    } catch (e: ActivityNotFoundException) {
        false
    } catch (e: Exception) {
        false
    }
}

/** Open a generated PDF in the phone's PDF viewer. False if none installed. */
fun openPdf(context: Context, file: File): Boolean =
    openFile(context, file, "application/pdf")

// ---------------- Bitmap helpers (sampled decode, EXIF, scale) ----------------

private fun sampleSize(width: Int, height: Int, maxDimension: Int): Int {
    var sample = 1
    val longest = maxOf(width, height)
    while (longest / (sample * 2) >= maxDimension) sample *= 2
    return sample
}

private fun scaleToMax(bitmap: Bitmap, maxDimension: Int): Bitmap {
    val longest = maxOf(bitmap.width, bitmap.height)
    if (longest <= maxDimension) return bitmap
    val ratio = maxDimension.toFloat() / longest.toFloat()
    val width = (bitmap.width * ratio).toInt().coerceAtLeast(1)
    val height = (bitmap.height * ratio).toInt().coerceAtLeast(1)
    val scaled = Bitmap.createScaledBitmap(bitmap, width, height, true)
    if (scaled != bitmap) bitmap.recycle()
    return scaled
}

private fun rotateBitmap(bitmap: Bitmap, orientation: Int): Bitmap {
    val matrix = Matrix()
    when (orientation) {
        ExifInterface.ORIENTATION_ROTATE_90 -> matrix.postRotate(90f)
        ExifInterface.ORIENTATION_ROTATE_180 -> matrix.postRotate(180f)
        ExifInterface.ORIENTATION_ROTATE_270 -> matrix.postRotate(270f)
        ExifInterface.ORIENTATION_FLIP_HORIZONTAL -> matrix.postScale(-1f, 1f)
        ExifInterface.ORIENTATION_FLIP_VERTICAL -> matrix.postScale(1f, -1f)
        else -> return bitmap
    }
    val rotated = Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    if (rotated != bitmap) bitmap.recycle()
    return rotated
}

private fun exifOrientationFile(path: String): Int = try {
    ExifInterface(path).getAttributeInt(
        ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL
    )
} catch (e: Exception) {
    ExifInterface.ORIENTATION_NORMAL
}

private fun exifOrientationUri(context: Context, uri: Uri): Int = try {
    context.contentResolver.openInputStream(uri)?.use { input ->
        ExifInterface(input).getAttributeInt(
            ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL
        )
    } ?: ExifInterface.ORIENTATION_NORMAL
} catch (e: Exception) {
    ExifInterface.ORIENTATION_NORMAL
}

/**
 * Decode a stored photo with sampling so a full camera image is never
 * loaded into memory just to show a thumbnail or embed it in a PDF.
 */
fun decodeSampledFile(path: String, maxDimension: Int): Bitmap? {
    if (path.isBlank()) return null
    return try {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(path, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
        val options = BitmapFactory.Options().apply {
            inSampleSize = sampleSize(bounds.outWidth, bounds.outHeight, maxDimension)
        }
        val decoded = BitmapFactory.decodeFile(path, options) ?: return null
        scaleToMax(rotateBitmap(decoded, exifOrientationFile(path)), maxDimension)
    } catch (e: Exception) {
        null
    } catch (e: OutOfMemoryError) {
        null
    }
}

/** Same sampled decode for a picked image Uri. */
fun decodeSampledUri(context: Context, uri: Uri, maxDimension: Int): Bitmap? {
    return try {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        context.contentResolver.openInputStream(uri)?.use { input ->
            BitmapFactory.decodeStream(input, null, bounds)
        } ?: return null
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
        val options = BitmapFactory.Options().apply {
            inSampleSize = sampleSize(bounds.outWidth, bounds.outHeight, maxDimension)
        }
        val decoded = context.contentResolver.openInputStream(uri)?.use { input ->
            BitmapFactory.decodeStream(input, null, options)
        } ?: return null
        scaleToMax(rotateBitmap(decoded, exifOrientationUri(context, uri)), maxDimension)
    } catch (e: Exception) {
        null
    } catch (e: OutOfMemoryError) {
        null
    }
}

private fun writeJpeg(bitmap: Bitmap, file: File, quality: Int): Boolean = try {
    val ok = file.outputStream().use { output ->
        val compressed = bitmap.compress(Bitmap.CompressFormat.JPEG, quality, output)
        output.flush()
        compressed
    }
    ok && file.length() > 0
} catch (e: Exception) {
    false
}

/** Atomic replace: temp file in same dir, verify, then rename over target. */
private fun atomicRename(temp: File, target: File): Boolean {
    if (!temp.exists() || temp.length() == 0L) return false
    val backup = File(target.parentFile, target.name + ".bak-" + UUID.randomUUID())
    val hadTarget = target.exists()
    if (hadTarget && !target.renameTo(backup)) return false
    if (temp.renameTo(target)) {
        backup.delete()
        return true
    }
    // Roll back: original file restored, nothing lost.
    if (hadTarget) backup.renameTo(target)
    return false
}

/** Re-encode through JPEG so embedded PDF photos carry the chosen quality. */
private fun jpegRoundTrip(bitmap: Bitmap, quality: Int): Bitmap {
    return try {
        val bytes = ByteArrayOutputStream().use { output ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, output)
            output.toByteArray()
        }
        val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        if (decoded == null) {
            bitmap
        } else {
            if (decoded != bitmap) bitmap.recycle()
            decoded
        }
    } catch (e: Throwable) {
        bitmap
    }
}

/**
 * Copy a picked photo into app-private storage, compressed:
 * max 1920 px on the long side, JPEG quality 82, EXIF rotation applied.
 * Falls back to a raw copy only if the image cannot be decoded at all,
 * so a record is never silently lost.
 */
fun copyPhotoToApp(context: Context, uri: Uri): String? {
    val dir = photoDir(context)
    val dest = File(dir, "${UUID.randomUUID()}.jpg")
    val temp = File(dir, dest.name + ".tmp")
    val bitmap = decodeSampledUri(context, uri, MAX_PHOTO_DIMENSION)
    if (bitmap != null) {
        val ok = writeJpeg(bitmap, temp, PHOTO_JPEG_QUALITY)
        bitmap.recycle()
        if (ok && atomicRename(temp, dest)) return dest.absolutePath
        temp.delete(); dest.delete()
        return null
    }
    return try {
        val copied = context.contentResolver.openInputStream(uri)?.use { input ->
            temp.outputStream().use { output -> input.copyTo(output) }
            true
        } ?: false
        if (copied && atomicRename(temp, dest)) dest.absolutePath
        else { temp.delete(); null }
    } catch (e: Exception) {
        temp.delete()
        null
    }
}

/** Empty file the system camera writes into (via FileProvider). */
fun newCameraFile(context: Context): File =
    File(photoDir(context), "${UUID.randomUUID()}.jpg")

/**
 * Compress a photo file in place (camera output, imported backup photos).
 * With onlyIfLarger, an already-small file is left untouched so repeated
 * backup imports do not keep re-encoding the same photo.
 */
fun compressPhotoFileInPlace(
    path: String,
    maxDimension: Int = MAX_PHOTO_DIMENSION,
    quality: Int = PHOTO_JPEG_QUALITY,
    onlyIfLarger: Boolean = false
): String {
    if (path.isBlank()) return path
    val file = File(path)
    if (!file.exists()) return path
    if (onlyIfLarger) {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(path, bounds)
        if (bounds.outWidth in 1..maxDimension && bounds.outHeight in 1..maxDimension) {
            return path
        }
    }
    val bitmap = decodeSampledFile(path, maxDimension) ?: return path
    val temp = File(file.parentFile, "${file.name}.tmp-${UUID.randomUUID()}.jpg")
    val ok = writeJpeg(bitmap, temp, quality)
    bitmap.recycle()
    if (!ok) {
        temp.delete()
        return path
    }
    // Verify temp decodes before touching original; replace atomically.
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeFile(temp.absolutePath, bounds)
    val valid = bounds.outWidth > 0 && bounds.outHeight > 0
    val shouldReplace = valid && (temp.length() in 1 until file.length() || !onlyIfLarger)
    if (shouldReplace) atomicRename(temp, file)
    temp.delete()
    return path
}

/** Centre-crop a stored site image to 4:3, then compress in place. */
fun rotatePhotoFile(path: String): String = try {
    val bitmap = decodeSampledFile(path, 2000) ?: return path
    val rotated = rotateBitmap(bitmap, ExifInterface.ORIENTATION_ROTATE_90)
    val file = File(path); val temp = File(file.parentFile, file.name + ".rot.tmp.jpg")
    val ok = writeJpeg(rotated, temp, 92)
    if (rotated !== bitmap) rotated.recycle()
    if (ok) atomicRename(temp, file); temp.delete()
    path
} catch (e: Throwable) { path }

fun enhancePhotoFile(path: String): String = try {
    val bitmap = decodeSampledFile(path, 2000) ?: return path
    val out = Bitmap.createBitmap(bitmap.width, bitmap.height, Bitmap.Config.ARGB_8888)
    val canvas = android.graphics.Canvas(out)
    val paint = Paint().apply {
        colorFilter = android.graphics.ColorMatrixColorFilter(
            android.graphics.ColorMatrix(floatArrayOf(
                0.45f, 0.59f, 0.11f, 0f, -28f,
                0.45f, 0.59f, 0.11f, 0f, -28f,
                0.45f, 0.59f, 0.11f, 0f, -28f,
                0f, 0f, 0f, 1f, 0f)))
    }
    canvas.drawBitmap(bitmap, 0f, 0f, paint)
    val file = File(path); val temp = File(file.parentFile, file.name + ".enh.tmp.jpg")
    val ok = writeJpeg(out, temp, 92)
    out.recycle(); bitmap.recycle()
    if (ok) atomicRename(temp, file); temp.delete()
    path
} catch (e: Throwable) { path }

fun cropPhotoCenter43(path: String): String = try {
    val bitmap = decodeSampledFile(path, 2000) ?: return path
    val target = 4f / 3f
    var w = bitmap.width; var h = bitmap.height
    if (w.toFloat() / h > target) w = (h * target).toInt() else h = (w / target).toInt()
    val cropped = android.graphics.Bitmap.createBitmap(bitmap, (bitmap.width - w) / 2, (bitmap.height - h) / 2, w, h)
    val file = File(path); val temp = File(file.parentFile, file.name + ".crop.tmp.jpg")
    val ok = writeJpeg(cropped, temp, 92)
    if (cropped !== bitmap) cropped.recycle(); bitmap.recycle()
    if (ok) atomicRename(temp, file); temp.delete()
    path
} catch (e: Throwable) { path }

/** Decode a stored photo for display (sampled thumbnail); null if unreadable. */
fun loadBitmap(path: String, maxDimension: Int = THUMBNAIL_MAX_DIMENSION): Bitmap? =
    decodeSampledFile(path, maxDimension)

// ---------------- Cache / generated-file limits ----------------

/** Keep the app cache within CACHE_LIMIT_BYTES, deleting oldest first. */
fun trimAppCache(context: Context, limitBytes: Long = CACHE_LIMIT_BYTES) {
    try {
        val files = context.cacheDir.walkTopDown().filter { it.isFile }.toList()
        var total = files.sumOf { it.length() }
        if (total <= limitBytes) return
        for (file in files.sortedBy { it.lastModified() }) {
            if (total <= limitBytes) break
            val size = file.length()
            if (file.delete()) total -= size
        }
    } catch (e: Exception) {
        // Cache trimming must never break the app.
    }
}

/**
 * Generated PDFs / compressed images can be regenerated, so keep only the
 * newest GENERATED_KEEP_FILES within GENERATED_LIMIT_BYTES.
 */
fun pruneGeneratedFiles(context: Context) {
    try {
        val dirs = listOf("pdf-tools", "compressed") // reports/ kept: report history list
            .map { File(context.filesDir, it) }.filter { it.exists() }
        val files = dirs.flatMap { dir ->
            dir.listFiles()?.filter { it.isFile } ?: emptyList()
        }.sortedByDescending { it.lastModified() }
        var keptBytes = 0L
        files.forEachIndexed { index, file ->
            keptBytes += file.length()
            if (index >= GENERATED_KEEP_FILES || keptBytes > GENERATED_LIMIT_BYTES) {
                file.delete()
            }
        }
    } catch (e: Exception) {
        // Pruning must never break the app.
    }
}

/** Total bytes used by app-private files (photos, reports, backups). */
fun appDataSizeBytes(context: Context): Long = try {
    context.filesDir.walkTopDown().filter { it.isFile }.sumOf { it.length() }
} catch (e: Exception) {
    0L
}

fun formatFileSize(bytes: Long): String = when {
    bytes < 1024 -> "$bytes B"
    bytes < 1024 * 1024 -> String.format(Locale.ENGLISH, "%.1f KB", bytes / 1024.0)
    else -> String.format(Locale.ENGLISH, "%.1f MB", bytes / (1024.0 * 1024.0))
}

private fun timeStamp(): String =
    SimpleDateFormat("yyyyMMdd-HHmmss", Locale.ENGLISH).format(System.currentTimeMillis()) +
        "-" + UUID.randomUUID().toString().take(8)

// ---------------- Site PDF report (text + compressed photos) ----------------

private sealed interface PdfBlock {
    data class Text(val text: String, val size: Float) : PdfBlock
    data class Image(val path: String, val caption: String) : PdfBlock
}

/**
 * One PDF per site. Photos (site, crack close/wide, crack updates) are
 * embedded compressed at the chosen quality, decoded one at a time so
 * memory stays low even for a site with many photos.
 */
fun generateSitePdf(
    context: Context,
    site: Building,
    members: List<Member>,
    photos: List<PhotoRecord>,
    cracks: List<CrackRecord>,
    crackUpdates: List<CrackUpdate>,
    pours: List<Pour>,
    samples: List<Sample>,
    specimens: List<Specimen>,
    progressNotes: List<ProgressNote>,
    preparedBy: String,
    quality: PdfQuality = PdfQuality.BALANCED
): File? {
    val blocks = mutableListOf<PdfBlock>()
    fun h(text: String) = blocks.add(PdfBlock.Text(text, 18f))
    fun sub(text: String) = blocks.add(PdfBlock.Text(text, 14f))
    fun body(text: String) = blocks.add(PdfBlock.Text(text, 11f))
    fun blank() = blocks.add(PdfBlock.Text("", 11f))
    fun image(path: String, caption: String) {
        if (path.isNotBlank()) blocks.add(PdfBlock.Image(path, caption))
    }

    h("InSitEr Site Report")
    body("Generated: ${formatDate(System.currentTimeMillis())}")
    body("Prepared by (typed by user, not verified): ${preparedBy.ifBlank { "-" }}")
    blank()
    sub("Site")
    body("Site name: ${site.name}")
    body("Type: ${site.type}")
    body("Address: ${site.address.ifBlank { "-" }}")
    body("Owner: ${site.ownerName.ifBlank { "-" }}")
    if (site.notes.isNotBlank()) body("Notes: ${site.notes}")
    blank()

    sub("Elements / Members (${members.size})")
    if (members.isEmpty()) body("No elements/members recorded.")
    members.forEach {
        body("- ${it.name} (${it.type})" +
            (if (it.block.isNotBlank()) ", Building: ${it.block}" else "") +
            (if (it.floor.isNotBlank()) ", Floor: ${it.floor}" else "") +
            (if (it.notes.isNotBlank()) " - ${it.notes}" else ""))
    }
    blank()

    sub("Testing: Concrete Pours and Cube Results (${pours.size})")
    if (pours.isEmpty()) body("No pours recorded.")
    pours.forEach { pour ->
        body("- ${pour.title} | Grade: ${pour.grade} | Cast: ${formatDate(pour.castingDate)}" +
            " | Elements: ${pour.membersText.ifBlank { "-" }}")
        if (pour.notes.isNotBlank()) body("  Notes: ${pour.notes}")
        samples.filter { it.pourId == pour.id }.sortedBy { it.plannedAgeDays }.forEach { sample ->
            val sampleSpecimens = specimens.filter { it.sampleId == sample.id }
            val results = sampleSpecimens.map { it.resultMpa }
            val average = Logic.cubeAverage(results)
            body("  ${sample.label} (planned ${formatDate(sample.plannedDate)}): " +
                sampleSpecimens.joinToString(", ") {
                    "${it.label} = ${it.resultMpa?.let { r -> "$r MPa" } ?: "not tested"}"
                })
            body("  Average of tested: ${average?.let { String.format(Locale.ENGLISH, "%.2f MPa", it) } ?: "-"}" +
                (if (Logic.isIncomplete(results)) " | Incomplete" else "") +
                (if (Logic.needsEngineerReview(average, pour.grade, sample.plannedAgeDays)) " | Needs engineer review" else ""))
        }
    }
    blank()

    sub("Progress Notes (${progressNotes.size})")
    if (progressNotes.isEmpty()) body("No progress notes recorded.")
    progressNotes.sortedBy { it.date }.forEach {
        body("- ${formatDate(it.date)}: ${it.note}")
    }
    blank()

    sub("Site Photo Records (${photos.size})")
    if (photos.isEmpty()) body("No site photo records.")
    photos.forEach { photo ->
        body("- ${formatDate(photo.date)}: ${photo.note.ifBlank { "Site photo" }}")
        image(photo.photoPath, "Site photo, ${formatDate(photo.date)}")
    }
    blank()

    // Simple crack report: photo preview + auto date + optional remark only.
    sub("Crack Photos (${cracks.size})")
    if (cracks.isEmpty()) body("No crack photos.")
    cracks.sortedBy { it.date }.forEach { crack ->
        body(formatDate(crack.date))
        image(crack.closePhotoPath, formatDate(crack.date))
        image(crack.widePhotoPath, formatDate(crack.date))
        val remark = crack.engineerRemark.ifBlank { crack.note }
        if (remark.isNotBlank()) body("Remark: $remark")
        crackUpdates.filter { it.crackId == crack.id }.sortedBy { it.date }.forEach { update ->
            body(formatDate(update.date))
            image(update.photoPath, formatDate(update.date))
            if (update.note.isNotBlank()) body("Remark: ${update.note}")
        }
        blank()
    }
    blank()
    sub("Disclaimer")
    body(DISCLAIMER)

    // Render with simple word wrap and pagination (A4 at 72dpi: 595 x 842).
    val document = PdfDocument()
    val paint = Paint().apply { color = Color.BLACK }
    val bitmapPaint = Paint(Paint.FILTER_BITMAP_FLAG)
    val pageWidth = 595
    val pageHeight = 842
    val margin = 40f
    val maxWidth = pageWidth - 2 * margin
    var pageNumber = 1
    var page = document.startPage(
        PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
    )
    var y = margin + 10f

    // Exact final logo (R.drawable.insiter_logo) + watermark on every page.
    val logoBitmap = BitmapFactory.decodeResource(context.resources, R.drawable.insiter_logo)
    fun drawWatermark() {
        if (logoBitmap != null) {
            page.canvas.drawBitmap(
                logoBitmap, null,
                RectF(margin, pageHeight - 34f, margin + 22f, pageHeight - 12f),
                bitmapPaint
            )
        }
        paint.textSize = 9f; paint.isFakeBoldText = false; paint.color = Color.GRAY
        page.canvas.drawText("Generated by InSitEr App", margin + 28f, pageHeight - 18f, paint)
        paint.color = Color.BLACK
    }
    fun newPage() {
        drawWatermark()
        document.finishPage(page)
        pageNumber++
        page = document.startPage(
            PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
        )
        y = margin + 10f
    }

    fun drawText(text: String, size: Float) {
        paint.textSize = size
        paint.isFakeBoldText = size >= 14f
        for (line in wrapText(text, paint, maxWidth)) {
            if (y > pageHeight - margin) newPage()
            page.canvas.drawText(line, margin, y, paint)
            y += size + 6f
        }
    }

    for (block in blocks) {
        when (block) {
            is PdfBlock.Text -> drawText(block.text, block.size)
            is PdfBlock.Image -> {
                val decoded = decodeSampledFile(block.path, quality.maxDimension)
                if (decoded == null) {
                    drawText("(${block.caption}: photo unavailable)", 11f)
                } else {
                    val bitmap = jpegRoundTrip(decoded, quality.jpegQuality)
                    var drawWidth = maxWidth
                    var drawHeight = drawWidth * bitmap.height / bitmap.width
                    val maxImageHeight = 380f
                    if (drawHeight > maxImageHeight) {
                        drawHeight = maxImageHeight
                        drawWidth = drawHeight * bitmap.width / bitmap.height
                    }
                    if (y + drawHeight + 24f > pageHeight - margin) newPage()
                    val left = margin + (maxWidth - drawWidth) / 2f
                    page.canvas.drawBitmap(
                        bitmap, null,
                        RectF(left, y, left + drawWidth, y + drawHeight),
                        bitmapPaint
                    )
                    bitmap.recycle()
                    y += drawHeight + 4f
                    drawText(block.caption, 9f)
                    y += 6f
                }
            }
        }
    }
    drawWatermark()
    document.finishPage(page)

    val dir = File(context.filesDir, "reports").apply { mkdirs() }
    val safeName = site.name.replace(Regex("[^A-Za-z0-9 ]"), "").trim()
        .replace(" ", "-").ifBlank { "site" }
    // Unique name every time: never overwrite an earlier report.
    val file = File(dir, "InSitEr-Site-Report-$safeName-${timeStamp()}.pdf")
    val temp = File(dir, file.name + ".tmp")
    return try {
        temp.outputStream().use { document.writeTo(it) }
        if (atomicRename(temp, file)) {
            pruneGeneratedFiles(context)
            file
        } else {
            temp.delete(); null
        }
    } catch (e: Exception) {
        temp.delete(); null
    } finally {
        document.close()
    }
}

private fun wrapText(text: String, paint: Paint, maxWidth: Float): List<String> {
    if (text.isEmpty()) return listOf("")
    val words = text.split(" ")
    val result = mutableListOf<String>()
    var current = ""
    for (word in words) {
        val candidate = if (current.isEmpty()) word else "$current $word"
        if (paint.measureText(candidate) <= maxWidth || current.isEmpty()) {
            current = candidate
        } else {
            result.add(current)
            current = word
        }
    }
    if (current.isNotEmpty()) result.add(current)
    return result
}

// ---------------- PDF tools: images to PDF, compress images, compress PDF ----------------

/** Selected images -> one A4 PDF, one image per page, at chosen quality. */
fun imagesToPdf(context: Context, uris: List<Uri>, quality: PdfQuality): File? {
    if (uris.isEmpty()) return null
    val document = PdfDocument()
    val paint = Paint().apply { color = Color.DKGRAY; textSize = 10f }
    val bitmapPaint = Paint(Paint.FILTER_BITMAP_FLAG)
    val pageWidth = 595
    val pageHeight = 842
    val margin = 36f
    try {
        uris.forEachIndexed { index, uri ->
            val page = document.startPage(
                PdfDocument.PageInfo.Builder(pageWidth, pageHeight, index + 1).create()
            )
            val decoded = decodeSampledUri(context, uri, quality.maxDimension)
            if (decoded == null) {
                page.canvas.drawText("Image ${index + 1} could not be read.", margin, margin + 20f, paint)
            } else {
                val bitmap = jpegRoundTrip(decoded, quality.jpegQuality)
                val maxWidth = pageWidth - 2 * margin
                val maxHeight = pageHeight - 2 * margin - 24f
                val scale = minOf(
                    maxWidth / bitmap.width.toFloat(),
                    maxHeight / bitmap.height.toFloat()
                )
                val drawWidth = bitmap.width * scale
                val drawHeight = bitmap.height * scale
                val left = (pageWidth - drawWidth) / 2f
                val top = margin + (maxHeight - drawHeight) / 2f
                page.canvas.drawBitmap(
                    bitmap, null,
                    RectF(left, top, left + drawWidth, top + drawHeight),
                    bitmapPaint
                )
                bitmap.recycle()
            }
            page.canvas.drawText(
                "InSitEr - Image ${index + 1} of ${uris.size}",
                margin, pageHeight - margin + 14f, paint
            )
            document.finishPage(page)
        }
        val dir = File(context.filesDir, "pdf-tools").apply { mkdirs() }
        val file = File(dir, "InSitEr-Images-${timeStamp()}.pdf")
        val temp = File(dir, file.name + ".tmp")
        temp.outputStream().use { document.writeTo(it) }
        if (!atomicRename(temp, file)) { temp.delete(); return null }
        pruneGeneratedFiles(context)
        return file
    } catch (e: Throwable) {
        return null
    } finally {
        try { document.close() } catch (e: Throwable) { }
    }
}

/**
 * Compress selected images at chosen quality (downscale + JPEG).
 * One image -> one JPG. Many images -> one ZIP of JPGs, easy to share.
 */
fun compressImages(context: Context, uris: List<Uri>, quality: PdfQuality): OutputFile? {
    if (uris.isEmpty()) return null
    val dir = File(context.filesDir, "compressed").apply { mkdirs() }
    val stamp = timeStamp()
    val written = mutableListOf<File>()
    try {
        uris.forEachIndexed { index, uri ->
            val bitmap = decodeSampledUri(context, uri, quality.maxDimension)
                ?: return@forEachIndexed
            val file = File(dir, "InSitEr-Image-$stamp-${index + 1}.jpg")
            val ok = writeJpeg(bitmap, file, quality.jpegQuality)
            bitmap.recycle()
            if (ok) written.add(file)
        }
        if (written.isEmpty()) return null
        if (written.size == 1) {
            pruneGeneratedFiles(context)
            return OutputFile(written[0], "image/jpeg", "Compressed image")
        }
        val zipFile = File(dir, "InSitEr-Images-$stamp.zip")
        ZipOutputStream(zipFile.outputStream()).use { zip ->
            for (file in written) {
                zip.putNextEntry(ZipEntry(file.name))
                file.inputStream().use { it.copyTo(zip) }
                zip.closeEntry()
            }
        }
        written.forEach { it.delete() }
        pruneGeneratedFiles(context)
        return OutputFile(zipFile, "application/zip", "Compressed images (ZIP)")
    } catch (e: Throwable) {
        written.forEach { it.delete() }
        return null
    }
}

/**
 * Compress an existing PDF without any library: each page is rendered
 * with PdfRenderer at the quality's width, JPEG re-encoded and written
 * into a new PDF. Trade-off, told to the user in the UI: pages become
 * images, so text is no longer selectable, and an already-small PDF may
 * not shrink further.
 */
private fun compressPdfOnce(context: Context, uri: Uri, renderWidth: Int, jpegQuality: Int): File? {
    val descriptor = try {
        context.contentResolver.openFileDescriptor(uri, "r")
    } catch (e: Exception) {
        null
    } ?: return null
    var renderer: PdfRenderer? = null
    val document = PdfDocument()
    val bitmapPaint = Paint(Paint.FILTER_BITMAP_FLAG)
    try {
        renderer = PdfRenderer(descriptor)
        if (renderer.pageCount == 0) return null
        for (index in 0 until renderer.pageCount) {
            val page = renderer.openPage(index)
            try {
                val pageWidth = page.width.coerceAtLeast(1)
                val pageHeight = page.height.coerceAtLeast(1)
                val renderHeight = (pageHeight.toFloat() * renderWidth / pageWidth)
                    .toInt().coerceAtLeast(1)
                val bitmap = Bitmap.createBitmap(
                    renderWidth, renderHeight, Bitmap.Config.ARGB_8888
                )
                bitmap.eraseColor(Color.WHITE)
                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                val compressed = jpegRoundTrip(bitmap, jpegQuality)
                val pdfPage = document.startPage(
                    PdfDocument.PageInfo.Builder(pageWidth, pageHeight, index + 1).create()
                )
                pdfPage.canvas.drawBitmap(
                    compressed, null,
                    RectF(0f, 0f, pageWidth.toFloat(), pageHeight.toFloat()),
                    bitmapPaint
                )
                document.finishPage(pdfPage)
                compressed.recycle()
                if (bitmap !== compressed && !bitmap.isRecycled) bitmap.recycle()
            } finally {
                page.close()
            }
        }
        val dir = File(context.filesDir, "pdf-tools").apply { mkdirs() }
        val file = File(dir, "InSitEr-Compressed-${timeStamp()}.pdf")
        val temp = File(dir, file.name + ".tmp")
        temp.outputStream().use { document.writeTo(it) }
        if (!atomicRename(temp, file)) { temp.delete(); return null }
        pruneGeneratedFiles(context)
        return file
    } catch (e: Throwable) {
        return null
    } finally {
        try { document.close() } catch (e: Throwable) { }
        try {
            renderer?.close()
        } catch (e: Exception) {
            // Already closed.
        }
        try {
            descriptor.close()
        } catch (e: Exception) {
            // Already closed.
        }
    }
}


/** Compress guarantee: output is always smaller than the original.
 *  Tries lower render width / JPEG quality until it shrinks; if even the
 *  smallest attempt cannot shrink it, returns null (never a bigger file). */
fun compressPdf(context: Context, uri: Uri, quality: PdfQuality): File? {
    val originalSize = try {
        context.contentResolver.query(uri, arrayOf(android.provider.OpenableColumns.SIZE),
            null, null, null)?.use { c -> if (c.moveToFirst()) c.getLong(0) else 0L } ?: 0L
    } catch (e: Exception) { 0L }
    val attempts = listOf(
        minOf(quality.pdfRenderWidth, 1240) to quality.jpegQuality,
        1000 to 62, 800 to 50, 620 to 40, 480 to 32
    ).distinct()
    var best: File? = null
    for ((w, q) in attempts) {
        val out = compressPdfOnce(context, uri, w, q) ?: continue
        if (best == null || out.length() < best!!.length()) { best?.delete(); best = out }
        else out.delete()
        if (originalSize <= 0 || best!!.length() < originalSize) return best
    }
    if (originalSize > 0 && best != null && best!!.length() >= originalSize) {
        best!!.delete(); return null
    }
    return best
}

// ---------------- Backup export / import (single ZIP: data.json + photos/) ----------------
// User-facing label is "Site": new backups write "sites" / "siteId".
// Import still accepts old backups with "buildings" / "buildingId".

suspend fun exportBackup(context: Context, dao: InSitErDao): File {
    val sites = dao.allBuildings()
    val members = dao.allMembers()
    val photos = dao.allPhotos()
    val cracks = dao.allCracks()
    val crackUpdates = dao.allCrackUpdates()
    val pours = dao.allPours()
    val samples = dao.allSamples()
    val specimens = dao.allSpecimens()
    val reminders = dao.allReminders()
    val progressNotes = dao.allProgressNotes()

    fun photoName(path: String): String = if (path.isBlank()) "" else File(path).name

    val root = JSONObject()
    root.put("app", "InSitEr")
    root.put("version", 2)
    root.put("sites", JSONArray().apply {
        sites.forEach { put(JSONObject().apply {
            put("id", it.id); put("name", it.name); put("address", it.address)
            put("type", it.type); put("ownerName", it.ownerName); put("notes", it.notes)
            put("createdAt", it.createdAt); put("pinned", it.pinned)
        }) }
    })
    root.put("members", JSONArray().apply {
        members.forEach { put(JSONObject().apply {
            put("id", it.id); put("siteId", it.buildingId); put("name", it.name)
            put("type", it.type); put("floor", it.floor); put("notes", it.notes)
            put("block", it.block)
        }) }
    })
    root.put("photos", JSONArray().apply {
        photos.forEach { put(JSONObject().apply {
            put("id", it.id); put("siteId", it.buildingId)
            put("memberId", it.memberId ?: JSONObject.NULL)
            put("photo", photoName(it.photoPath)); put("date", it.date); put("note", it.note)
        }) }
    })
    root.put("cracks", JSONArray().apply {
        cracks.forEach { put(JSONObject().apply {
            put("id", it.id); put("siteId", it.buildingId)
            put("memberId", it.memberId ?: JSONObject.NULL)
            put("title", it.title); put("location", it.location)
            put("closePhoto", photoName(it.closePhotoPath))
            put("widePhoto", photoName(it.widePhotoPath))
            put("date", it.date); put("widthMm", it.widthMm ?: JSONObject.NULL)
            put("seriousSigns", it.seriousSigns); put("note", it.note)
            put("engineerRemark", it.engineerRemark)
            put("repeatDate", it.repeatDate ?: JSONObject.NULL); put("done", it.done)
        }) }
    })
    root.put("crackUpdates", JSONArray().apply {
        crackUpdates.forEach { put(JSONObject().apply {
            put("id", it.id); put("crackId", it.crackId); put("date", it.date)
            put("note", it.note); put("widthMm", it.widthMm ?: JSONObject.NULL)
            put("photo", photoName(it.photoPath))
        }) }
    })
    root.put("pours", JSONArray().apply {
        pours.forEach { put(JSONObject().apply {
            put("id", it.id); put("siteId", it.buildingId); put("title", it.title)
            put("grade", it.grade); put("castingDate", it.castingDate)
            put("membersText", it.membersText)
            put("memberId", it.memberId ?: JSONObject.NULL); put("notes", it.notes)
        }) }
    })
    root.put("samples", JSONArray().apply {
        samples.forEach { put(JSONObject().apply {
            put("id", it.id); put("pourId", it.pourId); put("label", it.label)
            put("plannedAgeDays", it.plannedAgeDays); put("plannedDate", it.plannedDate)
        }) }
    })
    root.put("specimens", JSONArray().apply {
        specimens.forEach { put(JSONObject().apply {
            put("id", it.id); put("sampleId", it.sampleId); put("label", it.label)
            put("resultMpa", it.resultMpa ?: JSONObject.NULL)
            put("testedDate", it.testedDate ?: JSONObject.NULL)
        }) }
    })
    root.put("reminders", JSONArray().apply {
        reminders.forEach { put(JSONObject().apply {
            put("id", it.id); put("siteId", it.buildingId ?: JSONObject.NULL)
            put("title", it.title); put("date", it.date); put("note", it.note)
            put("done", it.done)
        }) }
    })
    root.put("progressNotes", JSONArray().apply {
        progressNotes.forEach { put(JSONObject().apply {
            put("id", it.id); put("siteId", it.buildingId)
            put("date", it.date); put("note", it.note)
            put("done", it.done); put("pinned", it.pinned)
        }) }
    })

    val photoPaths = (photos.map { it.photoPath } +
        cracks.flatMap { listOf(it.closePhotoPath, it.widePhotoPath) } +
        crackUpdates.map { it.photoPath }).filter { it.isNotBlank() }.distinct()

    val dir = File(context.filesDir, "backups").apply { mkdirs() }
    val file = File(dir, "InSitEr-Backup-${timeStamp()}.zip")
    val temp = File(dir, file.name + ".tmp")
    ZipOutputStream(temp.outputStream()).use { zip ->
        zip.putNextEntry(ZipEntry("data.json"))
        zip.write(root.toString().toByteArray(Charsets.UTF_8))
        zip.closeEntry()
        for (path in photoPaths) {
            val photoFile = File(path)
            if (photoFile.exists()) {
                zip.putNextEntry(ZipEntry("photos/${photoFile.name}"))
                photoFile.inputStream().use { it.copyTo(zip) }
                zip.closeEntry()
            }
        }
    }
    if (!atomicRename(temp, file)) { temp.delete(); throw IllegalStateException("Backup write failed") }
    return file
}

/**
 * Import backup safely:
 * 1) extract to staging only (existing data/photos untouched),
 * 2) validate JSON, ids, references, dates, values and photo files,
 * 3) copy photos under new unique names,
 * 4) replace DB rows in ONE transaction.
 * Any failure before step 4 leaves current data fully intact.
 */
suspend fun importBackup(context: Context, dao: InSitErDao, uri: Uri): Boolean {
    val staging = File(context.cacheDir, "import-${UUID.randomUUID()}").apply { mkdirs() }
    val copiedPhotos = mutableListOf<File>()
    try {
        var jsonText: String? = null
        val stagedPhotos = mutableMapOf<String, File>()
        var entryCount = 0
        var totalBytes = 0L
        val maxEntries = 5000
        val maxTotalBytes = 500L * 1024 * 1024
        val input = context.contentResolver.openInputStream(uri) ?: return false
        input.use {
            ZipInputStream(it).use { zip ->
                var entry = zip.nextEntry
                while (entry != null) {
                    entryCount++
                    if (entryCount > maxEntries) return false
                    val name = entry.name.replace('\\', '/')
                    when {
                        name == "data.json" -> {
                            if (jsonText != null) return false
                            val bytes = zip.readBytes()
                            totalBytes += bytes.size
                            if (totalBytes > maxTotalBytes) return false
                            jsonText = bytes.toString(Charsets.UTF_8)
                        }
                        name.startsWith("photos/") && !entry.isDirectory -> {
                            val base = File(name).name
                            // Reject zip-slip / nested paths / duplicates.
                            if (base.isBlank() || name != "photos/$base" ||
                                stagedPhotos.containsKey(base)) return false
                            val target = File(staging, base)
                            target.outputStream().use { out ->
                                val buffer = ByteArray(64 * 1024)
                                while (true) {
                                    val read = zip.read(buffer)
                                    if (read < 0) break
                                    totalBytes += read
                                    if (totalBytes > maxTotalBytes) return false
                                    out.write(buffer, 0, read)
                                }
                            }
                            if (target.length() == 0L) return false
                            stagedPhotos[base] = target
                        }
                        entry.isDirectory -> Unit
                        else -> return false // unknown entry: not our backup
                    }
                    zip.closeEntry()
                    entry = zip.nextEntry
                }
            }
        }
        val root = JSONObject(jsonText ?: return false)
        if (root.optString("app") != "InSitEr") return false
        val version = root.optInt("version", -1)
        if (version !in 1..2) return false

        fun optLongOrNull(obj: JSONObject, key: String): Long? =
            if (!obj.has(key) || obj.isNull(key)) null else obj.optLong(key)
        fun optDoubleOrNull(obj: JSONObject, key: String): Double? =
            if (!obj.has(key) || obj.isNull(key)) null else obj.optDouble(key)
        fun siteIdOf(obj: JSONObject): Long =
            if (obj.has("siteId")) obj.optLong("siteId") else obj.optLong("buildingId")
        fun siteIdOrNull(obj: JSONObject): Long? = when {
            obj.has("siteId") && !obj.isNull("siteId") -> obj.optLong("siteId")
            obj.has("buildingId") && !obj.isNull("buildingId") -> obj.optLong("buildingId")
            else -> null
        }
        fun array(key: String): JSONArray = root.optJSONArray(key) ?: JSONArray()
        fun validDate(ms: Long): Boolean = ms in 946684800000L..4102444800000L // 2000..2100
        fun validIds(ids: List<Long>): Boolean =
            ids.all { it > 0 } && ids.distinct().size == ids.size

        // Photo names referenced must exist in staging; map to new unique files later.
        val referencedPhotos = mutableSetOf<String>()
        fun photoName(name: String): String {
            if (name.isBlank()) return ""
            val base = File(name).name
            if (base != name) return "__invalid__"
            referencedPhotos.add(base)
            return base
        }

        val sites = mutableListOf<Building>()
        val sitesArray = if (root.has("sites")) array("sites") else array("buildings")
        for (i in 0 until sitesArray.length()) {
            val o = sitesArray.getJSONObject(i)
            if (o.optString("name").isBlank()) return false
            sites.add(Building(o.optLong("id"), o.optString("name"), o.optString("address"),
                o.optString("type", "House"), o.optString("ownerName"), o.optString("notes"),
                o.optLong("createdAt"), pinned = o.optBoolean("pinned")))
        }
        if (!validIds(sites.map { it.id })) return false
        val siteIds = sites.map { it.id }.toSet()

        val members = mutableListOf<Member>()
        array("members").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            members.add(Member(o.optLong("id"), siteIdOf(o), o.optString("name"),
                o.optString("type", "Room"), o.optString("floor"), o.optString("notes"),
                o.optString("block")))
        } }
        if (!validIds(members.map { it.id }) ||
            members.any { it.buildingId !in siteIds || it.name.isBlank() }) return false
        val memberIds = members.map { it.id }.toSet()
        fun memberOk(id: Long?): Boolean = id == null || id in memberIds

        // Raw photo names first; paths assigned after validation.
        data class RawPhoto(val id: Long, val siteId: Long, val memberId: Long?,
                            val photo: String, val date: Long, val note: String)
        val rawPhotos = mutableListOf<RawPhoto>()
        array("photos").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            rawPhotos.add(RawPhoto(o.optLong("id"), siteIdOf(o),
                optLongOrNull(o, "memberId"), photoName(o.optString("photo")),
                o.optLong("date"), o.optString("note")))
        } }
        if (!validIds(rawPhotos.map { it.id }) || rawPhotos.any {
                it.siteId !in siteIds || !memberOk(it.memberId) || !validDate(it.date)
            }) return false

        data class RawCrack(val o: JSONObject, val close: String, val wide: String)
        val rawCracks = mutableListOf<RawCrack>()
        array("cracks").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            rawCracks.add(RawCrack(o, photoName(o.optString("closePhoto")),
                photoName(o.optString("widePhoto"))))
        } }
        if (!validIds(rawCracks.map { it.o.optLong("id") }) || rawCracks.any {
                val o = it.o
                siteIdOf(o) !in siteIds || !memberOk(optLongOrNull(o, "memberId")) ||
                    !validDate(o.optLong("date")) ||
                    (optDoubleOrNull(o, "widthMm")?.let { w -> !(w > 0 && w.isFinite()) } == true) ||
                    (optLongOrNull(o, "repeatDate")?.let { d -> !validDate(d) } == true)
            }) return false
        val crackIds = rawCracks.map { it.o.optLong("id") }.toSet()

        data class RawUpdate(val o: JSONObject, val photo: String)
        val rawUpdates = mutableListOf<RawUpdate>()
        array("crackUpdates").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            rawUpdates.add(RawUpdate(o, photoName(o.optString("photo"))))
        } }
        if (!validIds(rawUpdates.map { it.o.optLong("id") }) || rawUpdates.any {
                it.o.optLong("crackId") !in crackIds || !validDate(it.o.optLong("date")) ||
                    (optDoubleOrNull(it.o, "widthMm")?.let { w -> !(w > 0 && w.isFinite()) } == true)
            }) return false

        val pours = mutableListOf<Pour>()
        array("pours").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            pours.add(Pour(o.optLong("id"), siteIdOf(o), o.optString("title"),
                o.optString("grade", "M25"), o.optLong("castingDate"),
                o.optString("membersText"), optLongOrNull(o, "memberId"), o.optString("notes")))
        } }
        if (!validIds(pours.map { it.id }) || pours.any {
                it.buildingId !in siteIds || !memberOk(it.memberId) ||
                    !validDate(it.castingDate) || Logic.parseGradeMpa(it.grade) == null
            }) return false
        val pourIds = pours.map { it.id }.toSet()

        val samples = mutableListOf<Sample>()
        array("samples").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            samples.add(Sample(o.optLong("id"), o.optLong("pourId"), o.optString("label"),
                o.optInt("plannedAgeDays"), o.optLong("plannedDate")))
        } }
        if (!validIds(samples.map { it.id }) || samples.any {
                it.pourId !in pourIds || it.plannedAgeDays !in 1..365 ||
                    !validDate(it.plannedDate)
            }) return false
        val sampleIds = samples.map { it.id }.toSet()

        val specimens = mutableListOf<Specimen>()
        array("specimens").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            specimens.add(Specimen(o.optLong("id"), o.optLong("sampleId"), o.optString("label"),
                optDoubleOrNull(o, "resultMpa"), optLongOrNull(o, "testedDate")))
        } }
        if (!validIds(specimens.map { it.id }) || specimens.any {
                it.sampleId !in sampleIds ||
                    (it.resultMpa != null && !Logic.isValidCubeResult(it.resultMpa)) ||
                    (it.testedDate?.let { d -> !validDate(d) } == true)
            }) return false
        // Specimen count per sample must be sane.
        if (specimens.groupBy { it.sampleId }.values.any { it.size > 20 }) return false

        val reminders = mutableListOf<Reminder>()
        array("reminders").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            reminders.add(Reminder(o.optLong("id"), siteIdOrNull(o),
                o.optString("title"), o.optLong("date"), o.optString("note"),
                o.optBoolean("done")))
        } }
        if (!validIds(reminders.map { it.id }) || reminders.any {
                (it.buildingId != null && it.buildingId !in siteIds) || !validDate(it.date)
            }) return false

        val progressNotes = mutableListOf<ProgressNote>()
        array("progressNotes").let { arr -> for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            progressNotes.add(ProgressNote(o.optLong("id"), siteIdOf(o),
                o.optLong("date"), o.optString("note"),
                o.optBoolean("done"), o.optBoolean("pinned")))
        } }
        if (!validIds(progressNotes.map { it.id }) || progressNotes.any {
                it.buildingId !in siteIds || !validDate(it.date)
            }) return false

        if (referencedPhotos.contains("__invalid__")) return false
        if (!stagedPhotos.keys.containsAll(referencedPhotos)) return false

        // Copy photos under NEW unique names: existing photos never overwritten.
        val dir = photoDir(context)
        val finalPath = mutableMapOf<String, String>()
        for (name in referencedPhotos) {
            val staged = stagedPhotos.getValue(name)
            val dest = File(dir, "${UUID.randomUUID()}.jpg")
            val temp = File(dir, dest.name + ".tmp")
            staged.inputStream().use { inp -> temp.outputStream().use { inp.copyTo(it) } }
            if (!atomicRename(temp, dest)) { temp.delete(); return false }
            copiedPhotos.add(dest)
            compressPhotoFileInPlace(dest.absolutePath, onlyIfLarger = true)
            finalPath[name] = dest.absolutePath
        }
        fun pathOf(name: String): String = if (name.isBlank()) "" else finalPath.getValue(name)

        val photos = rawPhotos.map {
            PhotoRecord(it.id, it.siteId, it.memberId, pathOf(it.photo), it.date, it.note)
        }
        val cracks = rawCracks.map { raw ->
            val o = raw.o
            CrackRecord(o.optLong("id"), siteIdOf(o), optLongOrNull(o, "memberId"),
                o.optString("title"), o.optString("location"),
                pathOf(raw.close), pathOf(raw.wide), o.optLong("date"),
                optDoubleOrNull(o, "widthMm"), o.optString("seriousSigns"),
                o.optString("note"), o.optString("engineerRemark"),
                optLongOrNull(o, "repeatDate"), o.optBoolean("done"))
        }
        val crackUpdates = rawUpdates.map { raw ->
            val o = raw.o
            CrackUpdate(o.optLong("id"), o.optLong("crackId"), o.optLong("date"),
                o.optString("note"), optDoubleOrNull(o, "widthMm"), pathOf(raw.photo))
        }

        // ONE transaction: all-or-nothing replace.
        InSitErDatabase.get(context).withTransaction {
            dao.clearReminders(); dao.clearProgressNotes()
            dao.clearSpecimens(); dao.clearSamples(); dao.clearPours()
            dao.clearCrackUpdates(); dao.clearCracks(); dao.clearPhotos(); dao.clearMembers()
            dao.clearBuildings()
            dao.insertBuildings(sites); dao.insertMembers(members); dao.insertPhotos(photos)
            dao.insertCracks(cracks); dao.insertCrackUpdates(crackUpdates); dao.insertPours(pours)
            dao.insertSamples(samples); dao.insertSpecimens(specimens); dao.insertReminders(reminders)
            dao.insertProgressNotes(progressNotes)
        }
        return true
    } catch (e: Exception) {
        copiedPhotos.forEach { it.delete() }
        return false
    } finally {
        staging.deleteRecursively()
    }
}

/** Copy a picked plan document (PDF) into app-private storage as-is. */
fun copyDocumentToApp(context: Context, uri: Uri): String? {
    val dir = photoDir(context)
    val dest = File(dir, "${UUID.randomUUID()}.pdf")
    val temp = File(dir, dest.name + ".tmp")
    return try {
        val copied = context.contentResolver.openInputStream(uri)?.use { input ->
            temp.outputStream().use { output -> input.copyTo(output) }
            true
        } ?: false
        if (copied && temp.length() in 1..(8L * 1024 * 1024) && atomicRename(temp, dest))
            dest.absolutePath
        else { temp.delete(); null }
    } catch (e: Exception) {
        temp.delete()
        null
    }
}
