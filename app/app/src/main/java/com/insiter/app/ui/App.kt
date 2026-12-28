package com.insiter.app.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import android.text.Html
import android.widget.TextView
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.insiter.app.R
import com.insiter.app.data.AppViewModel
import com.insiter.app.data.Building
import com.insiter.app.data.CrackRecord
import com.insiter.app.data.CrackUpdate
import com.insiter.app.data.Member
import com.insiter.app.data.PhotoRecord
import com.insiter.app.data.Pour
import com.insiter.app.data.ProgressNote
import com.insiter.app.data.Reminder
import com.insiter.app.data.ReportRecord
import com.insiter.app.data.Sample
import com.insiter.app.data.Specimen
import com.insiter.app.domain.Logic
import com.insiter.app.util.AppLanguage
import com.insiter.app.util.cropPhotoCenter43
import com.insiter.app.util.enhancePhotoFile
import com.insiter.app.util.hinglishText
import com.insiter.app.util.AppThemeMode
import com.insiter.app.util.BLOG_URL
import com.insiter.app.util.LEARN_ARTICLES
import com.insiter.app.util.LearnArticle
import com.insiter.app.util.DISCLAIMER
import com.insiter.app.util.OutputFile
import com.insiter.app.util.PdfQuality
import com.insiter.app.util.PRIVACY_URL
import com.insiter.app.util.TERMS_URL
import com.insiter.app.util.UiStrings
import com.insiter.app.util.appDataSizeBytes
import com.insiter.app.util.compressImages
import com.insiter.app.util.compressPdf
import com.insiter.app.util.compressPhotoFileInPlace
import com.insiter.app.util.copyDocumentToApp
import com.insiter.app.util.copyPhotoToApp
import com.insiter.app.util.dateInputText
import com.insiter.app.util.exportBackup
import com.insiter.app.util.fileUri
import com.insiter.app.util.formatDate
import com.insiter.app.util.formatFileSize
import com.insiter.app.util.generateSitePdf
import com.insiter.app.util.imagesToPdf
import com.insiter.app.util.importBackup
import com.insiter.app.util.loadBitmap
import com.insiter.app.util.newCameraFile
import com.insiter.app.util.openFile
import com.insiter.app.util.openPdf
import com.insiter.app.util.openUrl
import com.insiter.app.util.rotatePhotoFile
import com.insiter.app.util.parseDate
import com.insiter.app.util.pruneGeneratedFiles
import com.insiter.app.util.shareFile
import com.insiter.app.util.trimAppCache
import com.insiter.app.util.uiStrings
import com.insiter.app.util.startOfToday
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.util.Calendar
import java.util.Locale
import java.text.SimpleDateFormat
import org.json.JSONObject
import org.json.JSONArray

enum class Tab { HOME, SITES, FEED, IS_CODES }

/** Current language's main UI labels, provided at the app root. */
val LocalStrings = staticCompositionLocalOf { uiStrings(AppLanguage.ENGLISH) }
val LocalLanguage = staticCompositionLocalOf { AppLanguage.ENGLISH }
@Composable fun trText(en: String, hi: String): String = when (LocalLanguage.current) {
    AppLanguage.HINDI -> hi
    AppLanguage.HINGLISH -> hinglishText(hi)
    AppLanguage.ENGLISH -> en
}

fun qualityLabel(quality: PdfQuality, strings: UiStrings): String = when (quality) {
    PdfQuality.HIGH -> strings.high
    PdfQuality.BALANCED -> strings.balanced
    PdfQuality.SMALL -> strings.small
}

data class AppData(
    val buildings: List<Building>,
    val members: List<Member>,
    val photos: List<PhotoRecord>,
    val cracks: List<CrackRecord>,
    val crackUpdates: List<CrackUpdate>,
    val pours: List<Pour>,
    val samples: List<Sample>,
    val specimens: List<Specimen>,
    val reminders: List<Reminder>,
    val progressNotes: List<ProgressNote>,
    val reports: List<ReportRecord> = emptyList()
)

enum class DueKind { CUBE, CRACK, REMINDER }

data class DueItem(
    val kind: DueKind,
    val refId: Long,
    val title: String,
    val subtitle: String,
    val date: Long,
    val done: Boolean,
    val buildingId: Long?
)

fun buildDueItems(data: AppData): List<DueItem> {
    val items = mutableListOf<DueItem>()
    for (sample in data.samples) {
        val pour = data.pours.firstOrNull { it.id == sample.pourId } ?: continue
        val sampleSpecimens = data.specimens.filter { it.sampleId == sample.id }
        val done = sampleSpecimens.isNotEmpty() && sampleSpecimens.all { it.resultMpa != null }
        val buildingName = data.buildings.firstOrNull { it.id == pour.buildingId }?.name ?: ""
        items.add(
            DueItem(
                DueKind.CUBE, pour.id,
                "Cube test: ${pour.title} (${sample.label})",
                buildingName, sample.plannedDate, done, pour.buildingId
            )
        )
    }
    for (crack in data.cracks) {
        val repeat = crack.repeatDate ?: continue
        val buildingName = data.buildings.firstOrNull { it.id == crack.buildingId }?.name ?: ""
        items.add(
            DueItem(
                DueKind.CRACK, crack.id, "Crack re-check: ${crack.title}",
                buildingName, repeat, crack.done, crack.buildingId
            )
        )
    }
    for (reminder in data.reminders) {
        val buildingName = data.buildings.firstOrNull { it.id == reminder.buildingId }?.name ?: ""
        items.add(
            DueItem(
                DueKind.REMINDER, reminder.id, reminder.title,
                buildingName, reminder.date, reminder.done, reminder.buildingId
            )
        )
    }
    return items.sortedWith(compareBy({ it.done }, { it.date }))
}

val LearnArticleSaver = listSaver<LearnArticle?, String>(
    save = { a -> if (a == null) emptyList() else listOf(a.topic, a.title, a.shortTitle, a.keywords, a.url, a.imageUrl, a.published) },
    restore = { v -> if (v.isEmpty()) null else LearnArticle(v[0], v[1], v[2], v[3], v[4], v[5], v.getOrElse(6) { "" }) }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InSitErApp(vm: AppViewModel) {
    val data = AppData(
        buildings = vm.buildings.collectAsState().value,
        members = vm.members.collectAsState().value,
        photos = vm.photos.collectAsState().value,
        cracks = vm.cracks.collectAsState().value,
        crackUpdates = vm.crackUpdates.collectAsState().value,
        pours = vm.pours.collectAsState().value,
        samples = vm.samples.collectAsState().value,
        specimens = vm.specimens.collectAsState().value,
        reminders = vm.reminders.collectAsState().value,
        progressNotes = vm.progressNotes.collectAsState().value,
        reports = vm.reports.collectAsState().value
    )
    val language by vm.language.collectAsState()
    val strings = uiStrings(language)
    val splashContext = LocalContext.current
    var showSplash by remember {
        mutableStateOf(!splashContext.getSharedPreferences("insiter_ui", Context.MODE_PRIVATE)
            .getBoolean("splash_shown", false))
    }
    if (showSplash) {
        var started by remember { mutableStateOf(false) }
        val splashScale by animateFloatAsState(if (started) 1f else 0.72f, label = "splashScale")
        val splashAlpha by animateFloatAsState(if (started) 1f else 0f, label = "splashAlpha")
        fun finishSplash() {
            splashContext.getSharedPreferences("insiter_ui", Context.MODE_PRIVATE)
                .edit().putBoolean("splash_shown", true).apply()
            showSplash = false
        }
        LaunchedEffect(Unit) { started = true; delay(950); finishSplash() }
        Box(modifier = Modifier.fillMaxSize().background(Color.White)
            .clickable { finishSplash() },
            contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.graphicsLayer {
                    scaleX = splashScale; scaleY = splashScale; alpha = splashAlpha
                }) {
                Image(painter = painterResource(R.drawable.insiter_logo),
                    contentDescription = "InSitEr logo",
                    modifier = Modifier.size(112.dp).clip(RoundedCornerShape(26.dp)))
                Spacer(Modifier.height(14.dp))
                Text("InSitEr", style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold)
            }
        }
        return
    }

    var tab by rememberSaveable(stateSaver = listSaver<Tab, String>(save = { listOf(it.name) }, restore = { Tab.valueOf(it[0]) })) { mutableStateOf(Tab.HOME) }
    var buildingId by rememberSaveable { mutableStateOf<Long?>(null) }
    var dashSection by rememberSaveable { mutableStateOf("home") }
    var crackId by rememberSaveable { mutableStateOf<Long?>(null) }
    var pourId by rememberSaveable { mutableStateOf<Long?>(null) }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var showLearn by rememberSaveable { mutableStateOf(false) }
    var homeArticle by rememberSaveable(stateSaver = LearnArticleSaver) { mutableStateOf<LearnArticle?>(null) }
    var showCalculator by rememberSaveable { mutableStateOf(false) }
    var showScanner by rememberSaveable { mutableStateOf(false) }
    var feedArticle by rememberSaveable(stateSaver = LearnArticleSaver) { mutableStateOf<LearnArticle?>(null) }
    var isSelectedCode by rememberSaveable { mutableStateOf<String?>(null) }
    var isPdfUrl by rememberSaveable { mutableStateOf<String?>(null) }
    var isPdfLabel by rememberSaveable { mutableStateOf("") }
    var isPdfPage by rememberSaveable { mutableStateOf(1) }
    var localPdfPath by rememberSaveable { mutableStateOf<String?>(null) }
    var localPdfLabel by rememberSaveable { mutableStateOf("") }
    var homeSlide by rememberSaveable { mutableStateOf(0) }
    var refreshing by remember { mutableStateOf(false) }
    var headerMenu by remember { mutableStateOf(false) }
    var settingsBack by remember { mutableStateOf<(() -> Unit)?>(null) }
    var settingsTitle by remember { mutableStateOf<String?>(null) }
    var feedRefreshSignal by remember { mutableStateOf(0) }
    val context = LocalContext.current
    LaunchedEffect(refreshing) { if (refreshing) { delay(800); refreshing = false } }

    fun navClick(target: Tab) {
        val sameTab = target == tab && buildingId == null && !showSettings &&
            !showLearn && !showCalculator && !showScanner && homeArticle == null &&
            feedArticle == null && isSelectedCode == null && isPdfUrl == null
        tab = target; buildingId = null; dashSection = "home"; crackId = null
        pourId = null; showSettings = false; showLearn = false; homeArticle = null
        showCalculator = false; showScanner = false; feedArticle = null
        isSelectedCode = null; isPdfUrl = null; localPdfPath = null
        settingsBack = null; settingsTitle = null
        if (sameTab) { refreshing = true; feedRefreshSignal++ }
    }

    // Form dialogs. A null building in buildingForm with flag true means "add".
    var buildingFormOpen by remember { mutableStateOf(false) }
    var buildingFormTarget by remember { mutableStateOf<Building?>(null) }
    var photoFormBuildingId by remember { mutableStateOf<Long?>(null) }
    var photoFormOpen by remember { mutableStateOf(false) }
    var crackFormBuildingId by remember { mutableStateOf<Long?>(null) }
    var crackFormOpen by remember { mutableStateOf(false) }
    var pourFormBuildingId by remember { mutableStateOf<Long?>(null) }
    var reminderFormOpen by remember { mutableStateOf(false) }
    var reportSiteId by remember { mutableStateOf<Long?>(null) }
    var sitePhotoUpdateTarget by remember { mutableStateOf<Building?>(null) }
 
    // Keep cache/generated files within limits; site data itself is untouched.
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            trimAppCache(context)
            pruneGeneratedFiles(context)
        }
    }

    fun needSite(): Boolean = false

    fun tt(en: String, hi: String): String = when (language) {
        AppLanguage.HINDI -> hi
        AppLanguage.HINGLISH -> hinglishText(hi)
        AppLanguage.ENGLISH -> en
    }
    val isHome = homeArticle == null && feedArticle == null && isSelectedCode == null &&
        isPdfUrl == null && !showLearn && !showScanner && !showCalculator &&
        !showSettings && crackId == null && pourId == null && buildingId == null &&
        tab == Tab.HOME
    val title = when {
        showSettings -> settingsTitle ?: strings.settings
        localPdfPath != null -> localPdfLabel.ifBlank { "PDF" }
        isPdfUrl != null -> isPdfLabel.ifBlank { "IS Codes" }
        isSelectedCode != null -> isSelectedCode!!
        homeArticle != null || feedArticle != null -> tt("Blog", "ब्लॉग")
        showLearn -> strings.learn
        showScanner -> "Scanner PDF"
        showCalculator -> strings.calculator
        crackId != null -> strings.crackRecord
        pourId != null -> strings.concretePour
        buildingId != null -> when (dashSection) {
            "cracks" -> tt("Crack History", "क्रैक हिस्ट्री")
            "plans" -> tt("Add Plan", "योजना जोड़ें")
            "notes" -> tt("Notes & Tasks", "नोट्स और काम")
            "location" -> tt("Location", "स्थान")
            else -> tt("Dashboard", "डैशबोर्ड")
        }
        tab == Tab.SITES -> tt("My Sites", "मेरी साइटें")
        tab == Tab.FEED -> "Feed"
        tab == Tab.IS_CODES -> "IS Codes"
        else -> "InSitEr"
    }
    // Main bottom-tab pages (Home/Sites/Feed/IS Codes) show only the page
    // name in the header, no back button. Back arrow is for inner pages only.
    val isMainTab = homeArticle == null && feedArticle == null && isSelectedCode == null &&
        isPdfUrl == null && localPdfPath == null && !showLearn && !showScanner && !showCalculator &&
        !showSettings && crackId == null && pourId == null && buildingId == null
    val showBack = !isMainTab
    fun goBack() {
        when {
            showSettings && settingsBack != null -> settingsBack?.invoke()
            showSettings -> showSettings = false
            localPdfPath != null -> localPdfPath = null
            isPdfUrl != null -> isPdfUrl = null
            isSelectedCode != null -> isSelectedCode = null
            feedArticle != null -> feedArticle = null
            homeArticle != null -> homeArticle = null
            showLearn -> showLearn = false
            showScanner -> showScanner = false
            showCalculator -> showCalculator = false
            crackId != null -> crackId = null
            pourId != null -> pourId = null
            buildingId != null && dashSection != "home" -> dashSection = "home"
            buildingId != null -> buildingId = null
            tab != Tab.HOME -> tab = Tab.HOME
        }
    }
    BackHandler(enabled = showBack || tab != Tab.HOME) { goBack() }

    CompositionLocalProvider(LocalStrings provides strings, LocalLanguage provides language) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                windowInsets = WindowInsets.statusBars,
                title = {
                    if (isHome) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(R.drawable.insiter_logo),
                                contentDescription = "InSitEr logo",
                                modifier = Modifier.size(38.dp).clip(RoundedCornerShape(9.dp))
                            )
                            Spacer(Modifier.width(10.dp))
                            Text("InSitEr", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Text(title, fontWeight = FontWeight.Bold, maxLines = 1)
                    }
                },
                navigationIcon = {
                    if (showBack) {
                        IconButton(onClick = { goBack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.back)
                        }
                    }
                },
                actions = {
                    Box {
                        IconButton(onClick = { headerMenu = true }) {
                            Icon(Icons.Filled.MoreVert, contentDescription = tt("Options", "विकल्प"))
                        }
                        DropdownMenu(expanded = headerMenu, onDismissRequest = { headerMenu = false },
                            modifier = Modifier.width(240.dp)) {
                            DropdownMenuItem(
                                leadingIcon = { Icon(Icons.Filled.Refresh, contentDescription = null) },
                                text = { Text(tt("Refresh", "रिफ़्रेश")) },
                                onClick = { headerMenu = false; refreshing = true; feedRefreshSignal++ })
                            DropdownMenuItem(
                                leadingIcon = { Icon(Icons.Filled.Settings, contentDescription = null) },
                                text = { Text(strings.settings) },
                                onClick = { headerMenu = false; showSettings = true })
                            androidx.compose.material3.HorizontalDivider()
                            DropdownMenuItem(
                                leadingIcon = { Icon(Icons.Filled.Share, contentDescription = null) },
                                text = { Text(tt("Share App", "ऐप शेयर करें")) },
                                onClick = {
                                    headerMenu = false
                                    try {
                                        val send = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(android.content.Intent.EXTRA_TEXT,
                                                "👷🏠 InSitEr – Your site record, in your pocket.\n\n📷 Crack photos, PDF reports, document scan and IS Codes, sab ek app me.\n\n📲 Download: https://play.google.com/store/apps/details?id=com.insiter.app")
                                        }
                                        context.startActivity(android.content.Intent.createChooser(send, "Share App"))
                                    } catch (e: Throwable) { }
                                })
                        }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(windowInsets = WindowInsets.navigationBars) {
                NavigationBarItem(
                    selected = tab == Tab.HOME && !showBack,
                    onClick = { navClick(Tab.HOME) },
                    icon = { Icon(Icons.Filled.Home, contentDescription = strings.home) },
                    label = { Text(strings.home) }
                )
                NavigationBarItem(
                    selected = tab == Tab.SITES && !showBack,
                    onClick = { navClick(Tab.SITES) },
                    icon = { Icon(Icons.Filled.Apartment, contentDescription = strings.sites) },
                    label = { Text(strings.sites) }
                )
                NavigationBarItem(
                    selected = tab == Tab.FEED && !showBack,
                    onClick = { navClick(Tab.FEED) },
                    icon = { Icon(Icons.Filled.MenuBook, contentDescription = "Feed") },
                    label = { Text("Feed") }
                )
                NavigationBarItem(
                    selected = tab == Tab.IS_CODES && !showBack,
                    onClick = { navClick(Tab.IS_CODES) },
                    icon = { Icon(Icons.Filled.Assignment, contentDescription = "IS Codes") },
                    label = { Text("IS Codes") }
                )
            }
        }
    ) { padding ->
        val pullY by animateFloatAsState(if (refreshing) 90f else 0f, label = "pullRefresh")
        Box(modifier = Modifier.padding(padding).fillMaxSize()
            .graphicsLayer { translationY = pullY }) {
            when {
                showSettings -> SettingsScreen(
                    vm,
                    onOpenLearn = { showSettings = false; showLearn = true },
                    onSubNav = { back, subTitle -> settingsBack = back; settingsTitle = subTitle }
                )
                localPdfPath != null -> IsPdfScreen("", localPdfLabel, 1, localPdfPath)
                isPdfUrl != null -> IsPdfScreen(isPdfUrl!!, isPdfLabel, isPdfPage)
                feedArticle != null -> ArticleScreen(feedArticle!!) { feedArticle = null }
                homeArticle != null -> ArticleScreen(homeArticle!!) { homeArticle = null }
                showScanner -> ReportsScreen(vm, data, reportSiteId,
                    onOpenPdf = { path, label -> localPdfPath = path; localPdfLabel = label }) {
                    showScanner = false; reportSiteId = null
                }
                showLearn -> LearnScreen(feedArticle, { feedArticle = it }, feedRefreshSignal)
                showCalculator -> CalculatorScreen { showCalculator = false }
                crackId != null -> {
                    val crack = data.cracks.firstOrNull { it.id == crackId }
                    if (crack == null) crackId = null
                    else CrackDetailScreen(vm, data, crack) { crackId = null }
                }
                pourId != null -> {
                    val pour = data.pours.firstOrNull { it.id == pourId }
                    if (pour == null) pourId = null
                    else PourDetailScreen(vm, data, pour) { pourId = null }
                }
                buildingId != null -> {
                    val building = data.buildings.firstOrNull { it.id == buildingId }
                    if (building == null) buildingId = null
                    else SiteDetailScreen(
                        vm, data, building,
                        onRenameSite = { buildingFormTarget = building; buildingFormOpen = true },
                        onAddPhoto = { photoFormBuildingId = building.id; photoFormOpen = true },
                        onUpdateSitePhoto = { sitePhotoUpdateTarget = building },
                        onAddCrack = { crackFormBuildingId = building.id; crackFormOpen = true },
                        onAddPour = { pourFormBuildingId = building.id },
                        onOpenCrack = { crackId = it },
                        onOpenPour = { pourId = it },
                        onOpenReports = { reportSiteId = building.id; showScanner = true },
                        dashSection = dashSection,
                        onDashSection = { dashSection = it },
                        onBack = { buildingId = null }
                    )
                }
                tab == Tab.HOME -> HomeScreen(
                    data = data,
                    onAddSite = { buildingFormTarget = null; buildingFormOpen = true },
                    onSitePhoto = { crackFormBuildingId = null; crackFormOpen = true },
                    onCrackPhoto = { crackFormBuildingId = null; crackFormOpen = true },
                    onMySites = { tab = Tab.SITES },
                    onOpenDue = { tab = Tab.SITES },
                    onOpenReports = { showScanner = true },
                    onOpenLearn = { showLearn = true },
                    onOpenIsCodes = { tab = Tab.IS_CODES },
                    onOpenCalculator = { showCalculator = true },
                    onOpenSite = { dashSection = "home"; buildingId = it },
                    onOpenArticle = { homeArticle = it },
                    homeSlide = homeSlide,
                    onHomeSlide = { homeSlide = it },
                    feedRefreshSignal = feedRefreshSignal
                )
                tab == Tab.SITES -> SitesScreen(
                    data = data,
                    onAddSite = { buildingFormTarget = null; buildingFormOpen = true },
                    onOpenSite = { dashSection = "home"; buildingId = it },
                    onRenameSite = { site ->
                        buildingFormTarget = site; buildingFormOpen = true
                    },
                    onDeleteSite = { site -> vm.deleteBuilding(site) },
                    onTogglePin = { site -> vm.saveBuilding(site.copy(pinned = !site.pinned)) }
                )
                tab == Tab.FEED -> LearnScreen(feedArticle, { feedArticle = it }, feedRefreshSignal)
                tab == Tab.IS_CODES -> IsCodesScreen(isSelectedCode, { isSelectedCode = it }) { url, label, page ->
                    isPdfUrl = url; isPdfLabel = label; isPdfPage = page
                }
            }
            if (refreshing) LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter),
                color = BrandOrange
            )
        }
    }

    if (buildingFormOpen) {
        SiteFormDialog(
            existing = buildingFormTarget,
            onDismiss = { buildingFormOpen = false },
            onSave = { vm.saveBuilding(it); buildingFormOpen = false; showToast(context, tt("Site saved", "साइट सेव हो गई")) }
        )
    }
    if (photoFormOpen) {
        PhotoFormDialog(
            data = data, presetBuildingId = photoFormBuildingId,
            onDismiss = { photoFormOpen = false },
            onSave = { vm.addPhoto(it); photoFormOpen = false; showToast(context, tt("Plan saved", "योजना सेव हो गई")) }
        )
    }
    sitePhotoUpdateTarget?.let { target ->
        SitePhotoUpdateDialog(
            building = target,
            onDismiss = { sitePhotoUpdateTarget = null },
            onSave = { path ->
                vm.saveBuilding(target.copy(photoPath = path))
                sitePhotoUpdateTarget = null
                showToast(context, tt("Site photo saved", "साइट फ़ोटो सेव हो गई"))
            }
        )
    }
    if (crackFormOpen) {
        CrackFormDialog(
            data = data, presetBuildingId = crackFormBuildingId,
            onAddSite = { crackFormOpen = false; buildingFormTarget = null; buildingFormOpen = true },
            onDismiss = { crackFormOpen = false },
            onSave = { vm.saveCrack(it); crackFormOpen = false; showToast(context, tt("Crack photo saved", "क्रैक फ़ोटो सेव हो गई")) }
        )
    }
    pourFormBuildingId?.let { presetId ->
        PourFormDialog(
            data = data, presetBuildingId = presetId,
            onDismiss = { pourFormBuildingId = null },
            onSave = { vm.addPourWithSamples(it); pourFormBuildingId = null }
        )
    }
    if (reminderFormOpen) {
        ReminderFormDialog(
            data = data,
            onDismiss = { reminderFormOpen = false },
            onSave = { vm.saveReminder(it); reminderFormOpen = false; showToast(context, tt("Saved", "सेव हो गया")) }
        )
    }
    } // CompositionLocalProvider
}

// ---------------- Shared small composables ----------------

@Composable
fun SectionTitle(text: String) {
    Text(
        text, style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun EmptyText(text: String) {
    Text(text, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 4.dp))
}

private object ThumbCache {
    private val map = LinkedHashMap<String, Bitmap>(16, 0.75f, true)
    private var bytes = 0L
    @Synchronized fun get(key: String): Bitmap? = map[key]?.takeIf { !it.isRecycled }
    @Synchronized fun put(key: String, bmp: Bitmap) {
        map.put(key, bmp)?.let { bytes -= it.byteCount }
        bytes += bmp.byteCount
        val it = map.entries.iterator()
        while (bytes > 24L * 1024 * 1024 && it.hasNext()) {
            val e = it.next(); if (e.key == key) continue
            bytes -= e.value.byteCount; it.remove()
        }
    }
}

@Composable
fun PhotoThumb(path: String, modifier: Modifier = Modifier, version: Int = 0,
               maxDimension: Int = 768) {
    // Decode background me, size limited, cache bounded: list scroll par
    // main thread block / OOM crash nahi hoga. version badalne par
    // enhance/rotate/crop ke baad nayi photo dikhegi.
    val key = path + "|" + version + "|" + maxDimension
    var bitmap by remember(key) { mutableStateOf(ThumbCache.get(key)) }
    LaunchedEffect(key) {
        if (bitmap == null) {
            bitmap = withContext(Dispatchers.IO) {
                try { loadBitmap(path, maxDimension)?.also { ThumbCache.put(key, it) } }
                catch (e: Throwable) { null }
            }
        }
    }
    val bmp = bitmap
    if (bmp != null && !bmp.isRecycled) {
        Image(bitmap = bmp.asImageBitmap(), contentDescription = "Photo",
            contentScale = ContentScale.Crop, modifier = modifier)
    } else {
        Box(modifier = modifier.background(Color(0xFFE3F0FB)))
    }
}

@Composable
fun FormField(
    label: String, value: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    singleLine: Boolean = true,
    compact: Boolean = false,
    onValueChange: (String) -> Unit
) {
    if (compact) {
        // Clean box: label above the field, never overlapping the text.
        Column(modifier = modifier.padding(vertical = 6.dp)) {
            Text(label, style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = value, onValueChange = onValueChange,
                singleLine = singleLine,
                textStyle = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.fillMaxWidth()
            )
        }
    } else {
        OutlinedTextField(
            value = value, onValueChange = onValueChange, label = { Text(label) },
            singleLine = singleLine,
            minLines = if (singleLine) 1 else 3,
            textStyle = MaterialTheme.typography.bodyLarge,
            modifier = modifier.padding(vertical = 4.dp)
        )
    }
}

/** Simple dropdown over string options (button, so clicks are never swallowed). */
@Composable
fun OptionField(label: String, value: String, options: List<String>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        ) {
            Text("$label: $value", modifier = Modifier.weight(1f))
            Text("▼", fontWeight = FontWeight.Bold)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = { onSelect(option); expanded = false }
                )
            }
        }
    }
}

/** Photo picker + camera. Stores a copy in app-private storage. */
@Composable
fun PhotoField(label: String, path: String, allowPdf: Boolean = false, autoOpenChoice: Boolean = false, onPath: (String) -> Unit) {
    val context = LocalContext.current
    val strings = LocalStrings.current
    val scope = rememberCoroutineScope()
    var cameraPath by remember { mutableStateOf("") }
    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        // Copy is compressed (max 1920 px, JPEG 82) off the main thread.
        if (uri != null) scope.launch {
            val stored = withContext(Dispatchers.IO) { copyPhotoToApp(context, uri) }
            stored?.let(onPath)
        }
    }
    val camera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && cameraPath.isNotBlank()) scope.launch {
            val stored = withContext(Dispatchers.IO) {
                compressPhotoFileInPlace(cameraPath)
            }
            onPath(stored)
        }
    }
    val docPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) scope.launch {
            val mime = context.contentResolver.getType(uri) ?: ""
            val stored = withContext(Dispatchers.IO) {
                if (mime == "application/pdf") copyDocumentToApp(context, uri)
                else copyPhotoToApp(context, uri)
            }
            stored?.let(onPath)
        }
    }
    var showChoice by remember { mutableStateOf(false) }
    LaunchedEffect(autoOpenChoice) { if (autoOpenChoice && path.isBlank()) showChoice = true }
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(label, fontWeight = FontWeight.SemiBold)
        if (path.isNotBlank() && path.endsWith(".pdf", true)) {
            Text("📄 PDF", fontWeight = FontWeight.SemiBold)
        } else if (path.isNotBlank()) {
            PhotoThumb(path, Modifier.fillMaxWidth().height(160.dp).padding(vertical = 4.dp))
        }
        OutlinedButton(onClick = { showChoice = true }) {
            Icon(Icons.Filled.PhotoLibrary, contentDescription = null)
            Spacer(Modifier.width(6.dp)); Text(trText("Add Photo", "फ़ोटो जोड़ें"))
        }
    }
    if (showChoice) {
        AlertDialog(
            onDismissRequest = { showChoice = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(trText("Add Photo", "फ़ोटो जोड़ें"), modifier = Modifier.weight(1f))
                    IconButton(onClick = { showChoice = false }) {
                        Icon(Icons.Filled.Close, contentDescription = trText("Cancel", "रद्द करें"))
                    }
                }
            },
            text = { Text(if (allowPdf) trText("Camera, Gallery or PDF?", "कैमरा, गैलरी या PDF?") else trText("Camera or Gallery?", "कैमरा या गैलरी?")) },
            confirmButton = {
                TextButton(onClick = {
                    showChoice = false
                    val file = newCameraFile(context)
                    cameraPath = file.absolutePath
                    camera.launch(fileUri(context, file))
                }) { Text(trText("Camera", "कैमरा")) }
            },
            dismissButton = {
                Row {
                    TextButton(onClick = {
                        showChoice = false
                        picker.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    }) { Text(trText("Gallery", "गैलरी")) }
                    if (allowPdf) TextButton(onClick = {
                        showChoice = false
                        docPicker.launch(arrayOf("application/pdf", "image/*"))
                    }) { Text("PDF") }
                }
            }
        )
    }
}
// Professional toast: plain text only, no emoji, short and light.
fun showToast(context: android.content.Context, message: String) {
    val clean = message.replace(Regex("[\\u2713\\u2714\\uD83C-\\uDBFF\\uDC00-\\uDFFF\\u2600-\\u27BF]"), "")
        .replace(Regex("\\s+"), " ").trim()
    if (clean.isNotEmpty()) Toast.makeText(context, clean, Toast.LENGTH_SHORT).show()
}

@Composable
fun ConfirmDeleteDialog(
    what: String, onDismiss: () -> Unit, onConfirm: () -> Unit,
    permanent: Boolean = false
) {
    val strings = LocalStrings.current
    val toastContext = LocalContext.current
    val deletedMsg = if (permanent) trText("Permanently deleted", "हमेशा के लिए हटाया गया")
        else trText("Moved to Recycle Bin", "रीसायकल बिन में भेजा गया")
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(trText("Are you sure you want to delete this?",
            "क्या आप सच में इसे हटाना चाहते हैं?")) },
        text = {
            Text(
                (if (what.isNotBlank()) "$what\n\n" else "") +
                if (permanent) trText(
                    "This will be deleted permanently and cannot be restored.",
                    "यह हमेशा के लिए हट जाएगा और वापस नहीं आएगा।")
                else trText(
                    "It will go to the Recycle Bin in Settings. You can restore it within 30 days.",
                    "यह सेटिंग्स के रीसायकल बिन में जाएगा। आप इसे 30 दिन के अंदर वापस ला सकते हैं।")
            )
        },
        confirmButton = {
            TextButton(onClick = {
                onConfirm()
                showToast(toastContext, deletedMsg)
            }) {
                Text(trText("Yes, delete", "हाँ, हटाएँ"), color = BrandOrange)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}


// ---------------- Home ----------------
// Layout (owner preference, less clutter):
// header with exact final logo -> big orange Site Photo Check card ->
// compact Site Health -> fast-access carousel (5 slides, dots, no auto) ->
// only four tiles: My Sites, Site Photo, Crack Photo, Due Today ->
// due preview and site list. Brand colours only: navy, blue, orange.

@Composable
fun HomeScreen(
    data: AppData,
    onAddSite: () -> Unit,
    onSitePhoto: () -> Unit,
    onCrackPhoto: () -> Unit,
    onMySites: () -> Unit,
    onOpenDue: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenLearn: () -> Unit,
    onOpenIsCodes: () -> Unit,
    onOpenCalculator: () -> Unit,
    onOpenSite: (Long) -> Unit,
    onOpenArticle: (LearnArticle) -> Unit,
    homeSlide: Int = 0,
    onHomeSlide: (Int) -> Unit = {},
    feedRefreshSignal: Int = 0
) {
    val strings = LocalStrings.current
    val allDues = buildDueItems(data)
    // Site health area: first site with its own counts.
    val healthSite = data.buildings.firstOrNull()
    val siteDues = if (healthSite == null) allDues
        else allDues.filter { it.buildingId == healthSite.id }
    val recordCount = if (healthSite == null) {
        data.buildings.size + data.members.size + data.photos.size +
            data.cracks.size + data.pours.size + data.progressNotes.size
    } else {
        data.members.count { it.buildingId == healthSite.id } +
            data.photos.count { it.buildingId == healthSite.id } +
            data.cracks.count { it.buildingId == healthSite.id } +
            data.pours.count { it.buildingId == healthSite.id } +
            data.progressNotes.count { it.buildingId == healthSite.id }
    }
    val health = Logic.healthCounts(
        siteDues.map { it.date to it.done }, recordCount, System.currentTimeMillis()
    )
    val dueToday = allDues.filter {
        !it.done && Logic.dueStatus(it.date, System.currentTimeMillis(), false) !=
            Logic.DueStatus.UPCOMING
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {

            // Orange banner slider: 3 fast-access slides, auto + swipe + dots.
            val pagerState = rememberPagerState(initialPage = homeSlide.coerceIn(0, 2), pageCount = { 3 })
            LaunchedEffect(pagerState.currentPage) { onHomeSlide(pagerState.currentPage) }
            val pagerScope = rememberCoroutineScope()
            HorizontalPager(state = pagerState, modifier = Modifier.fillMaxWidth().height(218.dp)) { page ->
                Card(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 2.dp),
                    colors = CardDefaults.cardColors(containerColor = BrandOrange, contentColor = Color.White),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        when (page) {
                            0 -> {
                                Text("📷 " + strings.sitePhotoCheck, fontWeight = FontWeight.Bold, color = Color.White)
                                Text(healthSite?.name ?: "Add your first site", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Color.White)
                                Text("Crack photos, date-wise record and PDF report", color = Color.White)
                                Spacer(Modifier.height(12.dp))
                                Row {
                                    Button(onClick = onAddSite, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = BrandOrange)) { Text("+ Add Site") }
                                    Spacer(Modifier.width(8.dp))
                                    OutlinedButton(onClick = onSitePhoto, border = BorderStroke(1.dp, Color.White)) { Text("Site Photo Check", color = Color.White) }
                                }
                            }
                            1 -> {
                                Text("📰 Feed · § IS Codes", fontWeight = FontWeight.Bold, color = Color.White)
                                Text("Learn and IS Codes", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Color.White)
                                Text("Feed articles and important IS codes, open inside the app", color = Color.White)
                                Spacer(Modifier.height(18.dp))
                                Row {
                                    Button(onClick = onOpenLearn, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = BrandOrange)) { Text("Open Feed") }
                                    Spacer(Modifier.width(8.dp))
                                    OutlinedButton(onClick = onOpenIsCodes, border = BorderStroke(1.dp, Color.White)) { Text("IS Codes", color = Color.White) }
                                }
                            }
                            else -> {
                                Text("🧮 Calculator · 📄 Scanner PDF", fontWeight = FontWeight.Bold, color = Color.White)
                                Text("Tools for site work", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Color.White)
                                Text("Calculator and Scanner PDF in one tap", color = Color.White)
                                Spacer(Modifier.height(18.dp))
                                Row {
                                    Button(onClick = onOpenCalculator, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = BrandOrange)) { Text("Calculator") }
                                    Spacer(Modifier.width(8.dp))
                                    OutlinedButton(onClick = onOpenReports, border = BorderStroke(1.dp, Color.White)) { Text("Scanner PDF", color = Color.White) }
                                }
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                repeat(3) { index ->
                    Box(Modifier.padding(horizontal = 3.dp).size(if (pagerState.currentPage == index) 10.dp else 7.dp).clip(CircleShape)
                        .background(if (pagerState.currentPage == index) BrandOrange else MaterialTheme.colorScheme.surfaceVariant)
                        .clickable { pagerScope.launch { pagerState.animateScrollToPage(index) } })
                }
            }
            Spacer(Modifier.height(12.dp))

            Spacer(Modifier.height(16.dp))

            // Few tiles only. No duplicate Add Site tile (it is in the carousel).
            Row(modifier = Modifier.fillMaxWidth()) {
                HomeTile(
                    Icons.Filled.Apartment, "Recent Sites",
                    Modifier.weight(1f), onMySites
                )
                Spacer(Modifier.width(12.dp))
                HomeTile(
                    Icons.Filled.CameraAlt, strings.crackPhoto,
                    Modifier.weight(1f), onCrackPhoto
                )
            }
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                HomeTile(
                    Icons.Filled.Calculate, strings.calculator,
                    Modifier.weight(1f), onOpenCalculator
                )
                Spacer(Modifier.width(12.dp))
                HomeTile(
                    Icons.Filled.PhotoLibrary, "Scanner PDF",
                    Modifier.weight(1f), onOpenReports
                )
            }
            Spacer(Modifier.height(16.dp))
            LatestBlogSection(onOpenLearn = onOpenLearn, onOpenArticle = onOpenArticle, feedRefreshSignal = feedRefreshSignal)
            Spacer(Modifier.height(16.dp))
        }
        item {
            if (data.buildings.isNotEmpty()) {
                SectionTitle(strings.mySites)
            }
        }
        items(data.buildings.take(5)) { site ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onOpenSite(site.id) },
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(site.name, fontWeight = FontWeight.Bold)
                    Text(
                        listOf(site.type, site.address)
                            .filter { it.isNotBlank() }.joinToString(" | "),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

/** Fast-access carousel: Add Site / Functions / Calculator / Learn / Photo. */
@Composable
fun HomeCarousel(
    onAddSite: () -> Unit,
    onCrackPhoto: () -> Unit,
    onMySites: () -> Unit,
    onOpenDue: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenLearn: () -> Unit,
    onOpenCalculator: () -> Unit,
    onSitePhoto: () -> Unit
) {
    val strings = LocalStrings.current
    val pagerState = rememberPagerState(pageCount = { 5 })
    Column {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth().height(168.dp)
        ) { page ->
            when (page) {
                0 -> CarouselSlide(
                    title = strings.addSite, subtitle = strings.addSiteSub,
                    container = Navy, icon = Icons.Filled.Add
                ) {
                    Button(
                        onClick = onAddSite,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BrandOrange, contentColor = Color.White
                        )
                    ) { Text(strings.addSite) }
                }
                1 -> CarouselSlide(
                    title = strings.functions, subtitle = strings.functionsSub,
                    container = BrandBlue, icon = Icons.Filled.Assignment
                ) {
                    Row {
                        CarouselChip(strings.crackPhoto, onCrackPhoto)
                        Spacer(Modifier.width(8.dp))
                        CarouselChip(strings.testing, onMySites)
                    }
                    Spacer(Modifier.height(8.dp))
                    Row {
                        CarouselChip(strings.due, onOpenDue)
                        Spacer(Modifier.width(8.dp))
                        CarouselChip(strings.reports, onOpenReports)
                    }
                }
                2 -> CarouselSlide(
                    title = strings.otherTools, subtitle = strings.calculatorSub,
                    container = Navy, icon = Icons.Filled.Calculate
                ) {
                    Row {
                        CarouselChip(strings.calculator, onOpenCalculator)
                        Spacer(Modifier.width(8.dp))
                        CarouselChip(strings.pdfTools, onOpenReports)
                    }
                }
                3 -> CarouselSlide(
                    title = strings.learn, subtitle = strings.learnSub2,
                    container = BrandBlue, icon = Icons.Filled.MenuBook
                ) {
                    Button(
                        onClick = onOpenLearn,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BrandOrange, contentColor = Color.White
                        )
                    ) { Text(strings.openLearn) }
                }
                else -> CarouselSlide(
                    title = strings.photo, subtitle = strings.photoSub,
                    container = BrandOrange, icon = Icons.Filled.PhotoLibrary
                ) {
                    Row {
                        CarouselChip(strings.sitePhoto, onSitePhoto)
                        Spacer(Modifier.width(8.dp))
                        CarouselChip(strings.crackPhoto, onCrackPhoto)
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(5) { index ->
                Box(
                    modifier = Modifier.padding(horizontal = 3.dp).size(8.dp)
                        .clip(CircleShape)
                        .background(
                            if (pagerState.currentPage == index) BrandOrange
                            else MaterialTheme.colorScheme.surfaceVariant
                        )
                )
            }
        }
    }
}

@Composable
fun CarouselSlide(
    title: String,
    subtitle: String,
    container: Color,
    icon: ImageVector,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxSize().padding(horizontal = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = container, contentColor = Color.White
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    icon, contentDescription = null,
                    modifier = Modifier.size(30.dp), tint = Color.White
                )
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        title, style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold, color = Color.White
                    )
                    Text(
                        subtitle, color = Color.White,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
fun CarouselChip(label: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        border = BorderStroke(1.dp, Color.White)
    ) {
        Text(label, color = Color.White)
    }
}

@Composable
fun HealthStat(label: String, value: Int, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            value.toString(), style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold, color = color
        )
        Text(
            label, style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun HomeTile(icon: ImageVector, label: String, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(104.dp).clickable { onClick() },
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon, contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(30.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text(label, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
fun DueRow(due: DueItem, onClick: () -> Unit) {
    val strings = LocalStrings.current
    val status = Logic.dueStatus(due.date, System.currentTimeMillis(), due.done)
    val statusText = when (status) {
        Logic.DueStatus.OVERDUE -> strings.overdue
        Logic.DueStatus.TODAY -> strings.dueToday
        Logic.DueStatus.UPCOMING -> strings.upcoming
        Logic.DueStatus.DONE -> strings.done
    }
    // Status is text only, brand colours only (orange = attention, blue = done).
    val statusColor = when (status) {
        Logic.DueStatus.OVERDUE -> BrandOrange
        Logic.DueStatus.TODAY -> BrandOrange
        Logic.DueStatus.DONE -> BrandBlue
        Logic.DueStatus.UPCOMING -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onClick() },
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(due.title, fontWeight = FontWeight.SemiBold)
                Text(
                    listOf(due.subtitle, formatDate(due.date))
                        .filter { it.isNotBlank() }.joinToString(" | "),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Text(statusText, color = statusColor, fontWeight = FontWeight.Bold)
        }
    }
}

// ---------------- Feed (blog articles: image cards, cached, no reload) ----------------

/**
 * Feed loading is deliberately limited: one request for the latest 10
 * posts, only the 6 Feed articles are kept, card images are small
 * w320 thumbnails. Articles and images are cached in memory and in
 * cacheDir, so tapping a card opens instantly with no reload.
 */
fun isPolicyPost(url: String, title: String): Boolean {
    val u = url.lowercase()
    val t = title.lowercase().replace(Regex("[^a-z]+"), " ").trim()
    return u.contains("terms-and-conditions") || u.contains("privacy-policy") ||
        u.contains("about-insiter") || t == "terms and conditions" ||
        t == "privacy policy" || t == "about insiter" || t.startsWith("about insiter ")
}

object FeedCache {
    private val images = mutableMapOf<String, Bitmap>()
    private var articles: Map<String, String>? = null
    private var items: List<LearnArticle>? = null

    fun cachedImage(url: String): Bitmap? = images[url]
    fun cachedArticle(context: Context, url: String): String? {
        if (articles == null) {
            try {
                val f = File(context.filesDir, "feed-article-html.json")
                if (f.exists()) {
                    val obj = JSONObject(f.readText()); val map = mutableMapOf<String, String>()
                    obj.keys().forEach { map[it] = obj.optString(it) }
                    articles = map
                }
            } catch (e: Exception) { }
        }
        return articles?.get(url)
    }
    fun cachedItems(context: Context): List<LearnArticle> {
        items?.let { return it }
        try {
            val f = File(context.filesDir, "feed-items.json")
            if (f.exists()) {
                val arr = JSONArray(f.readText()); val out = mutableListOf<LearnArticle>()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    out.add(LearnArticle(o.optString("topic"), o.optString("title"),
                        o.optString("shortTitle"), o.optString("keywords"), o.optString("url"),
                        o.optString("imageUrl"), o.optString("published")))
                }
                items = out.filter { !isPolicyPost(it.url, it.title) }
                return items!!
            }
        } catch (e: Exception) { }
        return emptyList()
    }
    fun saveItems(context: Context, list: List<LearnArticle>) {
        val clean = list.filter { !isPolicyPost(it.url, it.title) }.distinctBy { it.url }
        items = clean
        try {
            val arr = JSONArray()
            clean.forEach { a -> arr.put(JSONObject().put("topic", a.topic).put("title", a.title)
                .put("shortTitle", a.shortTitle).put("keywords", a.keywords).put("url", a.url)
                .put("imageUrl", a.imageUrl).put("published", a.published)) }
            File(context.filesDir, "feed-items.json").writeText(arr.toString())
            val htmlObj = JSONObject()
            (articles ?: emptyMap()).forEach { (k, v) -> htmlObj.put(k, v) }
            File(context.filesDir, "feed-article-html.json").writeText(htmlObj.toString())
        } catch (e: Exception) { }
    }

    fun loadImage(context: Context, url: String, targetWidth: Int = 320): Bitmap? {
        images[url]?.let { return it }
        val file = File(File(context.cacheDir, "feed-images").apply { mkdirs() },
            url.hashCode().toString() + ".jpg")
        val bytes = try {
            if (file.exists() && file.length() > 0) file.readBytes()
            else download(url)?.also { file.writeBytes(it) }
        } catch (e: Exception) { null } ?: return null
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        var sample = 1
        while (bounds.outWidth / (sample * 2) >= targetWidth) sample *= 2
        val bmp = try {
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size,
                BitmapFactory.Options().apply { inSampleSize = sample })
        } catch (e: Throwable) { null } ?: return null
        synchronized(images) {
            images[url] = bmp
            while (images.size > 24) images.remove(images.keys.first())
        }
        return bmp
    }

    /** Loads all Feed articles once. Later calls return the cache. */
    fun loadArticles(context: Context): Map<String, String> {
        articles?.let { return it }
        val file = File(context.cacheDir, "feed-articles.json")
        val fresh = file.exists() &&
            System.currentTimeMillis() - file.lastModified() < 24L * 60 * 60 * 1000
        val json = try {
            if (fresh) file.readText()
            else download(
                "https://insiterapp.blogspot.com/feeds/posts/default" +
                    "?alt=json&max-results=10"
            )?.toString(Charsets.UTF_8)?.also { file.writeText(it) }
                ?: if (file.exists()) file.readText() else null
        } catch (e: Exception) {
            if (file.exists()) try { file.readText() } catch (x: Exception) { null }
            else null
        } ?: return emptyMap()
        val map = mutableMapOf<String, String>()
        try {
            val entries = JSONObject(json).getJSONObject("feed").getJSONArray("entry")
            for (i in 0 until entries.length()) {
                val e = entries.getJSONObject(i)
                val links = e.getJSONArray("link")
                var href = ""
                for (j in 0 until links.length()) {
                    val l = links.getJSONObject(j)
                    if (l.optString("rel") == "alternate") href = l.optString("href")
                }
                val html = e.optJSONObject("content")?.optString("\$t") ?: ""
                if (href.isNotEmpty() && html.isNotEmpty() &&
                    LEARN_ARTICLES.any { it.url == href }) map[href] = html
            }
        } catch (e: Exception) { /* keep whatever was parsed */ }
        if (map.isNotEmpty()) articles = map
        return map
    }

    /** Live Blogspot pagination: 6 posts per page, full content.$t cached. */
    fun loadPage(context: Context, startIndex: Int): List<LearnArticle> {
        val json = download(
            "https://insiterapp.blogspot.com/feeds/posts/default?alt=json" +
                "&start-index=" + startIndex + "&max-results=6"
        )?.toString(Charsets.UTF_8) ?: return emptyList()
        val out = mutableListOf<LearnArticle>()
        try {
            val entries = JSONObject(json).getJSONObject("feed").optJSONArray("entry") ?: return emptyList()
            val map = (articles ?: emptyMap()).toMutableMap()
            for (i in 0 until entries.length()) {
                val e = entries.getJSONObject(i)
                var href = ""
                val links = e.optJSONArray("link")
                if (links != null) for (j in 0 until links.length()) {
                    val l = links.getJSONObject(j)
                    if (l.optString("rel") == "alternate") href = l.optString("href")
                }
                if (href.isEmpty()) continue
                val title0 = e.optJSONObject("title")?.optString("\$t") ?: ""
                if (isPolicyPost(href, title0)) continue
                val title = e.optJSONObject("title")?.optString("\$t") ?: ""
                val html = e.optJSONObject("content")?.optString("\$t")
                    ?: e.optJSONObject("summary")?.optString("\$t") ?: ""
                if (html.isNotEmpty()) map[href] = html
                val thumb = e.optJSONObject("media\$thumbnail")?.optString("url") ?: ""
                out.add(LearnArticle(
                    topic = title, title = title, shortTitle = title,
                    keywords = title.lowercase(), url = href,
                    imageUrl = thumb.replaceFirst("http://", "https://")
                        .replace(Regex("/(s\\d+(-c)?|w\\d+)/"), "/w640/"),
                    published = e.optJSONObject("published")?.optString("\$t") ?: ""
                ))
            }
            articles = map
        } catch (e: Exception) { /* return parsed so far */ }
        if (out.isNotEmpty()) {
            val merged = if (startIndex <= 1) (out + cachedItems(context))
                else (cachedItems(context) + out)
            saveItems(context, merged)
        }
        return out
    }

    private fun download(url: String): ByteArray? {
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.connectTimeout = 8000
        conn.readTimeout = 8000
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android) InSitEr/1.0")
        return try {
            if (conn.responseCode == 200) conn.inputStream.readBytes() else null
        } finally { conn.disconnect() }
    }
}

@Composable
fun FeedCardImage(article: LearnArticle) {
    val context = LocalContext.current
    var bmp by remember(article.imageUrl) {
        mutableStateOf(FeedCache.cachedImage(article.imageUrl))
    }
    LaunchedEffect(article.imageUrl) {
        if (bmp == null) bmp = withContext(Dispatchers.IO) {
            FeedCache.loadImage(context, article.imageUrl)
        }
    }
    val image = bmp
    if (image != null) {
        Image(
            bitmap = image.asImageBitmap(),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(width = 104.dp, height = 76.dp)
                .clip(RoundedCornerShape(14.dp))
        )
    } else {
        Box(
            modifier = Modifier.size(width = 104.dp, height = 76.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.MenuBook, contentDescription = null, tint = BrandOrange)
        }
    }
}

/** Full-width article hero image (w1200). Hidden completely if it fails,
 *  so a broken image never leaves blank space. */
@Composable
fun FeedHeroImage(article: LearnArticle) {
    val context = LocalContext.current
    val heroUrl = article.imageUrl.replace(Regex("/(s\\d+(-c)?|w\\d+)/"), "/w1200/")
    var bmp by remember(heroUrl) { mutableStateOf(FeedCache.cachedImage(heroUrl)) }
    var failed by remember(heroUrl) { mutableStateOf(heroUrl.isEmpty()) }
    LaunchedEffect(heroUrl) {
        if (bmp == null && !failed) {
            val loaded = withContext(Dispatchers.IO) {
                FeedCache.loadImage(context, heroUrl, targetWidth = 1080)
            }
            if (loaded != null) bmp = loaded else failed = true
        }
    }
    val image = bmp
    when {
        image != null -> Image(
            bitmap = image.asImageBitmap(),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(16.dp))
        )
        !failed -> Box(
            modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.MenuBook, contentDescription = null, tint = BrandOrange)
        }
        else -> { /* broken image: no blank space */ }
    }
}

private fun parseBlogDate(iso: String): java.util.Date? {
    if (iso.isBlank()) return null
    for (pattern in listOf("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", "yyyy-MM-dd'T'HH:mm:ssXXX")) {
        try { return SimpleDateFormat(pattern, Locale.US).parse(iso) } catch (e: Exception) { }
    }
    return null
}

private fun isTodayBlog(iso: String): Boolean {
    val date = parseBlogDate(iso) ?: return false
    val a = Calendar.getInstance().apply { time = date }
    val b = Calendar.getInstance()
    return a.get(Calendar.YEAR) == b.get(Calendar.YEAR) &&
        a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR)
}

private fun blogDateText(iso: String): String =
    parseBlogDate(iso)?.let { SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).format(it) } ?: ""

/** Home Latest Blog: today's 3-4 articles, else most recent 4. */
@Composable
fun LatestBlogSection(onOpenLearn: () -> Unit, onOpenArticle: (LearnArticle) -> Unit, feedRefreshSignal: Int = 0) {
    val context = LocalContext.current
    var articles by remember { mutableStateOf(FeedCache.cachedItems(context)) }
    var loading by remember { mutableStateOf(articles.isEmpty()) }
    LaunchedEffect(feedRefreshSignal) {
        if (feedRefreshSignal == 0 && articles.isNotEmpty()) { loading = false; return@LaunchedEffect }
        val page = withContext(Dispatchers.IO) { FeedCache.loadPage(context, 1) }
        val hiddenUrls = context.getSharedPreferences("insiter_hidden_posts", Context.MODE_PRIVATE)
            .getStringSet("urls", emptySet()) ?: emptySet()
        if (page.isNotEmpty()) articles = (page + articles).distinctBy { it.url }
        else if (articles.isEmpty()) articles = LEARN_ARTICLES
        articles = articles.filter { !isPolicyPost(it.url, it.title) && it.url !in hiddenUrls }
        loading = false
    }
    val todays = articles.filter { isTodayBlog(it.published) }
    val list = (if (todays.isNotEmpty()) todays else articles).take(4)
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(trText("Latest Blog", "ताज़ा ब्लॉग"),
                        style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        trText(if (todays.isNotEmpty()) "Today's articles" else "Recent articles",
                            if (todays.isNotEmpty()) "आज के लेख" else "हाल के लेख"),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                OutlinedButton(onClick = onOpenLearn) { Text(trText("View All", "सभी देखें")) }
            }
            if (loading && list.isEmpty()) {
                Spacer(Modifier.height(10.dp))
                Text(trText("Loading article…", "लेख लोड हो रहा है…"),
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            list.forEach { article ->
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenArticle(article) },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FeedCardImage(article)
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            article.title.substringBefore(":").trim().take(58),
                            fontWeight = FontWeight.SemiBold, maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        val dateText = blogDateText(article.published)
                        if (dateText.isNotEmpty()) Text(
                            dateText, color = BrandOrange,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text("›")
                }
            }
        }
    }
}

@Composable
fun LearnScreen(selected: LearnArticle?, onSelected: (LearnArticle?) -> Unit, feedRefreshSignal: Int = 0) {
    val strings = LocalStrings.current
    val pinnedMsg = trText("Article pinned", "लेख पिन किया गया")
    val unpinnedMsg = trText("Article unpinned", "लेख का पिन हटाया गया")
    val hiddenMsg = trText("Article hidden", "लेख छिपाया गया")
    val unhiddenMsg = trText("Article unhidden", "लेख वापस दिखाया गया")
    val context = LocalContext.current
    var query by remember { mutableStateOf("") }
    var feedItems by remember { mutableStateOf(FeedCache.cachedItems(context)) }
    var feedStart by remember { mutableStateOf(if (feedItems.isEmpty()) 1 else feedItems.size + 1) }
    var feedBusy by remember { mutableStateOf(false) }
    var feedDone by remember { mutableStateOf(false) }
    val pinPrefs = remember { context.getSharedPreferences("insiter_pins", Context.MODE_PRIVATE) }
    var pinnedUrls by remember { mutableStateOf(pinPrefs.getStringSet("urls", emptySet())?.toList() ?: emptyList()) }
    val maxPinMsg = trText("Unpin one article first (max 3 pins)", "पहले एक लेख अनपिन करो (अधिकतम 3 पिन)")
    fun togglePin(article: LearnArticle) {
        if (article.url !in pinnedUrls && pinnedUrls.size >= 3) {
            showToast(context, maxPinMsg); return
        }
        pinnedUrls = if (article.url in pinnedUrls) pinnedUrls - article.url
            else pinnedUrls + article.url
        pinPrefs.edit().putStringSet("urls", pinnedUrls.toSet()).apply()
        showToast(context, if (article.url in pinnedUrls) pinnedMsg else unpinnedMsg)
    }
    val hidePrefs = remember { context.getSharedPreferences("insiter_hidden_posts", Context.MODE_PRIVATE) }
    var hiddenUrls by remember { mutableStateOf(hidePrefs.getStringSet("urls", emptySet())?.toList() ?: emptyList()) }
    var showHidden by remember { mutableStateOf(false) }
    var menuUrl by remember { mutableStateOf<String?>(null) }
    fun toggleHide(article: LearnArticle) {
        hiddenUrls = if (article.url in hiddenUrls) hiddenUrls - article.url else hiddenUrls + article.url
        if (article.url in hiddenUrls) {
            pinnedUrls = pinnedUrls - article.url
            pinPrefs.edit().putStringSet("urls", pinnedUrls.toSet()).apply()
        }
        hidePrefs.edit().putStringSet("urls", hiddenUrls.toSet()).apply()
        showToast(context, if (article.url in hiddenUrls) hiddenMsg else unhiddenMsg)
    }
    val scope = rememberCoroutineScope()
    fun loadNextPage() {
        if (feedBusy || feedDone) return
        feedBusy = true
        scope.launch {
            val page = withContext(Dispatchers.IO) { FeedCache.loadPage(context, feedStart) }
            if (page.isEmpty()) {
                if (feedItems.isEmpty()) feedItems = LEARN_ARTICLES
                feedDone = true
            } else {
                feedItems = (feedItems + page).distinctBy { it.url }
                feedStart += page.size
                if (page.size < 6) feedDone = true
            }
            feedBusy = false
        }
    }
    LaunchedEffect(feedRefreshSignal) {
        if (feedItems.isEmpty()) loadNextPage()
        else if (feedRefreshSignal > 0 && !feedBusy) {
            feedBusy = true
            val page = withContext(Dispatchers.IO) { FeedCache.loadPage(context, 1) }
            if (page.isNotEmpty()) feedItems = (page + feedItems).distinctBy { it.url }
            feedBusy = false
        }
    }
    val article = selected
    if (article != null) {
        ArticleScreen(article) { onSelected(null) }
        return
    }
    val visibleItems = feedItems.filter { !isPolicyPost(it.url, it.title) }
    val hiddenItems = visibleItems.filter { it.url in hiddenUrls }
    val filtered = visibleItems.filter { it.url !in hiddenUrls }
        .sortedByDescending { it.url in pinnedUrls }.filter { a ->
        query.isBlank() ||
            a.title.contains(query, ignoreCase = true) ||
            a.shortTitle.contains(query, ignoreCase = true) ||
            a.topic.contains(query, ignoreCase = true) ||
            a.keywords.contains(query, ignoreCase = true)
    }
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(
                strings.learnSub,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(12.dp))
            FormField(strings.searchArticles, query) { query = it }
            Spacer(Modifier.height(8.dp))
            if (filtered.isEmpty() && !feedBusy) EmptyText(strings.noArticles)
        }
        items(filtered) { a ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onSelected(a) },
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FeedCardImage(a)
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            (if (a.url in pinnedUrls) "📌 " else "") + a.shortTitle,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            a.topic,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Box {
                        IconButton(onClick = { menuUrl = a.url }) {
                            Icon(Icons.Filled.MoreVert, contentDescription = trText("Article options", "लेख विकल्प"))
                        }
                        DropdownMenu(expanded = menuUrl == a.url, onDismissRequest = { menuUrl = null }, modifier = Modifier.width(220.dp)) {
                            DropdownMenuItem(
                                leadingIcon = { Icon(Icons.Filled.PushPin, contentDescription = null) },
                                text = { Text(if (a.url in pinnedUrls) trText("Unpin", "पिन हटाएँ") else trText("Pin", "पिन करें")) },
                                onClick = { menuUrl = null; togglePin(a) }
                            )
                            DropdownMenuItem(
                                leadingIcon = { Icon(Icons.Filled.VisibilityOff, contentDescription = null) },
                                text = { Text(trText("Hide", "छिपाएँ")) },
                                onClick = { menuUrl = null; toggleHide(a) }
                            )
                        }
                    }
                }
            }
        }
        if (hiddenItems.isNotEmpty()) {
            item {
                OutlinedButton(onClick = { showHidden = !showHidden }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (showHidden) trText("Hide hidden", "छिपाए गए बंद करें")
                        else trText("Hidden", "छिपाए गए") + " (" + hiddenItems.size + ")")
                }
            }
            if (showHidden) items(hiddenItems) { a ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                        .clickable { onSelected(a) },
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        FeedCardImage(a)
                        Spacer(Modifier.width(12.dp))
                        Text(a.shortTitle, modifier = Modifier.weight(1f),
                            fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Box {
                            IconButton(onClick = { menuUrl = a.url }) {
                                Icon(Icons.Filled.MoreVert, contentDescription = trText("Article options", "लेख विकल्प"))
                            }
                            DropdownMenu(expanded = menuUrl == a.url, onDismissRequest = { menuUrl = null }, modifier = Modifier.width(220.dp)) {
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Filled.Visibility, contentDescription = null) },
                                    text = { Text(trText("Unhide", "वापस दिखाएँ")) },
                                    onClick = { menuUrl = null; toggleHide(a) }
                                )
                            }
                        }
                    }
                }
            }
        }
        item {
            if (!feedDone) {
                LaunchedEffect(feedItems.size) { loadNextPage() }
                Text(if (feedBusy) "Loading…" else "", color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else if (feedItems.isNotEmpty()) {
                Text(feedItems.size.toString() + " articles", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun ArticleScreen(article: LearnArticle, onBack: () -> Unit) {
    val context = LocalContext.current
    var html by remember(article.url) {
        mutableStateOf(FeedCache.cachedArticle(context, article.url))
    }
    var failed by remember(article.url) { mutableStateOf(false) }
    LaunchedEffect(article.url) {
        if (html == null) {
            val loaded = withContext(Dispatchers.IO) {
                FeedCache.loadArticles(context)[article.url]
            }
            if (loaded != null) html = loaded else failed = true
        }
    }
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(article.title, style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        FeedHeroImage(article)
        Spacer(Modifier.height(10.dp))
        val body = html
        when {
            body != null -> {
                // Body images are removed to limit loading; the cached
                // preview image above is the article image.
                // Inline blog colours hatao aur text colour app theme se lo:
                // phone dark + app light me white text white par blank ho jata tha.
                val textOnly = body
                    .replace(Regex("(?is)<script.*?</script>"), "")
                    .replace(Regex("(?is)<style.*?</style>"), "")
                    .replace(Regex("(?is)<img[^>]*>"), "")
                    .replace(Regex("(?i)\\sstyle=\"[^\"]*\""), "")
                    .replace(Regex("(?i)\\scolor=\"[^\"]*\""), "")
                    .replace(Regex("(?i)</?font[^>]*>"), "")
                val bodyColor = MaterialTheme.colorScheme.onSurface.toArgb()
                val linkColor = MaterialTheme.colorScheme.primary.toArgb()
                AndroidView(factory = { ctx ->
                    TextView(ctx).apply { textSize = 16f; setLineSpacing(0f, 1.25f) }
                }, update = { tv ->
                    tv.setTextColor(bodyColor)
                    tv.setLinkTextColor(linkColor)
                    tv.text = Html.fromHtml(textOnly, Html.FROM_HTML_MODE_LEGACY)
                })
                Spacer(Modifier.height(12.dp))
                Text(
                    trText("Source: InSitEr blog — insiterapp.blogspot.com","स्रोत: InSitEr ब्लॉग — insiterapp.blogspot.com · लेख मूल अंग्रेज़ी में है।"),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            failed -> {
                Text(trText("The article could not be loaded. Check your internet connection.","लेख लोड नहीं हो सका। अपना इंटरनेट कनेक्शन जाँचें।"))
                Spacer(Modifier.height(12.dp))
                Button(onClick = { openUrl(context, article.url) }) {
                    Text(trText("Open on the blog","ब्लॉग पर खोलें"))
                }
            }
            else -> Text(trText("Loading article…","लेख लोड हो रहा है…"))
        }
    }
}


// ---------------- IS Codes: important points + formula + TOC first, PDF button after ----------------
private val IS_HI = mapOf(
    "Plain and Reinforced Concrete" to "सादा और प्रबलित कंक्रीट",
    "The main code for RCC design and construction." to "RCC डिज़ाइन और निर्माण का मुख्य कोड।",
    "Use minimum M20 grade for RCC; grade and cover increase with exposure condition." to "RCC के लिए न्यूनतम M20 ग्रेड उपयोग करें; एक्सपोज़र स्थिति के अनुसार ग्रेड और कवर बढ़ता है।",
    "Crack width should not exceed 0.3 mm in normal conditions." to "सामान्य स्थिति में क्रैक की चौड़ाई 0.3 mm से अधिक नहीं होनी चाहिए।",
    "Cure for at least 7 days (OPC) and 10 days with blended cement." to "कम से कम 7 दिन (OPC) और ब्लेंडेड सीमेंट के साथ 10 दिन क्योरिंग करें।",
    "Check cover, development length and lap length for the member and exposure condition." to "सदस्य और एक्सपोज़र स्थिति के अनुसार कवर, डेवलपमेंट लंबाई और लैप लंबाई जाँचें।",
    "Concrete grades" to "कंक्रीट ग्रेड",
    "Durability" to "टिकाऊपन",
    "Curing" to "क्योरिंग",
    "Acceptance criteria" to "स्वीकृति मानदंड",
    "Beams" to "बीम",
    "Development length" to "डेवलपमेंट लंबाई",
    "Deflection" to "विक्षेपण",
    "Cracking" to "क्रैकिंग",
    "Methods of Tests for Strength of Concrete" to "कंक्रीट सामर्थ्य परीक्षण की विधियाँ",
    "Methods for cube, UPV and rebound hammer tests. The PDF below is the old 1959 edition; verify the current part-wise edition with BIS." to "क्यूब, UPV और रिबाउंड हैमर परीक्षण की विधियाँ। नीचे दिया PDF पुराना 1959 संस्करण है; वर्तमान भाग-वार संस्करण BIS से सत्यापित करें।",
    "A cube result is the average of three specimens." to "क्यूब परिणाम तीन नमूनों का औसत होता है।",
    "The 7-day result is only an early indication; final acceptance is based on the 28-day result." to "7 दिन का परिणाम केवल प्रारंभिक संकेत है; अंतिम स्वीकृति 28 दिन के परिणाम पर आधारित होती है।",
    "UPV indicates concrete uniformity and quality; it is not a direct strength certificate." to "UPV कंक्रीट की एकरूपता और गुणवत्ता दर्शाता है; यह सामर्थ्य का सीधा प्रमाणपत्र नहीं है।",
    "The rebound hammer indicates surface hardness; do not convert it directly into strength." to "रिबाउंड हैमर सतह की कठोरता दर्शाता है; इसे सीधे सामर्थ्य में न बदलें।",
    "Test specimen" to "परीक्षण नमूना",
    "Specimen curing" to "नमूनों की क्योरिंग",
    "Compressive strength" to "संपीडन सामर्थ्य",
    "Flexural strength" to "आनमनी सामर्थ्य",
    "Age at test / report" to "परीक्षण की आयु / रिपोर्ट",
    "Earthquake Resistant Design" to "भूकंप-रोधी डिज़ाइन",
    "Seismic zones, earthquake forces and design. The PDF below is Part 1, 2002 edition; verify the current 2016 edition with BIS." to "भूकंपीय क्षेत्र, भूकंप बल और डिज़ाइन। नीचे दिया PDF भाग 1, 2002 संस्करण है; वर्तमान 2016 संस्करण BIS से सत्यापित करें।",
    "First confirm the seismic zone of the site (II to V)." to "पहले साइट का भूकंपीय क्षेत्र (II से V) निश्चित करें।",
    "Importance factor is higher for important buildings such as hospitals and schools." to "अस्पताल और विद्यालय जैसे महत्वपूर्ण भवनों के लिए महत्व गुणांक अधिक होता है।",
    "Identify weak points first, such as soft storeys, irregular shapes and short columns." to "पहले कमज़ोर बिंदु पहचानें, जैसे सॉफ़्ट मंज़िल, अनियमित आकार और छोटे कॉलम।",
    "Zone / importance factor" to "क्षेत्र / महत्व गुणांक",
    "Irregular building" to "अनियमित भवन",
    "Base shear" to "आधार अपरूपण",
    "Fundamental period" to "मूल आवर्तकाल",
    "Storey drift" to "मंज़िल विचलन",
    "Ductile Detailing of RC Structures" to "RC संरचनाओं की तन्य डिटेलिंग",
    "Beam and column detailing rules for earthquake areas. The PDF below is the 1993 edition; verify the current 2016 edition and amendments with BIS." to "भूकंप क्षेत्रों के लिए बीम और कॉलम डिटेलिंग के नियम। नीचे दिया PDF 1993 संस्करण है; वर्तमान 2016 संस्करण और संशोधन BIS से सत्यापित करें।",
    "Strong column, weak beam." to "मज़बूत कॉलम, कमज़ोर बीम।",
    "Always provide confinement ties (close stirrups) in beam-column joints." to "बीम-कॉलम जोड़ों में हमेशा कन्फ़ाइनमेंट टाई (नज़दीकी स्टिरप) दें।",
    "Do not place lap splices in hinge zones." to "हिंज क्षेत्र में लैप स्प्लाइस न रखें।",
    "Hinge zone ties spacing ≤ min(d/4, 8φ, 100 mm) — confirm with the current edition" to "हिंज क्षेत्र टाई दूरी ≤ min(d/4, 8φ, 100 mm) — वर्तमान संस्करण से निश्चित करें",
    "Scope" to "दायरा",
    "Beam detailing" to "बीम डिटेलिंग",
    "Column detailing" to "कॉलम डिटेलिंग",
    "Shear wall" to "अपरूपण दीवार",
    "Design Loads for Buildings" to "भवनों के लिए डिज़ाइन भार",
    "Dead load, imposed load and wind load (Parts 1, 2 and 3)." to "मृत भार, आरोपित भार और पवन भार (भाग 1, 2 और 3)।",
    "Part 1: dead load. Part 2: imposed or live load. Part 3: wind load." to "भाग 1: मृत भार। भाग 2: आरोपित या चल भार। भाग 3: पवन भार।",
    "Choose the correct load combination; do not design for only one load." to "सही भार संयोजन चुनें; केवल एक भार के लिए डिज़ाइन न करें।",
    "Dead load unit weight (Part 1)" to "मृत भार इकाई भार (भाग 1)",
    "Basic wind speed (Part 3)" to "मूल पवन वेग (भाग 3)",
    "Design wind pressure (Part 3)" to "डिज़ाइन पवन दाब (भाग 3)",
    "Pressure coefficients (Part 3)" to "दाब गुणांक (भाग 3)",
    "Seismic Evaluation and Retrofitting" to "भूकंपीय मूल्यांकन और रेट्रोफ़िटिंग",
    "Earthquake safety evaluation and strengthening of existing buildings." to "मौजूदा भवनों का भूकंप सुरक्षा मूल्यांकन और सुदृढ़ीकरण।",
    "First screen the building: cracks, soft storeys, irregularities and old drawings or records." to "पहले भवन की जाँच करें: क्रैक, सॉफ़्ट मंज़िल, अनियमितताएँ और पुराने चित्र या रिकॉर्ड।",
    "Weak members can be strengthened by jacketing, bracing or shear walls." to "कमज़ोर सदस्यों को जैकेटिंग, ब्रेसिंग या अपरूपण दीवार से मज़बूत किया जा सकता है।",
    "DCR = Demand / Capacity (DCR above 1 means retrofitting is needed)" to "DCR = माँग / क्षमता (1 से अधिक DCR का अर्थ है रेट्रोफ़िटिंग चाहिए)",
    "Preliminary evaluation" to "प्रारंभिक मूल्यांकन",
    "Detailed evaluation" to "विस्तृत मूल्यांकन",
    "Strengthening / jacketing" to "सुदृढ़ीकरण / जैकेटिंग",
    "Removing irregularity" to "अनियमितता हटाना",
    "Important IS Codes" to "महत्वपूर्ण IS कोड",
    "Tap a code to see important points, formulas and the table of contents first. Open the PDF with the button below." to "पहले महत्वपूर्ण बिंदु, फ़ॉर्मूले और विषय सूची देखने के लिए कोड पर टैप करें। नीचे दिए बटन से PDF खोलें।",
    "⭐ Important points · Formulas · PDF" to "⭐ महत्वपूर्ण बिंदु · फ़ॉर्मूले · PDF",
    "← IS Codes" to "← IS कोड",
    "⭐ Important Points" to "⭐ महत्वपूर्ण बिंदु",
    "🧮 Formula / Quick Check" to "🧮 फ़ॉर्मूला / त्वरित जाँच",
    "📑 Table of Contents" to "📑 विषय सूची",
    "Tap an important topic to open the PDF directly on that page. Page numbers are PDF viewer page numbers." to "महत्वपूर्ण विषय पर टैप करें, PDF सीधे उसी पेज पर खुलेगा। पेज नंबर PDF व्यूअर के पेज नंबर हैं।",
    "Page " to "पेज ",
    "📄 Open " to "📄 खोलें ",
    "Source: a standard published by BIS; copyright belongs to BIS. InSitEr does not host it. Verify the current edition and amendments with BIS (bis.gov.in)." to "स्रोत: BIS द्वारा प्रकाशित मानक; कॉपीराइट BIS का है। InSitEr इसे होस्ट नहीं करता। वर्तमान संस्करण और संशोधन BIS (bis.gov.in) से सत्यापित करें।",
    "Concrete Structures for Storage of Liquids" to "तरल भंडारण के लिए कंक्रीट संरचनाएँ",
    "Water tanks and liquid-retaining concrete structures." to "पानी की टंकी और तरल रोकने वाली कंक्रीट संरचनाएँ।",
    "For RCC liquid-retaining structures use minimum M30 grade, maximum water-cement ratio 0.45 and minimum cement content 320 kg/m³." to "RCC तरल-रोधी संरचनाओं के लिए न्यूनतम M30 ग्रेड, अधिकतम जल-सीमेंट अनुपात 0.45 और न्यूनतम सीमेंट मात्रा 320 kg/m³ उपयोग करें।",
    "Treat the liquid face as severe exposure; give proper cover and dense, low-permeability concrete." to "तरल वाली सतह को गंभीर एक्सपोज़र मानें; उचित कवर और सघन, कम पारगम्यता वाला कंक्रीट दें।",
    "Control cracking with closely spaced small-diameter bars; leakage usually starts at cracks and joints." to "नज़दीकी दूरी पर छोटे व्यास की सरियों से क्रैक नियंत्रित करें; रिसाव आमतौर पर क्रैक और जोड़ों से शुरू होता है।",
    "Provide water bars at movement and construction joints; keep joints minimum and well detailed." to "मूवमेंट और निर्माण जोड़ों पर वॉटर बार दें; जोड़ न्यूनतम और अच्छी डिटेलिंग वाले रखें।",
    "Fill the tank slowly the first time and check for leakage before regular use." to "पहली बार टंकी धीरे-धीरे भरें और नियमित उपयोग से पहले रिसाव जाँचें।",
    "The PDFs below are Part 1 and Part 2, 2009 editions; verify the current 2021 edition with BIS." to "नीचे दिए PDF भाग 1 और भाग 2, 2009 संस्करण हैं; वर्तमान 2021 संस्करण BIS से सत्यापित करें।",
    "Hydrostatic pressure" to "जलस्थैतिक दाब",
    "h = depth of liquid (m); pressure is maximum at the base" to "h = तरल की गहराई (m); दाब आधार पर अधिकतम होता है",
    "Water load on base" to "आधार पर पानी का भार",
    "Volume in m³; add self-weight of the structure separately" to "आयतन m³ में; संरचना का स्वयं भार अलग से जोड़ें",
    "Concrete grade / water-cement ratio" to "कंक्रीट ग्रेड / जल-सीमेंट अनुपात",
    "Exposure and durability" to "एक्सपोज़र और टिकाऊपन",
    "Causes and control of cracking" to "क्रैक के कारण और नियंत्रण",
    "Joints and water bars" to "जोड़ और वॉटर बार",
    "RCC design requirements (Part 2)" to "RCC डिज़ाइन आवश्यकताएँ (भाग 2)",
    "Part 1 General : 2009" to "भाग 1 सामान्य : 2009",
    "Part 2 RCC : 2009" to "भाग 2 RCC : 2009",
    "General Construction in Steel" to "स्टील में सामान्य निर्माण",
    "Design of steel structures by the limit state method." to "सीमा अवस्था विधि से स्टील संरचनाओं का डिज़ाइन।",
    "Design is by the limit state method: factored loads are checked against design strength." to "डिज़ाइन सीमा अवस्था विधि से होता है: गुणांकित भार डिज़ाइन सामर्थ्य से जाँचे जाते हैं।",
    "Material safety factor γm0 = 1.10 for yielding and γm1 = 1.25 for rupture." to "सामग्री सुरक्षा गुणांक γm0 = 1.10 पराभव के लिए और γm1 = 1.25 विदरण के लिए है।",
    "Keep the slenderness ratio (KL/r) of a main compression member within 180." to "मुख्य संपीडन सदस्य का तनुता अनुपात (KL/r) 180 के भीतर रखें।",
    "Classify the section first — plastic, compact, semi-compact or slender — before calculating strength." to "सामर्थ्य निकालने से पहले सेक्शन का वर्गीकरण करें — प्लास्टिक, कॉम्पैक्ट, सेमी-कॉम्पैक्ट या स्लेंडर।",
    "Check deflection too: floor beam live-load deflection is commonly limited to span/300." to "विक्षेपण भी जाँचें: फ़र्श बीम का चल-भार विक्षेपण आमतौर पर स्पैन/300 तक सीमित होता है।",
    "Check connections (bolts and welds) separately; a strong member with a weak joint still fails." to "कनेक्शन (बोल्ट और वेल्ड) अलग से जाँचें; कमज़ोर जोड़ वाला मज़बूत सदस्य भी विफल होता है।",
    "Tension strength (yielding)" to "तनाव सामर्थ्य (पराभव)",
    "Ag = gross area, fy = yield strength, γm0 = 1.10" to "Ag = सकल क्षेत्रफल, fy = पराभव सामर्थ्य, γm0 = 1.10",
    "Bending strength" to "आनमन सामर्थ्य",
    "Zp = plastic section modulus; βb depends on section class" to "Zp = प्लास्टिक सेक्शन मापांक; βb सेक्शन वर्ग पर निर्भर करता है",
    "Slenderness ratio" to "तनुता अनुपात",
    "K = effective length factor, L = length, r = radius of gyration" to "K = प्रभावी लंबाई गुणांक, L = लंबाई, r = परिभ्रमण त्रिज्या",
    "Limit state design" to "सीमा अवस्था डिज़ाइन",
    "Tension members" to "तनाव सदस्य",
    "Compression members" to "संपीडन सदस्य",
    "Bending members (beams)" to "आनमन सदस्य (बीम)",
    "Connections: bolts and welds" to "कनेक्शन: बोल्ट और वेल्ड",
    "Earthquake detailing" to "भूकंप डिटेलिंग",
    "Structural Steel Specification" to "संरचनात्मक स्टील विनिर्देश",
    "Grades and quality of hot-rolled structural steel." to "तप्त-बेल्लित संरचनात्मक स्टील के ग्रेड और गुणवत्ता।",
    "The grade number is the yield strength: E250 means fy = 250 MPa, E350 means fy = 350 MPa." to "ग्रेड संख्या ही पराभव सामर्थ्य है: E250 का अर्थ fy = 250 MPa, E350 का अर्थ fy = 350 MPa है।",
    "E250 (old Fe 410) has ultimate strength 410 MPa; E350 has 490 MPa." to "E250 (पुराना Fe 410) की चरम सामर्थ्य 410 MPa है; E350 की 490 MPa है।",
    "Yield strength reduces as thickness increases, so check the thickness range in the mill certificate." to "मोटाई बढ़ने पर पराभव सामर्थ्य घटती है, इसलिए मिल प्रमाणपत्र में मोटाई सीमा जाँचें।",
    "Quality A, BR, B0 and C differ by impact test: B0 is tested at 0 °C and C at −20 °C." to "गुणवत्ता A, BR, B0 और C प्रभाव परीक्षण से अलग हैं: B0 का परीक्षण 0 °C और C का −20 °C पर होता है।",
    "Always match the steel grade and quality with the drawing and the mill test certificate before fabrication." to "निर्माण से पहले स्टील ग्रेड और गुणवत्ता का मिलान चित्र और मिल परीक्षण प्रमाणपत्र से हमेशा करें।",
    "The PDF below is the 2011 edition; verify the current Part 1 edition with BIS." to "नीचे दिया PDF 2011 संस्करण है; वर्तमान भाग 1 संस्करण BIS से सत्यापित करें।",
    "Grade meaning" to "ग्रेड का अर्थ",
    "fu = ultimate tensile strength" to "fu = चरम तनाव सामर्थ्य",
    "Steel weight" to "स्टील का भार",
    "Density of steel = 7850 kg/m³" to "स्टील का घनत्व = 7850 kg/m³",
    "Grades and quality" to "ग्रेड और गुणवत्ता",
    "Chemical composition" to "रासायनिक संरचना",
    "Mechanical properties" to "यांत्रिक गुण",
    "Bend and impact tests" to "मोड़ और प्रभाव परीक्षण",
    "Marking and test certificate" to "चिह्नांकन और परीक्षण प्रमाणपत्र",
    "Coarse and Fine Aggregate for Concrete" to "कंक्रीट के लिए मोटा और महीन समुच्चय",
    "Quality and grading of sand and aggregate used in concrete." to "कंक्रीट में उपयोग रेत और समुच्चय की गुणवत्ता और ग्रेडिंग।",
    "Fine aggregate mostly passes the 4.75 mm sieve; coarse aggregate is mostly retained on it." to "महीन समुच्चय अधिकतर 4.75 mm छलनी से निकलता है; मोटा समुच्चय अधिकतर उस पर रुकता है।",
    "Sand grading zones run from Zone I (coarsest) to Zone IV (finest); Zone II is commonly preferred." to "रेत ग्रेडिंग ज़ोन I (सबसे मोटा) से IV (सबसे महीन) तक होते हैं; ज़ोन II आमतौर पर पसंद किया जाता है।",
    "Clay lumps should not exceed 1% by mass in fine or coarse aggregate." to "महीन या मोटे समुच्चय में मिट्टी के ढेले द्रव्यमान से 1% से अधिक नहीं होने चाहिए।",
    "For wearing surfaces, aggregate impact and crushing values should not exceed 30%." to "घिसाव सतहों के लिए समुच्चय प्रभाव और संदलन मान 30% से अधिक नहीं होने चाहिए।",
    "Combined flakiness and elongation index should be kept within 35%." to "संयुक्त परतदारपन और दीर्घीकरण सूचकांक 35% के भीतर रखा जाना चाहिए।",
    "Wash or reject aggregate with excess silt, clay coating or organic impurities before batching." to "अधिक गाद, मिट्टी परत या जैविक अशुद्धि वाले समुच्चय को बैचिंग से पहले धोएँ या अस्वीकार करें।",
    "Fineness modulus" to "महीनता मापांक",
    "Higher FM means coarser sand" to "अधिक FM का अर्थ मोटी रेत है",
    "Silt content" to "गाद की मात्रा",
    "Field jar test gives a quick idea; confirm by laboratory test" to "फ़ील्ड जार परीक्षण से त्वरित अनुमान मिलता है; प्रयोगशाला परीक्षण से निश्चित करें",
    "Classification of aggregate" to "समुच्चय का वर्गीकरण",
    "Quality and deleterious materials" to "गुणवत्ता और हानिकारक सामग्री",
    "Size and grading" to "आकार और ग्रेडिंग",
    "Fine aggregate grading zones" to "महीन समुच्चय ग्रेडिंग ज़ोन",
    "Sampling and testing" to "नमूनाकरण और परीक्षण",
    "Water tanks and liquid-retaining concrete structures. The PDF below is Part 1, 2009 edition; verify the current 2021 edition with BIS." to "पानी की टंकी और तरल रोकने वाली कंक्रीट संरचनाएँ। नीचे दिया PDF भाग 1, 2009 संस्करण है; वर्तमान 2021 संस्करण BIS से सत्यापित करें।",
    "Grades and quality of hot-rolled structural steel. The PDF below is the 2011 edition; verify the current Part 1 edition with BIS." to "तप्त-बेल्लित संरचनात्मक स्टील के ग्रेड और गुणवत्ता। नीचे दिया PDF 2011 संस्करण है; वर्तमान भाग 1 संस्करण BIS से सत्यापित करें।",
    "Hydrostatic pressure: p ≈ 9.81 × h (kPa), h = depth of liquid (m)" to "जलस्थैतिक दाब: p ≈ 9.81 × h (kPa), h = तरल की गहराई (m)",
    "Water load on base = 9.81 × Volume (kN)" to "आधार पर पानी का भार = 9.81 × आयतन (kN)",
    "Tension strength: Tdg = Ag × fy / γm0" to "तनाव सामर्थ्य: Tdg = Ag × fy / γm0",
    "Bending strength: Md = βb × Zp × fy / γm0" to "आनमन सामर्थ्य: Md = βb × Zp × fy / γm0",
    "Slenderness ratio: λ = KL / r" to "तनुता अनुपात: λ = KL / r",
    "Steel weight (kg) = Volume (m³) × 7850" to "स्टील का भार (kg) = आयतन (m³) × 7850",
    "Fineness modulus = Sum of cumulative % retained / 100" to "महीनता मापांक = संचयी % रुका हुआ का योग / 100",
    "Silt % = Silt volume / Sand volume × 100" to "गाद % = गाद आयतन / रेत आयतन × 100"
)

/** IS detail scroll jagah yaad rakho: PDF se back aane par top par na jaye. */
object IsScrollHolder { var code: String = ""; var index: Int = 0; var offset: Int = 0 }

/** In-app IS PDF viewer: downloads once to cache, renders pages with
 *  PdfRenderer and scrolls to the requested page. No external viewer. */
@Composable
fun IsPdfScreen(url: String, label: String, initialPage: Int, localPath: String? = null) {
    val context = LocalContext.current
    var renderer by remember(url, localPath) { mutableStateOf<PdfRenderer?>(null) }
    var descriptor by remember(url) { mutableStateOf<ParcelFileDescriptor?>(null) }
    var pageCount by remember(url) { mutableStateOf(0) }
    var failed by remember(url) { mutableStateOf(false) }
    var loading by remember(url) { mutableStateOf(true) }
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = maxOf(0, initialPage - 1))
    LaunchedEffect(url) {
        val result = withContext(Dispatchers.IO) {
            try {
                val dir = File(context.cacheDir, "is-pdf").apply { mkdirs() }
                val file = if (localPath != null) File(localPath)
                    else File(dir, url.hashCode().toString() + ".pdf")
                if (localPath != null && !file.exists()) return@withContext null
                if (localPath == null && (!file.exists() || file.length() < 1024)) {
                    val conn = URL(url).openConnection() as HttpURLConnection
                    conn.connectTimeout = 15000; conn.readTimeout = 30000
                    conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android) InSitEr/1.0")
                    try {
                        if (conn.responseCode != 200) return@withContext null
                        val tmp = File(dir, file.name + ".tmp")
                        conn.inputStream.use { input -> tmp.outputStream().use { input.copyTo(it) } }
                        if (!tmp.renameTo(file)) { tmp.copyTo(file, overwrite = true); tmp.delete() }
                    } finally { conn.disconnect() }
                }
                val fd = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
                fd to PdfRenderer(fd)
            } catch (e: Exception) { null }
        }
        loading = false
        if (result == null) failed = true
        else {
            descriptor = result.first; renderer = result.second
            pageCount = result.second.pageCount
        }
    }
    // Page count aane ke baad sahi page par jao (pehle scroll kho jata tha).
    LaunchedEffect(pageCount, initialPage) {
        if (pageCount > 0) {
            val target = (initialPage - 1).coerceIn(0, pageCount - 1)
            if (target > 0) listState.scrollToItem(target)
        }
    }
    DisposableEffect(url) {
        onDispose { try { renderer?.close() } catch (e: Exception) { }
            try { descriptor?.close() } catch (e: Exception) { } }
    }
    when {
        loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator(color = BrandOrange)
                Spacer(Modifier.height(12.dp))
                Text(trText("Loading PDF…", "PDF लोड हो रहा है…"))
            }
        }
        failed || renderer == null -> Column(
            Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(trText("The PDF could not be loaded. Check your internet connection.",
                "PDF लोड नहीं हो सका। अपना इंटरनेट कनेक्शन जाँचें।"), textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            Button(onClick = { openUrl(context, url) },
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                Text(trText("Open PDF", "PDF खोलें"))
            }
        }
        else -> LazyColumn(state = listState, modifier = Modifier.fillMaxSize()
            .background(Color(0xFF5B7186)).padding(horizontal = 8.dp)) {
            items(pageCount) { index ->
                var bmp by remember(url, index) { mutableStateOf<Bitmap?>(null) }
                LaunchedEffect(url, index) {
                    bmp = withContext(Dispatchers.IO) {
                        try {
                            val r = renderer ?: return@withContext null
                            synchronized(r) {
                                val page = r.openPage(index)
                                try {
                                    val w = 900
                                    val h = (w.toFloat() * page.height /
                                        maxOf(1, page.width)).toInt().coerceIn(200, 1600)
                                    val b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                                    b.eraseColor(android.graphics.Color.WHITE)
                                    page.render(b, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                                    b
                                } finally { page.close() }
                            }
                        } catch (e: Throwable) { null }
                    }
                }
                Column(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                    val image = bmp
                    if (image != null && !image.isRecycled) Image(
                        bitmap = image.asImageBitmap(), contentDescription = "Page " + (index + 1),
                        modifier = Modifier.fillMaxWidth().background(Color.White),
                        contentScale = ContentScale.FillWidth
                    ) else Box(Modifier.fillMaxWidth().height(420.dp).background(Color.White),
                        contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = BrandOrange)
                    }
                    Text("Page " + (index + 1) + " / " + pageCount, color = Color.White,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 4.dp))
                }
            }
        }
    }
}

data class IsCodeInfo(val code:String,val name:String,val about:String,val points:List<String>,
    val formulas:List<String>,val toc:List<Pair<String,Int>>,val pdfLabel:String,val pdfUrl:String,
    val extraPdfs:List<Pair<String,String>> = emptyList())
@Composable
fun IsCodesScreen(selectedCode: String?, onSelectedCode: (String?) -> Unit, onOpenPdf: (String, String, Int) -> Unit) {
    val appLang = LocalLanguage.current
    fun t(x: String) = when (appLang) {
        AppLanguage.HINDI -> IS_HI[x] ?: x
        AppLanguage.HINGLISH -> hinglishText(IS_HI[x] ?: x)
        AppLanguage.ENGLISH -> x
    }
    val context = LocalContext.current
    val codes = listOf(
        IsCodeInfo("IS 456","Plain and Reinforced Concrete","The main code for RCC design and construction.",
            listOf("Use minimum M20 grade for RCC; grade and cover increase with exposure condition.","Crack width should not exceed 0.3 mm in normal conditions.","Cure for at least 7 days (OPC) and 10 days with blended cement.","Check cover, development length and lap length for the member and exposure condition."),
            listOf("Development length: Ld = φ × σs / (4 × τbd)","Cube strength (MPa) = Failure load (N) / Area (mm²)"),
            listOf("Concrete grades" to 29,"Durability" to 30,"Curing" to 41,"Acceptance criteria" to 42,"Beams" to 49,"Development length" to 55,"Deflection" to 88,"Cracking" to 89),
            "IS 456 : 2000 PDF","https://law.resource.org/pub/in/bis/S03/is.456.2000.pdf"),
        IsCodeInfo("IS 516","Methods of Tests for Strength of Concrete","Methods for cube, UPV and rebound hammer tests. The PDF below is the old 1959 edition; verify the current part-wise edition with BIS.",
            listOf("A cube result is the average of three specimens.","The 7-day result is only an early indication; final acceptance is based on the 28-day result.","UPV indicates concrete uniformity and quality; it is not a direct strength certificate.","The rebound hammer indicates surface hardness; do not convert it directly into strength."),
            listOf("Cube MPa = Load (kN) × 1000 / 22,500","UPV velocity = Path length / Time"),
            listOf("Test specimen" to 12,"Specimen curing" to 14,"Compressive strength" to 16,"Flexural strength" to 21,"Age at test / report" to 23),
            "IS 516 : 1959 PDF","https://law.resource.org/pub/in/bis/S03/is.516.1959.pdf"),
        IsCodeInfo("IS 1893","Earthquake Resistant Design","Seismic zones, earthquake forces and design. The PDF below is Part 1, 2002 edition; verify the current 2016 edition with BIS.",
            listOf("First confirm the seismic zone of the site (II to V).","Importance factor is higher for important buildings such as hospitals and schools.","Identify weak points first, such as soft storeys, irregular shapes and short columns."),
            listOf("Base shear: VB = Ah × W","Ah = (Z/2) × (I/R) × (Sa/g)","Period approx: T ≈ 0.075 × h^0.75"),
            listOf("Zone / importance factor" to 17,"Irregular building" to 22,"Base shear" to 28,"Fundamental period" to 28,"Storey drift" to 31),
            "IS 1893 (Part 1) : 2002 PDF","https://law.resource.org/pub/in/bis/S03/is.1893.1.2002.pdf"),
        IsCodeInfo("IS 13920","Ductile Detailing of RC Structures","Beam and column detailing rules for earthquake areas. The PDF below is the 1993 edition; verify the current 2016 edition and amendments with BIS.",
            listOf("Strong column, weak beam.","Always provide confinement ties (close stirrups) in beam-column joints.","Do not place lap splices in hinge zones."),
            listOf("Hinge zone ties spacing ≤ min(d/4, 8φ, 100 mm) — confirm with the current edition"),
            listOf("Scope" to 6,"Beam detailing" to 8,"Column detailing" to 10,"Special confining reinforcement" to 13,"Shear wall" to 17),
            "IS 13920 : 1993 PDF","https://law.resource.org/pub/in/bis/S03/is.13920.1993.pdf"),
        IsCodeInfo("IS 875","Design Loads for Buildings","Dead load, imposed load and wind load (Parts 1, 2 and 3).",
            listOf("Part 1: dead load. Part 2: imposed or live load. Part 3: wind load.","Choose the correct load combination; do not design for only one load."),
            listOf("Wind pressure: pz = 0.6 × Vz²","Vz = Vb × k1 × k2 × k3 × k4","Example: 1.5 × (DL + LL)"),
            listOf("Dead load unit weight (Part 1)" to 9,"Basic wind speed (Part 3)" to 12,"Design wind pressure (Part 3)" to 16,"Pressure coefficients (Part 3)" to 17),
            "IS 875 (Part 3) Wind PDF","https://law.resource.org/pub/in/bis/S03/is.875.3.1987.pdf",
            listOf("IS 875 (Part 1) Dead Load PDF" to "https://law.resource.org/pub/in/bis/S03/is.875.1.1987.pdf", "IS 875 (Part 2) Imposed Load PDF" to "https://law.resource.org/pub/in/bis/S03/is.875.2.1987.pdf")),
        IsCodeInfo("IS 15988","Seismic Evaluation and Retrofitting","Earthquake safety evaluation and strengthening of existing buildings.",
            listOf("First screen the building: cracks, soft storeys, irregularities and old drawings or records.","Then carry out detailed evaluation by a qualified engineer.","Weak members can be strengthened by jacketing, bracing or shear walls."),
            listOf("DCR = Demand / Capacity (DCR above 1 means retrofitting is needed)"),
            listOf("Scope" to 6,"Preliminary evaluation" to 9,"Detailed evaluation" to 13,"Strengthening / jacketing" to 15,"Removing irregularity" to 16),
            "IS 15988 : 2013 PDF","https://law.resource.org/pub/in/bis/S03/is.15988.2013.pdf"),
        IsCodeInfo("IS 3370","Concrete Structures for Storage of Liquids","Water tanks and liquid-retaining concrete structures. The PDF below is Part 1, 2009 edition; verify the current 2021 edition with BIS.",
            listOf("For RCC liquid-retaining structures use minimum M30 grade, maximum water-cement ratio 0.45 and minimum cement content 320 kg/m³.","Treat the liquid face as severe exposure; give proper cover and dense, low-permeability concrete.","Control cracking with closely spaced small-diameter bars; leakage usually starts at cracks and joints.","Provide water bars at movement and construction joints; keep joints minimum and well detailed.","Fill the tank slowly the first time and check for leakage before regular use."),
            listOf("Hydrostatic pressure: p ≈ 9.81 × h (kPa), h = depth of liquid (m)","Water load on base = 9.81 × Volume (kN)"),
            listOf("Concrete grade / water-cement ratio" to 5,"Exposure and durability" to 5,"Causes and control of cracking" to 7,"Joints and water bars" to 9),
            "IS 3370 (Part 1) : 2009 PDF","https://law.resource.org/pub/in/bis/S03/is.3370.1.2009.pdf",
            listOf("IS 3370 (Part 2) : 2009 PDF" to "https://law.resource.org/pub/in/bis/S03/is.3370.2.2009.pdf")),
        IsCodeInfo("IS 800","General Construction in Steel","Design of steel structures by the limit state method.",
            listOf("Design is by the limit state method: factored loads are checked against design strength.","Material safety factor γm0 = 1.10 for yielding and γm1 = 1.25 for rupture.","Keep the slenderness ratio (KL/r) of a main compression member within 180.","Classify the section first — plastic, compact, semi-compact or slender — before calculating strength.","Check deflection too: floor beam live-load deflection is commonly limited to span/300.","Check connections (bolts and welds) separately; a strong member with a weak joint still fails."),
            listOf("Tension strength: Tdg = Ag × fy / γm0","Bending strength: Md = βb × Zp × fy / γm0","Slenderness ratio: λ = KL / r"),
            listOf("Limit state design" to 37,"Tension members" to 42,"Compression members" to 44,"Bending members (beams)" to 62,"Connections: bolts and welds" to 83,"Earthquake detailing" to 97),
            "IS 800 : 2007 PDF","https://law.resource.org/pub/in/bis/S03/is.800.2007.pdf"),
        IsCodeInfo("IS 2062","Structural Steel Specification","Grades and quality of hot-rolled structural steel. The PDF below is the 2011 edition; verify the current Part 1 edition with BIS.",
            listOf("The grade number is the yield strength: E250 means fy = 250 MPa, E350 means fy = 350 MPa.","E250 (old Fe 410) has ultimate strength 410 MPa; E350 has 490 MPa.","Yield strength reduces as thickness increases, so check the thickness range in the mill certificate.","Quality A, BR, B0 and C differ by impact test: B0 is tested at 0 °C and C at −20 °C.","Always match the steel grade and quality with the drawing and the mill test certificate before fabrication."),
            listOf("E250 → fy = 250 MPa, fu = 410 MPa","Steel weight (kg) = Volume (m³) × 7850"),
            listOf("Grades and quality" to 6,"Chemical composition" to 7,"Mechanical properties" to 8,"Bend and impact tests" to 11,"Marking and test certificate" to 13),
            "IS 2062 : 2011 PDF","https://law.resource.org/pub/in/bis/S10/is.2062.2011.pdf"),
        IsCodeInfo("IS 383","Coarse and Fine Aggregate for Concrete","Quality and grading of sand and aggregate used in concrete.",
            listOf("Fine aggregate mostly passes the 4.75 mm sieve; coarse aggregate is mostly retained on it.","Sand grading zones run from Zone I (coarsest) to Zone IV (finest); Zone II is commonly preferred.","Clay lumps should not exceed 1% by mass in fine or coarse aggregate.","For wearing surfaces, aggregate impact and crushing values should not exceed 30%.","Combined flakiness and elongation index should be kept within 35%.","Wash or reject aggregate with excess silt, clay coating or organic impurities before batching."),
            listOf("Fineness modulus = Sum of cumulative % retained / 100","Silt % = Silt volume / Sand volume × 100"),
            listOf("Classification of aggregate" to 4,"Quality and deleterious materials" to 4,"Size and grading" to 9,"Fine aggregate grading zones" to 10,"Sampling and testing" to 12),
            "IS 383 : 2016 PDF","https://law.resource.org/pub/in/bis/S03/is.383.2016.pdf")
    )
    val sel = codes.firstOrNull { it.code == selectedCode }
    if (sel == null) {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item {
                Text(t("Tap a code to see important points, formulas and the table of contents first. Open the PDF with the button below."), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(12.dp))
            }
            items(codes) { c ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).clickable { onSelectedCode(c.code) }, shape = RoundedCornerShape(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .width(96.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(BrandOrange.copy(alpha = 0.12f))
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(c.code, fontWeight = FontWeight.Bold, color = BrandOrange)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(t(c.name), fontWeight = FontWeight.SemiBold)
                            Text(t("⭐ Important points · Formulas · PDF"), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text("›", fontWeight = FontWeight.Bold, color = Navy)
                    }
                }
            }
        }
    } else {
        val detailState = rememberLazyListState(
            initialFirstVisibleItemIndex = if (IsScrollHolder.code == sel.code) IsScrollHolder.index else 0,
            initialFirstVisibleItemScrollOffset = if (IsScrollHolder.code == sel.code) IsScrollHolder.offset else 0)
        LaunchedEffect(detailState, sel.code) {
            snapshotFlow { detailState.firstVisibleItemIndex to detailState.firstVisibleItemScrollOffset }
                .collect { (i, o) -> IsScrollHolder.code = sel.code; IsScrollHolder.index = i; IsScrollHolder.offset = o }
        }
        LazyColumn(state = detailState, modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item {
                Text(sel.code + " — " + t(sel.name), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(t(sel.about), color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(12.dp))
                Text(t("⭐ Important Points"), fontWeight = FontWeight.Bold)
                sel.points.forEach { Text("•  " + t(it), Modifier.padding(vertical = 3.dp)) }
                Spacer(Modifier.height(12.dp))
                Text(t("🧮 Formula / Quick Check"), fontWeight = FontWeight.Bold)
                sel.formulas.forEach { Text(t(it), Modifier.padding(vertical = 3.dp), fontWeight = FontWeight.SemiBold) }
                Spacer(Modifier.height(12.dp))
                Text(t("📑 Table of Contents"), fontWeight = FontWeight.Bold)
                Text(t("Tap an important topic to open the PDF directly on that page. Page numbers are PDF viewer page numbers."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            items(sel.toc) { (topic, page) ->
                Row(modifier = Modifier.fillMaxWidth().clickable { onOpenPdf(sel.pdfUrl, sel.code + " PDF", page) }.padding(vertical = 10.dp)) {
                    Text(t(topic), Modifier.weight(1f))
                    Text(t("Page ") + page + " ›", color = BrandOrange, fontWeight = FontWeight.Bold)
                }
            }
            item {
                Spacer(Modifier.height(12.dp))
                Button(onClick = { onOpenPdf(sel.pdfUrl, sel.code + " PDF", 1) }, modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) { Text(t("📄 Open ") + sel.pdfLabel) }
                sel.extraPdfs.forEach { (extraLabel, extraUrl) ->
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = { onOpenPdf(extraUrl, sel.code + " PDF", 1) },
                        modifier = Modifier.fillMaxWidth()) { Text(t("📄 Open ") + extraLabel) }
                }
                Spacer(Modifier.height(8.dp))
                Text(t("Source: a standard published by BIS; copyright belongs to BIS. InSitEr does not host it. Verify the current edition and amendments with BIS (bis.gov.in)."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

// ---------------- Calculator (simple, offline, estimate only) ----------------

@Composable
fun CalculatorScreen(onBack: () -> Unit = {}) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("insiter_calc", android.content.Context.MODE_PRIVATE) }
    var expr by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("0") }
    var showHistory by remember { mutableStateOf(false) }
    var confirmClearHist by remember { mutableStateOf(false) }
    var history by remember { mutableStateOf(prefs.getString("history","")?.split("\n")?.filter{it.isNotBlank()} ?: emptyList()) }
    fun eval(e:String): Double? {
        val parser = object {
            var pos=0; val s=e.replace("x","*")
            fun peek(): Char? = if(pos<s.length) s[pos] else null
            fun parseExpr(): Double { var v=parseTerm(); while(peek()=='+'||peek()=='-'){ val op=s[pos++]; val r=parseTerm(); v=if(op=='+')v+r else v-r }; return v }
            fun parseTerm(): Double { var v=parseFactor(); while(peek()=='*'||peek()=='/'){ val op=s[pos++]; val r=parseFactor(); v=if(op=='*')v*r else v/r }; return v }
            fun parseFactor(): Double { if(peek()=='-'){pos++; return -parseFactor()}
                if(peek()=='('){pos++; val v=parseExpr(); if(peek()==')')pos++; return v}
                val start=pos; while(pos<s.length&&(s[pos].isDigit()||s[pos]=='.'))pos++
                return s.substring(start,pos).toDouble() }
        }
        return try{ val v=parser.parseExpr(); if(parser.pos!=parser.s.length||v.isNaN()||v.isInfinite()) null else v }catch(ex:Exception){ null }
    }
    fun fmt(v:Double)=if(v%1.0==0.0) v.toLong().toString() else String.format(Locale.ENGLISH,"%.4f",v).trimEnd('0').trimEnd('.')
    fun press(k:String){
        when(k){
            "C"->{expr="";result="0"}
            "⌫"->expr=expr.dropLast(1)
            "="->{ val v=eval(expr); if(v!=null){ result=fmt(v)
                history=(listOf("$expr = $result")+history).take(12); prefs.edit().putString("history",history.joinToString("\n")).apply(); expr=result } }
            else->{ expr+=k; eval(expr)?.let{ result=fmt(it) } }
        }
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Row(verticalAlignment=Alignment.CenterVertically){ Column(Modifier.weight(1f)){ Text("Simple calculator",color=MaterialTheme.colorScheme.onSurfaceVariant) }
            IconButton(onClick={showHistory=!showHistory}){ Icon(Icons.Filled.Schedule,contentDescription="History") } }
        Spacer(Modifier.height(12.dp))
        Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(18.dp),colors=CardDefaults.cardColors(containerColor=Navy,contentColor=Color.White)){
            Column(Modifier.padding(18.dp)){ Text(expr.ifBlank{"0"},color=Color.White.copy(alpha=.75f)); Text(result,style=MaterialTheme.typography.headlineLarge,fontWeight=FontWeight.Bold,color=Color.White) } }
        Spacer(Modifier.height(12.dp))
        listOf(listOf("C","⌫","%","/"),listOf("7","8","9","x"),listOf("4","5","6","-"),listOf("1","2","3","+"),listOf("(","0",".",")"),listOf("±","=")).forEach{row->
            Row(Modifier.fillMaxWidth()){ row.forEach{k-> Button(onClick={press(if(k=="%")"/100" else k)},modifier=Modifier.weight(1f).padding(4.dp).height(56.dp),
                colors=ButtonDefaults.buttonColors(containerColor=if(k=="=") BrandOrange else MaterialTheme.colorScheme.surfaceVariant,contentColor=if(k=="=") Color.White else MaterialTheme.colorScheme.onSurface)){Text(k,fontWeight=FontWeight.Bold)} } } }
        if(showHistory){ Spacer(Modifier.height(16.dp)); SectionTitle("History"); Text("Recent 12 calculations, saved only on this phone.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
            if(history.isEmpty()) EmptyText("No calculation yet.") else history.forEach{ Text(it,Modifier.padding(vertical=6.dp)) }
            TextButton(onClick={confirmClearHist=true}){Text(trText("Clear all","सभी हटाएँ"))} }
        Spacer(Modifier.height(12.dp)); Text("Unit conversion coming soon: m-ft, mm-inch, kg-lb.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
    }
    if (confirmClearHist) {
        ConfirmDeleteDialog(
            trText("Calculation history", "गणना हिस्ट्री"),
            onDismiss = { confirmClearHist = false },
            onConfirm = {
                history = emptyList(); prefs.edit().remove("history").apply()
                confirmClearHist = false
            },
            permanent = true
        )
    }
}

// ---------------- Sites list ----------------

@Composable
fun SitesScreen(
    data: AppData,
    onAddSite: () -> Unit,
    onOpenSite: (Long) -> Unit,
    onRenameSite: (Building) -> Unit,
    onDeleteSite: (Building) -> Unit = {},
    onTogglePin: (Building) -> Unit = {}
) {
    val strings = LocalStrings.current
    val context = androidx.compose.ui.platform.LocalContext.current
    var menuSiteId by remember { mutableStateOf<Long?>(null) }
    var deleteSiteTarget by remember { mutableStateOf<Building?>(null) }
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Spacer(Modifier.weight(1f))
                Button(onClick = onAddSite, colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(4.dp)); Text("Add New Site")
                }
            }
            Text("Tap a site to open its dashboard.", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(4.dp))
            Spacer(Modifier.height(8.dp))
            if (data.buildings.isEmpty()) {
                EmptyText(strings.noSitesYet)
            }
        }
        items(data.buildings.sortedByDescending { it.pinned }) { site ->
            val crackCount = data.cracks.count { it.buildingId == site.id }
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onOpenSite(site.id) },
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (site.photoPath.isNotBlank()) {
                        PhotoThumb(site.photoPath,
                            Modifier.size(64.dp).clip(RoundedCornerShape(14.dp)),
                            maxDimension = 256)
                    } else {
                        Box(Modifier.size(64.dp).clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFE3F0FB)),
                            contentAlignment = Alignment.Center) {
                            Text("🏢", style = MaterialTheme.typography.headlineSmall)
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text((if (site.pinned) "📌 " else "") + site.name,
                            fontWeight = FontWeight.Bold)
                        Text(
                            listOf(site.type, site.address)
                                .filter { it.isNotBlank() }.joinToString(" | "),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            "$crackCount " + trText("crack photos", "क्रैक फ़ोटो"),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Box {
                        IconButton(onClick = { menuSiteId = site.id }) {
                            Icon(
                                Icons.Filled.MoreVert,
                                contentDescription = trText("Site options", "साइट विकल्प")
                            )
                        }
                        DropdownMenu(
                            expanded = menuSiteId == site.id,
                            onDismissRequest = { menuSiteId = null },
                            modifier = Modifier.width(264.dp)
                        ) {
                            DropdownMenuItem(
                                text = { Text(if (site.pinned) trText("Unpin", "पिन हटाएँ")
                                    else trText("Pin", "पिन करें")) },
                                leadingIcon = { Icon(Icons.Filled.PushPin, contentDescription = null) },
                                onClick = { menuSiteId = null; onTogglePin(site) }
                            )
                            DropdownMenuItem(
                                text = { Text(trText("Edit Site", "साइट बदलें")) },
                                leadingIcon = { Icon(Icons.Filled.Edit, contentDescription = null) },
                                onClick = { menuSiteId = null; onRenameSite(site) }
                            )
                            DropdownMenuItem(
                                text = { Text(trText("Open in Google Maps", "Google Maps में खोलें")) },
                                leadingIcon = { Icon(Icons.Filled.Place, contentDescription = null) },
                                enabled = site.mapsUrl.isNotBlank(),
                                onClick = {
                                    menuSiteId = null
                                    if (site.mapsUrl.isNotBlank()) openUrl(context, site.mapsUrl)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(trText("Delete", "हटाएँ")) },
                                leadingIcon = { Icon(Icons.Filled.Delete, contentDescription = null) },
                                onClick = { menuSiteId = null; deleteSiteTarget = site }
                            )
                        }
                    }
                }
            }
        }
    }
    deleteSiteTarget?.let { site ->
        ConfirmDeleteDialog(site.name,
            onDismiss = { deleteSiteTarget = null },
            onConfirm = { onDeleteSite(site); deleteSiteTarget = null })
    }
}

// ---------------- Due ----------------

@Composable
fun DueScreen(
    vm: AppViewModel, data: AppData,
    onAddReminder: () -> Unit,
    onOpenCrack: (Long) -> Unit,
    onOpenPour: (Long) -> Unit
) {
    val strings = LocalStrings.current
    var deleteReminder by remember { mutableStateOf<com.insiter.app.data.Reminder?>(null) }
    val dues = buildDueItems(data)
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Button(onClick = onAddReminder, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Filled.Add, contentDescription = null)
                Spacer(Modifier.width(6.dp)); Text(strings.addReminder)
            }
            Spacer(Modifier.height(8.dp))
            Text(
strings.dueNote,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
            if (dues.isEmpty()) {
                EmptyText(strings.nothingDue)
            }
        }
        items(dues) { due ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.weight(1f)) {
                    DueRow(due, onClick = {
                        when (due.kind) {
                            DueKind.CUBE -> onOpenPour(due.refId)
                            DueKind.CRACK -> onOpenCrack(due.refId)
                            DueKind.REMINDER -> Unit
                        }
                    })
                }
                if (!due.done && due.kind != DueKind.CUBE) {
                    IconButton(onClick = {
                        when (due.kind) {
                            DueKind.CRACK -> data.cracks.firstOrNull { it.id == due.refId }
                                ?.let { vm.saveCrack(it.copy(done = true)) }
                            DueKind.REMINDER -> data.reminders.firstOrNull { it.id == due.refId }
                                ?.let { vm.saveReminder(it.copy(done = true)) }
                            DueKind.CUBE -> Unit
                        }
                    }) {
                        Icon(
                            Icons.Filled.Check, contentDescription = "Mark done",
                            tint = BrandBlue
                        )
                    }
                }
                if (due.kind == DueKind.REMINDER) {
                    IconButton(onClick = {
                        deleteReminder = data.reminders.firstOrNull { it.id == due.refId }
                    }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete reminder")
                    }
                }
            }
        }
    }
    deleteReminder?.let { r ->
        ConfirmDeleteDialog(r.title,
            onDismiss = { deleteReminder = null },
            onConfirm = { vm.deleteReminder(r); deleteReminder = null })
    }
}

// ---------------- Reports and PDF tools ----------------

@Composable
fun ReportsScreen(vm: AppViewModel, data: AppData, presetSiteId: Long? = null,
    onOpenPdf: (String, String) -> Unit = { _, _ -> }, onBack: () -> Unit = {}) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var preparedBy by remember { mutableStateOf("") }
    var quality by remember { mutableStateOf(PdfQuality.HIGH) }
    var busy by remember { mutableStateOf(false) }
    var lastOutput by remember { mutableStateOf<OutputFile?>(null) }
    var deleteReport by remember { mutableStateOf<ReportRecord?>(null) }
    var clearReportsSite by remember { mutableStateOf<Building?>(null) }
    var menuReportId by remember { mutableStateOf<Long?>(null) }
    var editReport by remember { mutableStateOf<ReportRecord?>(null) }
    var editName by remember { mutableStateOf("") }
    var showPdfList by remember { mutableStateOf(presetSiteId != null) }
    var scanPages by remember { mutableStateOf<List<String>>(emptyList()) }
    var scanVersion by remember { mutableStateOf(0) }
    var scanCameraPath by remember { mutableStateOf("") }
    var autoScanned by remember { mutableStateOf(false) }
    val scannerMode = presetSiteId == null
    val shownSites = if (presetSiteId != null)
        data.buildings.filter { it.id == presetSiteId } else data.buildings
    val shownReports = data.reports
        .filter { presetSiteId == null || it.buildingId == presetSiteId }
        .sortedByDescending { it.createdAt }

    fun runTool(label: String, after: ((OutputFile) -> Unit)? = null,
                produce: suspend () -> OutputFile?) {
        if (busy) return
        busy = true
        scope.launch {
            val output = try {
                withContext(Dispatchers.IO) { produce() }
            } catch (e: Throwable) { null }
            busy = false
            if (output == null) {
                Toast.makeText(context, strings.failedTryAgain, Toast.LENGTH_LONG).show()
            } else {
                lastOutput = output.copy(label = label)
                if (output.mimeType == "application/pdf") {
                    vm.addReport(ReportRecord(buildingId = presetSiteId ?: 0L,
                        siteName = label, fileName = output.file.name,
                        filePath = output.file.absolutePath))
                    showPdfList = true
                }
                after?.invoke(output)
            }
        }
    }

    val imagesToPdfPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia()
    ) { uris ->
        if (uris.isNotEmpty()) {
            runTool(strings.imagesToPdf) {
                imagesToPdf(context, uris, quality)?.let {
                    OutputFile(it, "application/pdf", strings.imagesToPdf)
                }
            }
        }
    }
    val compressImagesPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia()
    ) { uris ->
        if (uris.isNotEmpty()) {
            runTool(strings.compressImages) { compressImages(context, uris, quality) }
        }
    }
    val compressPdfPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runTool(strings.compressPdf) {
                compressPdf(context, uri, quality)?.let {
                    OutputFile(it, "application/pdf", strings.compressPdf)
                }
            }
        }
    }

    val scanCamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && scanCameraPath.isNotBlank()) scope.launch {
            val stored = withContext(Dispatchers.IO) { compressPhotoFileInPlace(scanCameraPath, 2400, 92) }
            scanPages = scanPages + stored
        }
    }
    fun launchScanCamera() {
        val file = newCameraFile(context); scanCameraPath = file.absolutePath
        scanCamera.launch(fileUri(context, file))
    }
    val scanGallery = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia()
    ) { uris ->
        if (uris.isNotEmpty()) scope.launch {
            val paths = withContext(Dispatchers.IO) {
                uris.mapNotNull { copyPhotoToApp(context, it) }
            }
            scanPages = scanPages + paths
        }
    }
    // Scanner khulte hi camera direct (sirf pehli baar).
    LaunchedEffect(Unit) {
        if (scannerMode && !autoScanned) { autoScanned = true; launchScanCamera() }
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        if (scannerMode) item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.CameraAlt, contentDescription = null,
                        tint = BrandOrange, modifier = Modifier.size(44.dp))
                    Spacer(Modifier.height(8.dp))
                    Text(trText("Scan document", "दस्तावेज़ स्कैन करें"),
                        fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Text(trText("Point camera at document", "कैमरा दस्तावेज़ की ओर रखें"),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.fillMaxWidth()) {
                        Button(onClick = { launchScanCamera() }, modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                            Text(if (scanPages.isEmpty()) trText("Scan Now", "अभी स्कैन करें")
                                else trText("Add Page", "पेज जोड़ें"))
                        }
                        Spacer(Modifier.width(8.dp))
                        OutlinedButton(onClick = {
                            scanGallery.launch(PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageOnly))
                        }, modifier = Modifier.weight(1f)) {
                            Text(trText("Gallery", "गैलरी"))
                        }
                    }
                    scanPages.forEachIndexed { index, path ->
                        Spacer(Modifier.height(10.dp))
                        PhotoThumb(path, Modifier.fillMaxWidth().height(200.dp)
                            .clip(RoundedCornerShape(14.dp)), version = scanVersion)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(trText("Page", "पेज") + " " + (index + 1),
                                modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold,
                                maxLines = 1)
                            IconButton(onClick = { scanPages = scanPages - path }) {
                                Icon(Icons.Filled.Delete, contentDescription = strings.delete)
                            }
                        }
                        val enhancedMsg = trText("Enhanced", "एन्हांस हो गया")
                        val rotatedMsg = trText("Rotated", "घूम गया")
                        val croppedMsg = trText("Cropped", "क्रॉप हो गया")
                        Row(Modifier.fillMaxWidth()) {
                            TextButton(onClick = {
                                scope.launch {
                                    try { withContext(Dispatchers.IO) { enhancePhotoFile(path) } }
                                    catch (e: Throwable) { }
                                    scanVersion++
                                    Toast.makeText(context, enhancedMsg, Toast.LENGTH_SHORT).show()
                                }
                            }, modifier = Modifier.weight(1f)) {
                                Text(trText("Enhance", "एन्हांस"), maxLines = 1) }
                            TextButton(onClick = {
                                scope.launch {
                                    try { withContext(Dispatchers.IO) { rotatePhotoFile(path) } }
                                    catch (e: Throwable) { }
                                    scanVersion++
                                    Toast.makeText(context, rotatedMsg, Toast.LENGTH_SHORT).show()
                                }
                            }, modifier = Modifier.weight(1f)) {
                                Text(trText("Rotate", "घुमाएँ"), maxLines = 1) }
                            TextButton(onClick = {
                                scope.launch {
                                    try { withContext(Dispatchers.IO) { cropPhotoCenter43(path) } }
                                    catch (e: Throwable) { }
                                    scanVersion++
                                    Toast.makeText(context, croppedMsg, Toast.LENGTH_SHORT).show()
                                }
                            }, modifier = Modifier.weight(1f)) {
                                Text("Crop 4:3", maxLines = 1) }
                        }
                    }
                    if (scanPages.isNotEmpty()) {
                        OptionField(
                            trText("Quality", "क्वालिटी"), qualityLabel(quality, strings),
                            PdfQuality.values().map { qualityLabel(it, strings) }
                        ) { label ->
                            quality = PdfQuality.values()
                                .firstOrNull { qualityLabel(it, strings) == label }
                                ?: PdfQuality.HIGH
                        }
                        Text(trText("High quality is best. Small size compresses the PDF.",
                            "हाई क्वालिटी सबसे अच्छी है। छोटा आकार PDF कंप्रेस करता है।"),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        val scannerLabel = trText("Scanner PDF", "स्कैनर PDF")
                        val compressedLabel = trText("Compressed PDF", "कंप्रेस PDF")
                        Row(Modifier.fillMaxWidth()) {
                            Button(onClick = {
                                val pages = scanPages
                                runTool(scannerLabel) {
                                    val uris = pages.map { android.net.Uri.fromFile(java.io.File(it)) }
                                    imagesToPdf(context, uris, quality)?.let { f ->
                                        OutputFile(f, "application/pdf", "Scanner PDF")
                                    }
                                }
                                scanPages = emptyList()
                            }, enabled = !busy, modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = Navy)) {
                                Text(trText("Save PDF", "PDF सेव करें"))
                            }
                            Spacer(Modifier.width(8.dp))
                            Button(onClick = {
                                val pages = scanPages
                                runTool(scannerLabel,
                                    after = { out -> shareFile(context, out.file, out.mimeType, strings.share) }) {
                                    val uris = pages.map { android.net.Uri.fromFile(java.io.File(it)) }
                                    imagesToPdf(context, uris, quality)?.let { f ->
                                        OutputFile(f, "application/pdf", "Scanner PDF")
                                    }
                                }
                                scanPages = emptyList()
                            }, enabled = !busy, modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                                Text(strings.share)
                            }
                            Spacer(Modifier.width(8.dp))
                            OutlinedButton(onClick = {
                                val pages = scanPages
                                runTool(compressedLabel) {
                                    val uris = pages.map { android.net.Uri.fromFile(java.io.File(it)) }
                                    imagesToPdf(context, uris, PdfQuality.SMALL)?.let { f ->
                                        OutputFile(f, "application/pdf", "Compressed PDF")
                                    }
                                }
                                scanPages = emptyList()
                            }, enabled = !busy, modifier = Modifier.weight(1f)) {
                                Text(trText("Compress", "कंप्रेस"))
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    OutlinedButton(onClick = { showPdfList = !showPdfList },
                        modifier = Modifier.fillMaxWidth()) {
                        Text(trText("PDF List", "PDF सूची") + " (" + shownReports.size + ")")
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            SectionTitle(strings.pdfTools)
            OutlinedButton(onClick = {
                imagesToPdfPicker.launch(PickVisualMediaRequest(
                    ActivityResultContracts.PickVisualMedia.ImageOnly))
            }, enabled = !busy, modifier = Modifier.fillMaxWidth()) { Text(strings.imagesToPdf) }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = { compressPdfPicker.launch(arrayOf("application/pdf")) },
                enabled = !busy, modifier = Modifier.fillMaxWidth()) { Text(strings.compressPdf) }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = {
                compressImagesPicker.launch(PickVisualMediaRequest(
                    ActivityResultContracts.PickVisualMedia.ImageOnly))
            }, enabled = !busy, modifier = Modifier.fillMaxWidth()) { Text(strings.compressImages) }
            if (busy) {
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(Modifier.fillMaxWidth(), color = BrandOrange)
            }
            lastOutput?.let { output ->
                Spacer(Modifier.height(12.dp))
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
                    Column(Modifier.padding(14.dp)) {
                        Text(output.label, fontWeight = FontWeight.Bold)
                        Text(output.file.name + " | " + formatFileSize(output.file.length()),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(8.dp))
                        Row {
                            Button(onClick = {
                                if (output.mimeType == "application/pdf")
                                    onOpenPdf(output.file.absolutePath, output.file.name)
                                else openFile(context, output.file, output.mimeType)
                            }, modifier = Modifier.weight(1f)) { Text(strings.open) }
                            Spacer(Modifier.width(8.dp))
                            OutlinedButton(onClick = {
                                shareFile(context, output.file, output.mimeType, strings.share)
                            }, modifier = Modifier.weight(1f)) { Text(strings.share) }
                        }
                    }
                }
            }
        }
        if (!scannerMode) item {
            SectionTitle(strings.sitePdfReport)
            Text(
                strings.sitePdfNote,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FormField(strings.preparedBy, preparedBy) { preparedBy = it }
            OptionField(
                strings.quality, qualityLabel(quality, strings),
                PdfQuality.values().map { qualityLabel(it, strings) }
            ) { label ->
                quality = PdfQuality.values()
                    .firstOrNull { qualityLabel(it, strings) == label }
                    ?: PdfQuality.BALANCED
            }
            Text(
                "${qualityLabel(quality, strings)}: max ${quality.maxDimension} px, " +
                    "JPEG ${quality.jpegQuality}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (busy) {
                Spacer(Modifier.height(8.dp))
                Text(strings.generating, color = BrandOrange, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(8.dp))
            if (data.buildings.isEmpty()) EmptyText(strings.addSiteFirst)
        }
        items(data.buildings) { site ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(site.name, fontWeight = FontWeight.Bold)
                    Text(
                        site.type,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Row {
                        Button(
                            onClick = {
                                runTool(strings.sitePdfReport) {
                                    val file = generateSitePdf(
                                        context, site,
                                        data.members.filter { it.buildingId == site.id },
                                        data.photos.filter { it.buildingId == site.id },
                                        data.cracks.filter { it.buildingId == site.id },
                                        data.crackUpdates,
                                        data.pours.filter { it.buildingId == site.id },
                                        data.samples, data.specimens,
                                        data.progressNotes.filter { it.buildingId == site.id },
                                        preparedBy, quality
                                    )
                                    file?.also {
                                        vm.addReport(ReportRecord(
                                            buildingId = site.id, siteName = site.name,
                                            fileName = it.name, filePath = it.absolutePath))
                                    }?.let { OutputFile(it, "application/pdf", strings.sitePdfReport) }
                                }
                            },
                            enabled = !busy,
                            modifier = Modifier.weight(1f)
                        ) { Text(strings.openPdf) }
                        Spacer(Modifier.width(8.dp))
                        OutlinedButton(
                            onClick = {
                                if (busy) return@OutlinedButton
                                busy = true
                                scope.launch {
                                    val file = withContext(Dispatchers.IO) {
                                        generateSitePdf(
                                            context, site,
                                            data.members.filter { it.buildingId == site.id },
                                            data.photos.filter { it.buildingId == site.id },
                                            data.cracks.filter { it.buildingId == site.id },
                                            data.crackUpdates,
                                            data.pours.filter { it.buildingId == site.id },
                                            data.samples, data.specimens,
                                            data.progressNotes.filter {
                                                it.buildingId == site.id
                                            },
                                            preparedBy, quality
                                        )
                                    }
                                    busy = false
                                    if (file == null) {
                                        Toast.makeText(context, strings.failedTryAgain, Toast.LENGTH_LONG).show()
                                    } else {
                                        vm.addReport(ReportRecord(
                                            buildingId = site.id, siteName = site.name,
                                            fileName = file.name, filePath = file.absolutePath))
                                        lastOutput = OutputFile(
                                            file, "application/pdf", strings.sitePdfReport
                                        )
                                        shareFile(
                                            context, file, "application/pdf", strings.share
                                        )
                                    }
                                }
                            },
                            enabled = !busy,
                            modifier = Modifier.weight(1f)
                        ) { Text(strings.share) }
                    }
                }
            }
        }
        if (showPdfList) item {
            Spacer(Modifier.height(16.dp))
            SectionTitle(trText("PDF List", "PDF सूची"))
            Text(trText("Generated reports", "बनाई गई रिपोर्ट"),
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (shownReports.isEmpty())
                EmptyText(trText("No report PDF yet.", "अभी कोई रिपोर्ट PDF नहीं है।"))
            if (presetSiteId != null && shownReports.isNotEmpty()) {
                OutlinedButton(
                    onClick = { clearReportsSite = shownSites.firstOrNull() },
                    modifier = Modifier.fillMaxWidth()
                ) { Text(trText("Clear All", "सभी साफ़ करें")) }
            }
        }
        if (showPdfList) items(shownReports) { report ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(14.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("📄 " + report.fileName, fontWeight = FontWeight.Bold)
                    Text(report.siteName + " · " + formatDate(report.createdAt) + " " +
                        java.text.SimpleDateFormat("hh:mm a", java.util.Locale.ENGLISH)
                            .format(report.createdAt),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Button(onClick = { onOpenPdf(report.filePath, report.fileName) },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                            Text(strings.open)
                        }
                        Spacer(Modifier.width(8.dp))
                        OutlinedButton(onClick = {
                            shareFile(context, java.io.File(report.filePath),
                                "application/pdf", strings.share)
                        }, modifier = Modifier.weight(1f)) { Text(strings.share) }
                        Box {
                            IconButton(onClick = { menuReportId = report.id }) {
                                Icon(Icons.Filled.MoreVert,
                                    contentDescription = trText("PDF options", "PDF विकल्प"))
                            }
                            DropdownMenu(expanded = menuReportId == report.id,
                                onDismissRequest = { menuReportId = null },
                                modifier = Modifier.width(240.dp)) {
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Filled.FolderOpen, contentDescription = null) },
                                    text = { Text(strings.open) },
                                    onClick = { menuReportId = null
                                        onOpenPdf(report.filePath, report.fileName) })
                                DropdownMenuItem(
                                    text = { Text(trText("Edit", "बदलें")) },
                                    leadingIcon = { Icon(Icons.Filled.Edit, contentDescription = null) },
                                    onClick = { menuReportId = null; editReport = report
                                        editName = report.fileName.removeSuffix(".pdf") })
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Filled.Share, contentDescription = null) },
                                    text = { Text(strings.share) },
                                    onClick = { menuReportId = null
                                        shareFile(context, java.io.File(report.filePath),
                                            "application/pdf", strings.share) })
                                DropdownMenuItem(
                                    text = { Text(strings.delete) },
                                    leadingIcon = { Icon(Icons.Filled.Delete, contentDescription = null) },
                                    onClick = { menuReportId = null; deleteReport = report })
                            }
                        }
                    }
                }
            }
        }
        if (!scannerMode) item {
            Spacer(Modifier.height(16.dp))
            SectionTitle(strings.pdfTools)
            Text(
                strings.pdfToolsNote,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = {
                    imagesToPdfPicker.launch(
                        PickVisualMediaRequest(
                            ActivityResultContracts.PickVisualMedia.ImageOnly
                        )
                    )
                },
                enabled = !busy, modifier = Modifier.fillMaxWidth()
            ) { Text(strings.imagesToPdf) }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = {
                    compressImagesPicker.launch(
                        PickVisualMediaRequest(
                            ActivityResultContracts.PickVisualMedia.ImageOnly
                        )
                    )
                },
                enabled = !busy, modifier = Modifier.fillMaxWidth()
            ) { Text(strings.compressImages) }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = { compressPdfPicker.launch(arrayOf("application/pdf")) },
                enabled = !busy, modifier = Modifier.fillMaxWidth()
            ) { Text(strings.compressPdf) }

            lastOutput?.let { output ->
                Spacer(Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(output.label, fontWeight = FontWeight.Bold)
                        Text(
                            "${output.file.name} | ${formatFileSize(output.file.length())}",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(Modifier.height(8.dp))
                        Row {
                            Button(
                                onClick = {
                                    val opened = if (output.mimeType == "application/pdf") {
                                        openPdf(context, output.file)
                                    } else {
                                        openFile(context, output.file, output.mimeType)
                                    }
                                    if (!opened) {
                                        Toast.makeText(
                                            context, strings.noViewer, Toast.LENGTH_LONG
                                        ).show()
                                    }
                                },
                                modifier = Modifier.weight(1f)
                            ) { Text(strings.open) }
                            Spacer(Modifier.width(8.dp))
                            OutlinedButton(
                                onClick = {
                                    shareFile(
                                        context, output.file, output.mimeType, strings.share
                                    )
                                },
                                modifier = Modifier.weight(1f)
                            ) { Text(strings.share) }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            Text(
                DISCLAIMER, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    deleteReport?.let { report ->
        ConfirmDeleteDialog(report.fileName,
            onDismiss = { deleteReport = null },
            onConfirm = { vm.deleteReport(report); deleteReport = null })
    }
    editReport?.let { report ->
        val savedLabel = trText("Saved", "सेव हो गया")
        AlertDialog(
            onDismissRequest = { editReport = null },
            title = { Text(trText("Edit PDF name", "PDF नाम बदलें")) },
            text = { FormField(trText("PDF name", "PDF का नाम"), editName) { editName = it } },
            confirmButton = {
                TextButton(onClick = {
                    vm.renameReport(report, editName); editReport = null
                    showToast(context, savedLabel)
                }, enabled = editName.isNotBlank()) { Text(strings.save) }
            },
            dismissButton = {
                TextButton(onClick = { editReport = null }) { Text(strings.cancel) }
            }
        )
    }
    clearReportsSite?.let { site ->
        ConfirmDeleteDialog(site.name + " · " + shownReports.size + " PDF",
            onDismiss = { clearReportsSite = null },
            onConfirm = { vm.clearReportsForSite(site.id); clearReportsSite = null })
    }
}

// ---------------- Settings ----------------

@Composable
fun SettingsScreen(vm: AppViewModel, onOpenLearn: () -> Unit,
    onSubNav: ((() -> Unit)?, String?) -> Unit = { _, _ -> }) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val language by vm.language.collectAsState()
    val themeMode by vm.themeMode.collectAsState()
    var confirmDemo by remember { mutableStateOf(false) }
    var confirmImport by remember { mutableStateOf<android.net.Uri?>(null) }
    var legalPage by remember { mutableStateOf<String?>(null) }
    var showAbout by remember { mutableStateOf(false) }
    var showBin by remember { mutableStateOf(false) }
    var legalFromAbout by remember { mutableStateOf(false) }
    var dataSize by remember { mutableStateOf<Long?>(null) }

    LaunchedEffect(Unit) {
        dataSize = withContext(Dispatchers.IO) { appDataSizeBytes(context) }
    }

    val importPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri -> if (uri != null) confirmImport = uri }

    val versionName = remember {
        try {
            @Suppress("DEPRECATION")
            context.packageManager.getPackageInfo(context.packageName, 0).versionName
                ?: "1.0"
        } catch (e: Exception) {
            "1.0"
        }
    }

    val subBack: (() -> Unit)? = when {
        legalPage != null -> ({ legalPage = null
            if (legalFromAbout) { showAbout = true; legalFromAbout = false } })
        showBin -> ({ showBin = false })
        showAbout -> ({ showAbout = false })
        else -> null
    }
    val subTitle = when {
        legalPage == "privacy" -> strings.privacyPolicy
        legalPage != null -> strings.terms
        showBin -> trText("Recycle Bin", "रीसायकल बिन")
        showAbout -> trText("About App", "ऐप के बारे में")
        else -> null
    }
    LaunchedEffect(legalPage, showBin, showAbout, legalFromAbout, subTitle) {
        onSubNav(subBack, subTitle)
    }
    androidx.compose.runtime.DisposableEffect(Unit) {
        onDispose { onSubNav(null, null) }
    }
    BackHandler(enabled = showAbout || showBin || legalPage != null) {
        when {
            legalPage != null -> { legalPage = null; if (legalFromAbout) { showAbout = true; legalFromAbout = false } }
            showBin -> showBin = false
            showAbout -> showAbout = false
        }
    }
    if (showBin) {
        RecycleBinScreen(vm) { showBin = false }
        return
    }
    if (showAbout) {
        AboutAppScreen(
            versionName = versionName,
            onBack = { showAbout = false },
            onOpenTerms = { showAbout = false; legalFromAbout = true; legalPage = "terms" }
        )
        return
    }

    if (legalPage != null) {
        val isPrivacy = legalPage == "privacy"
        LegalScreen(
            title = if (isPrivacy) strings.privacyPolicy else strings.terms,
            body = when (language) {
                AppLanguage.HINDI -> if (isPrivacy) PRIVACY_TEXT_HI else TERMS_TEXT_HI
                AppLanguage.HINGLISH -> hinglishText(if (isPrivacy) PRIVACY_TEXT_HI else TERMS_TEXT_HI)
                AppLanguage.ENGLISH -> if (isPrivacy) PRIVACY_TEXT else TERMS_TEXT
            },
            blogUrl = if (isPrivacy) PRIVACY_URL else TERMS_URL,
            onBack = { legalPage = null; if (legalFromAbout) { showAbout = true; legalFromAbout = false } }
        )
        return
    }

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState()).padding(16.dp)
    ) {
        SectionTitle(strings.language)
        OptionField(
            strings.language,
            when (language) {
                AppLanguage.HINDI -> strings.hindi
                AppLanguage.HINGLISH -> strings.hinglish
                AppLanguage.ENGLISH -> strings.english
            },
            listOf(strings.english, strings.hinglish, strings.hindi)
        ) { label ->
            vm.setLanguage(
                when (label) {
                    strings.hindi -> AppLanguage.HINDI
                    strings.hinglish -> AppLanguage.HINGLISH
                    else -> AppLanguage.ENGLISH
                }
            )
        }

        Spacer(Modifier.height(8.dp))
        SectionTitle(strings.theme)
        OptionField(
            strings.theme,
            when (themeMode) {
                AppThemeMode.SYSTEM -> strings.system
                AppThemeMode.LIGHT -> strings.light
                AppThemeMode.DARK -> strings.dark
            },
            listOf(strings.system, strings.light, strings.dark)
        ) { label ->
            vm.setThemeMode(
                when (label) {
                    strings.light -> AppThemeMode.LIGHT
                    strings.dark -> AppThemeMode.DARK
                    else -> AppThemeMode.SYSTEM
                }
            )
        }

        Spacer(Modifier.height(16.dp))
        SectionTitle(trText("🗑️ Recycle Bin", "🗑️ रीसायकल बिन"))
        val binCount = vm.binBuildings.collectAsState().value.size +
            vm.binMembers.collectAsState().value.size +
            vm.binPhotos.collectAsState().value.size +
            vm.binCracks.collectAsState().value.size +
            vm.binPours.collectAsState().value.size +
            vm.binNotes.collectAsState().value.size +
            vm.binReminders.collectAsState().value.size +
            vm.binReports.collectAsState().value.size
        Text(
            trText("Deleted items stay here for 30 days. Restore them or delete them permanently.",
                "हटाई गई चीजें यहाँ 30 दिन रहती हैं। उन्हें वापस लाएँ या हमेशा के लिए हटाएँ।"),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { showBin = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
        ) { Text(trText("🗑️ Recycle Bin", "🗑️ रीसायकल बिन") + "  ($binCount)") }

        Spacer(Modifier.height(16.dp))
        SectionTitle(strings.backup)
        Text(
            strings.backupNote,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = {
                scope.launch {
                    val file = withContext(Dispatchers.IO) { exportBackup(context, vm.dao) }
                    shareFile(context, file, "application/zip", strings.share)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(strings.exportBackup) }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(
            onClick = { importPicker.launch(arrayOf("application/zip", "*/*")) },
            modifier = Modifier.fillMaxWidth()
        ) { Text(strings.importBackup) }

        Spacer(Modifier.height(16.dp))
        SectionTitle(strings.storage)
        Text(
            strings.storageNote,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        dataSize?.let { size ->
            Spacer(Modifier.height(4.dp))
            Text(
                "${strings.storage}: ${formatFileSize(size)}",
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.height(16.dp))
        SectionTitle(strings.learnAndLegal)
        OutlinedButton(
            onClick = onOpenLearn, modifier = Modifier.fillMaxWidth()
        ) { Text(strings.learn) }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(
            onClick = { openUrl(context, BLOG_URL) }, modifier = Modifier.fillMaxWidth()
        ) { Text(strings.learnBlog) }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(
            onClick = { legalPage = "privacy" }, modifier = Modifier.fillMaxWidth()
        ) { Text(strings.privacyPolicy) }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(
            onClick = { legalPage = "terms" }, modifier = Modifier.fillMaxWidth()
        ) { Text(strings.terms) }

        Spacer(Modifier.height(16.dp))
        SectionTitle(strings.demo)
        OutlinedButton(
            onClick = { confirmDemo = true }, modifier = Modifier.fillMaxWidth()
        ) { Text(strings.loadDemoData) }

        Spacer(Modifier.height(16.dp))
        SectionTitle(strings.about)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.insiter_logo),
                contentDescription = "InSitEr logo",
                modifier = Modifier.size(44.dp).clip(RoundedCornerShape(10.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text("InSitEr", fontWeight = FontWeight.Bold)
                Text(
                    "${strings.version}: $versionName",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            strings.aboutText,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { showAbout = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
        ) { Text(trText("About App","ऐप के बारे में")) }
        Spacer(Modifier.height(8.dp))
        Text(
            DISCLAIMER, style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    if (confirmDemo) {
        AlertDialog(
            onDismissRequest = { confirmDemo = false },
            title = { Text(strings.loadDemoData) },
            text = {
                Text(strings.demoNote)
            },
            confirmButton = {
                TextButton(onClick = { vm.loadDemoData(); confirmDemo = false }) {
                    Text(strings.loadDemoData)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmDemo = false }) { Text(strings.cancel) }
            }
        )
    }
    confirmImport?.let { uri ->
        AlertDialog(
            onDismissRequest = { confirmImport = null },
            title = { Text(strings.importBackup) },
            text = { Text(strings.importReplaceNote) },
            confirmButton = {
                TextButton(onClick = {
                    confirmImport = null
                    scope.launch {
                        val ok = withContext(Dispatchers.IO) {
                            importBackup(context, vm.dao, uri)
                        }
                        Toast.makeText(
                            context,
                            if (ok) "Backup imported" else "Import failed",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }) { Text(strings.importBackup) }
            },
            dismissButton = {
                TextButton(onClick = { confirmImport = null }) { Text(strings.cancel) }
            }
        )
    }
}


@Composable
fun RecycleBinScreen(vm: AppViewModel, onBack: () -> Unit) {
    val buildings = vm.binBuildings.collectAsState().value
    val members = vm.binMembers.collectAsState().value
    val photos = vm.binPhotos.collectAsState().value
    val cracks = vm.binCracks.collectAsState().value
    val pours = vm.binPours.collectAsState().value
    val notes = vm.binNotes.collectAsState().value
    val reminders = vm.binReminders.collectAsState().value
    val reports = vm.binReports.collectAsState().value
    var confirmClear by remember { mutableStateOf(false) }
    var confirmPerm by remember { mutableStateOf<Pair<String, () -> Unit>?>(null) }
    val total = buildings.size + members.size + photos.size + cracks.size +
        pours.size + notes.size + reminders.size + reports.size

    @Composable
    fun BinRow(icon: String, name: String, type: String, deletedAt: Long?,
               onRestore: () -> Unit, onPerm: () -> Unit) {
        val daysLeft = deletedAt?.let {
            maxOf(0L, 30L - (System.currentTimeMillis() - it) / 86400000L)
        } ?: 30L
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            shape = RoundedCornerShape(14.dp)) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("$icon $name", fontWeight = FontWeight.Bold)
                Text(
                    type + " · " + trText("Deleted on", "हटाया गया") + " " +
                        formatDate(deletedAt) + " · " + daysLeft + " " +
                        trText("days left", "दिन बाकी"),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(Modifier.height(8.dp))
                Row {
                    Button(onClick = onRestore, modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                        Text(trText("Restore", "वापस लाएँ"))
                    }
                    Spacer(Modifier.width(8.dp))
                    OutlinedButton(onClick = onPerm, modifier = Modifier.weight(1f)) {
                        Text("🗑 " + trText("Delete permanently", "हमेशा के लिए हटाएँ"))
                    }
                }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        SectionTitle(trText("🗑️ Recycle Bin", "🗑️ रीसायकल बिन"))
        if (total == 0) {
            EmptyText(trText("Recycle Bin is empty.", "रीसायकल बिन खाली है।"))
        } else {
            Button(
                onClick = { confirmClear = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) { Text("🗑 " + trText("Clear / Delete All", "सभी साफ़ करें / हटाएँ")) }
            Spacer(Modifier.height(10.dp))
            buildings.forEach { b -> BinRow("🏢", b.name,
                trText("Site", "साइट"), b.deletedAt,
                { vm.restoreBuilding(b) }, { confirmPerm = b.name to { vm.permDeleteBuilding(b) } }) }
            cracks.forEach { c -> BinRow("📷", c.title,
                trText("Crack photo", "क्रैक फ़ोटो"), c.deletedAt,
                { vm.restoreCrack(c) }, { confirmPerm = c.title to { vm.permDeleteCrack(c) } }) }
            notes.forEach { n -> BinRow("📝", n.note.take(60),
                trText("Note / Task", "नोट / कार्य"), n.deletedAt,
                { vm.restoreNote(n) }, { confirmPerm = n.note.take(60) to { vm.permDeleteNote(n) } }) }
            photos.forEach { ph -> BinRow("🖼️",
                trText("Site image", "साइट छवि") + " · " + formatDate(ph.date),
                trText("Site image", "साइट छवि"), ph.deletedAt,
                { vm.restorePhoto(ph) }, { confirmPerm = ph.photoPath to { vm.permDeletePhoto(ph) } }) }
            members.forEach { m -> BinRow("🧱", m.name,
                trText("Element / Member", "एलिमेंट / मेंबर"), m.deletedAt,
                { vm.restoreMember(m) }, { confirmPerm = m.name to { vm.permDeleteMember(m) } }) }
            pours.forEach { pu -> BinRow("🧪", pu.title,
                trText("Concrete pour", "कंक्रीट डालना"), pu.deletedAt,
                { vm.restorePour(pu) }, { confirmPerm = pu.title to { vm.permDeletePour(pu) } }) }
            reports.forEach { r -> BinRow("📄", r.fileName,
                trText("Report PDF", "रिपोर्ट PDF"), r.deletedAt,
                { vm.restoreReport(r) }, { confirmPerm = r.fileName to { vm.permDeleteReport(r) } }) }
            reminders.forEach { r -> BinRow("⏰", r.title,
                trText("Reminder", "रिमाइंडर"), r.deletedAt,
                { vm.restoreReminder(r) }, { confirmPerm = r.title to { vm.permDeleteReminder(r) } }) }
        }
        Spacer(Modifier.height(16.dp))
        Text(
            trText("Note: Recycle Bin will be automatically cleared every 30 days.",
                "नोट: रीसायकल बिन हर 30 दिन में अपने-आप साफ़ हो जाएगा।"),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall
        )
    }
    if (confirmClear) {
        ConfirmDeleteDialog(
            trText("All items in the Recycle Bin will be deleted permanently and cannot be restored.",
                "रीसायकल बिन की सभी चीजें हमेशा के लिए हट जाएँगी और वापस नहीं आएँगी।"),
            onDismiss = { confirmClear = false },
            onConfirm = { vm.clearBin(); confirmClear = false },
            permanent = true
        )
    }
    confirmPerm?.let { (name, action) ->
        ConfirmDeleteDialog(
            name,
            onDismiss = { confirmPerm = null },
            onConfirm = { action(); confirmPerm = null },
            permanent = true
        )
    }
}

@Composable
fun AboutAppScreen(versionName: String, onBack: () -> Unit, onOpenTerms: () -> Unit) {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.insiter_logo),
            contentDescription = "InSitEr logo",
            modifier = Modifier.size(84.dp).clip(RoundedCornerShape(18.dp))
        )
        Spacer(Modifier.height(12.dp))
        Text("InSitEr", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            trText("Site records, made simple","साइट रिकॉर्ड, आसान तरीके से"),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        Text(
            trText("Version $versionName","संस्करण $versionName"),
            color = BrandOrange,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(20.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            SectionTitle(trText("What is InSitEr?","InSitEr क्या है?"))
            Text(
                trText("InSitEr helps building owners, schools, contractors and engineers keep site records in one place. Add a site, save crack photos date-wise, and generate a clean PDF report.",
                    "InSitEr भवन मालिकों, विद्यालयों, ठेकेदारों और इंजीनियरों को साइट रिकॉर्ड एक ही जगह रखने में मदद करता है। साइट जोड़ें, तारीख़ के हिसाब से क्रैक फ़ोटो सेव करें और साफ़ PDF रिपोर्ट बनाएँ।"),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(16.dp))
            SectionTitle(trText("Features","विशेषताएँ"))
            if (LocalLanguage.current != AppLanguage.ENGLISH) listOf(
                "क्रैक फ़ोटो, अपने-आप तारीख़ और टिप्पणी के साथ साइट रिकॉर्ड",
                "फ़ोटो, तारीख़ और टिप्पणी के साथ PDF रिपोर्ट",
                "आपके क्षेत्र के लिए ट्रेंडिंग शैक्षणिक लेखों के साथ फ़ीड",
                "महत्वपूर्ण बिंदु, फ़ॉर्मूले और PDF के साथ महत्वपूर्ण IS कोड",
                "हिस्ट्री के साथ सरल कैलकुलेटर",
                "सेव दस्तावेज़ हिस्ट्री के साथ स्कैनर PDF"
            ) else listOf(
                "Site records with crack photos, automatic date and remark",
                "PDF report with photo, date and remark",
                "Feed with trending learning articles for your field",
                "Important IS Codes with key points, formulas and PDF",
                "Simple calculator with history",
                "Scanner PDF with saved document history"
            ).map { if (LocalLanguage.current == AppLanguage.HINGLISH) hinglishText(it) else it }
            .forEach { feature ->
                Text("•  $feature", modifier = Modifier.padding(vertical = 3.dp))
            }
            Spacer(Modifier.height(16.dp))
            SectionTitle(trText("Your data","आपका डेटा"))
            Text(
                trText("No login is needed. Your sites and photos are saved only on this phone.","लॉगिन की ज़रूरत नहीं है। आपकी साइटें और फ़ोटो केवल इसी फ़ोन पर सेव होती हैं।"),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(16.dp))
            SectionTitle(trText("Important note","महत्वपूर्ण सूचना"))
            Text(
                trText("InSitEr is for records and learning only. Whether a building is safe or not, the final decision must be taken by a qualified engineer.",
                    "InSitEr केवल रिकॉर्ड और सीखने के लिए है। भवन सुरक्षित है या नहीं, अंतिम निर्णय योग्य इंजीनियर द्वारा ही लिया जाना चाहिए।"),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(16.dp))
            SectionTitle(trText("Contact","संपर्क"))
            Text(
                trText("Questions or feedback? Write to us.","प्रश्न या सुझाव? हमें लिखें।"),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    val intent = android.content.Intent(
                        android.content.Intent.ACTION_SENDTO,
                        android.net.Uri.parse("mailto:info.insiter@gmail.com")
                    )
                    try {
                        context.startActivity(
                            android.content.Intent.createChooser(intent, "Contact InSitEr")
                        )
                    } catch (_: Exception) {
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) { Text("info.insiter@gmail.com") }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = { openUrl(context, BLOG_URL) },
                modifier = Modifier.fillMaxWidth()
            ) { Text(trText("Blog","ब्लॉग")) }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = onOpenTerms,
                modifier = Modifier.fillMaxWidth()
            ) { Text(trText("Terms and Sources","नियम और स्रोत")) }
        }
    }
}

@Composable
fun LegalScreen(title: String, body: String, blogUrl: String, onBack: () -> Unit) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState()).padding(16.dp)
    ) {
        Text(
            title, style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))
        Text(body)
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { openUrl(context, blogUrl) },
            modifier = Modifier.fillMaxWidth()
        ) { Text(strings.openFullPageOnline) }
    }
}

private const val PRIVACY_TEXT =
    "Your site records stay on your phone.\n\n" +
        "InSitEr stores the sites, elements/members, testing records, progress notes, " +
        "photos, crack records, reminders and reports you create in the app's local " +
        "storage on your device. There is no login, no account and no cloud upload " +
        "in this version, so your records are not sent to us.\n\n" +
        "Camera and photos are used only when you take or select a photo for a record. " +
        "Photos are saved compressed inside the app. Sharing a report or backup " +
        "happens only when you tap Share and choose where to send it.\n\n" +
        "Internet is used only for Learn articles and legal pages, which open in your " +
        "browser on the InSitEr blog. Those websites work under their own policies.\n\n" +
        "You can delete your data anytime by deleting sites/records in the app, " +
        "clearing app storage in phone settings, or uninstalling the app. Keep your " +
        "own backup of important reports, because data stored only on the phone " +
        "cannot be recovered by us.\n\n" +
        "Contact: info.insiter@gmail.com"

private const val TERMS_TEXT =
    "Age: InSitEr is for users aged 13 years and above (13+). If you are " +
        "under 13, please do not use this app.\n\n" +
        "InSitEr is a record-keeping and learning tool.\n\n" +
        "It helps you record site details, elements/members, concrete testing, " +
        "progress notes, crack photographs, due dates and reports from your own " +
        "records. It does not certify that any site, structure, element or concrete " +
        "is safe or unsafe. Any health summary is only an indicator based on the " +
        "records you entered, not a safety certificate.\n\n" +
        "The final decision on safety, repair or continued use must always be taken " +
        "by a qualified engineer after proper inspection and testing. Do not rely " +
        "on the app, calculator estimates or blog articles as a substitute for " +
        "professional engineering judgement.\n\n" +
        "You are responsible for the accuracy of entries and for keeping backups of " +
        "important reports. Do not present app-generated reports as certificates " +
        "issued by any authority.\n\n" +
        "References to IS codes are for learning and identification only. IS codes " +
        "are published by the Bureau of Indian Standards (BIS); always check the " +
        "current edition before use.\n\n" +
        "Copyright: The InSitEr name, logo, app design and original content in " +
        "the app, on the website and on the blog are the property of InSitEr. " +
        "Please do not copy them for commercial use without written permission. " +
        "Sharing links is welcome.\n\n" +
        "Blog articles are original learning content written for InSitEr. Where " +
        "an image from another source is used, the source, author and licence " +
        "credit are given in that article, and that image remains the property " +
        "of its owner under its licence.\n\n" +
        "Indian Standards are published by BIS and their copyright belongs to " +
        "BIS. InSitEr does not own, host or sell IS code PDFs. Key points and " +
        "formulas shown in the app are short learning summaries in our own " +
        "words, not a copy of the standard.\n\n" +
        "Photos and records you add are yours. They are saved only on your " +
        "phone and are not sent to us. Reports you generate are your own " +
        "records, not certificates issued by any authority.\n\n" +
        "If you believe any content here affects your copyright, write to us " +
        "and we will review it promptly.\n\n" +
        "The app is provided as it is. Features and these Terms may change in future " +
        "versions; the updated version will be posted on the blog.\n\n" +
        "Contact: info.insiter@gmail.com"


private const val PRIVACY_TEXT_HI =
    "आपके साइट रिकॉर्ड आपके फ़ोन पर रहते हैं।\n\n" +
        "InSitEr आपकी बनाई साइटें, एलिमेंट/मेंबर, परीक्षण रिकॉर्ड, प्रगति नोट, फ़ोटो, क्रैक रिकॉर्ड, रिमाइंडर और रिपोर्ट आपके डिवाइस के लोकल स्टोरेज में सेव करता है। इस संस्करण में कोई लॉगिन, खाता या क्लाउड अपलोड नहीं है, इसलिए आपके रिकॉर्ड हमें नहीं भेजे जाते।\n\n" +
        "कैमरा और फ़ोटो केवल तब उपयोग होते हैं जब आप रिकॉर्ड के लिए फ़ोटो लेते या चुनते हैं। फ़ोटो ऐप के अंदर कंप्रेस करके सेव होती हैं। रिपोर्ट या बैकअप साझा करना केवल तब होता है जब आप Share दबाकर जगह चुनते हैं।\n\n" +
        "इंटरनेट केवल Learn लेखों और कानूनी पेजों के लिए उपयोग होता है, जो InSitEr ब्लॉग पर आपके ब्राउज़र में खुलते हैं। वे वेबसाइटें अपनी नीतियों के अंतर्गत काम करती हैं।\n\n" +
        "आप ऐप में साइट/रिकॉर्ड हटाकर, फ़ोन सेटिंग्स में ऐप स्टोरेज साफ़ करके या ऐप अनइंस्टॉल करके कभी भी अपना डेटा हटा सकते हैं। महत्वपूर्ण रिपोर्टों का अपना बैकअप रखें, क्योंकि केवल फ़ोन पर सेव डेटा हम वापस नहीं ला सकते।\n\n" +
        "संपर्क: info.insiter@gmail.com"

private const val TERMS_TEXT_HI =
    "उम्र: InSitEr 13 साल और उससे अधिक उम्र (13+) के उपयोगकर्ताओं के लिए है। " +
        "यदि आपकी उम्र 13 से कम है, तो कृपया इस ऐप का उपयोग न करें।\n\n" +
        "InSitEr रिकॉर्ड रखने और सीखने का साधन है।\n\n" +
        "यह आपके अपने रिकॉर्ड से साइट विवरण, एलिमेंट/मेंबर, कंक्रीट परीक्षण, प्रगति नोट, क्रैक फ़ोटो, देय तारीख़ें और रिपोर्ट रिकॉर्ड करने में मदद करता है। यह प्रमाणित नहीं करता कि कोई साइट, संरचना, एलिमेंट या कंक्रीट सुरक्षित है या असुरक्षित। कोई भी स्वास्थ्य सारांश केवल आपके दर्ज रिकॉर्ड पर आधारित संकेत है, सुरक्षा प्रमाणपत्र नहीं।\n\n" +
        "सुरक्षा, मरम्मत या निरंतर उपयोग का अंतिम निर्णय हमेशा उचित निरीक्षण और परीक्षण के बाद योग्य इंजीनियर द्वारा लिया जाना चाहिए। ऐप, कैलकुलेटर अनुमान या ब्लॉग लेखों को पेशेवर इंजीनियरिंग निर्णय का विकल्प न मानें।\n\n" +
        "प्रविष्टियों की शुद्धता और महत्वपूर्ण रिपोर्टों का बैकअप रखना आपकी ज़िम्मेदारी है। ऐप द्वारा बनाई रिपोर्टों को किसी प्राधिकरण द्वारा जारी प्रमाणपत्र के रूप में प्रस्तुत न करें।\n\n" +
        "IS कोडों के संदर्भ केवल सीखने और पहचान के लिए हैं। IS कोड भारतीय मानक ब्यूरो (BIS) द्वारा प्रकाशित होते हैं; उपयोग से पहले हमेशा वर्तमान संस्करण जाँचें।\n\n" +
        "कॉपीराइट: InSitEr नाम, लोगो, ऐप डिज़ाइन और ऐप, वेबसाइट तथा ब्लॉग की मूल सामग्री InSitEr की संपत्ति है। कृपया लिखित अनुमति के बिना व्यावसायिक उपयोग के लिए इनकी नकल न करें। लिंक साझा करना स्वागत योग्य है।\n\n" +
        "ब्लॉग लेख InSitEr के लिए लिखी गई मूल शैक्षणिक सामग्री हैं। जहाँ किसी अन्य स्रोत की छवि उपयोग हुई है, वहाँ उस लेख में स्रोत, लेखक और लाइसेंस क्रेडिट दिया गया है, और वह छवि अपने लाइसेंस के अंतर्गत अपने मालिक की संपत्ति रहती है।\n\n" +
        "भारतीय मानक BIS द्वारा प्रकाशित होते हैं और उनका कॉपीराइट BIS का है। InSitEr IS कोड PDF का मालिक नहीं है, न होस्ट करता है, न बेचता है। ऐप में दिखाए गए महत्वपूर्ण बिंदु और फ़ॉर्मूले हमारे अपने शब्दों में छोटे शैक्षणिक सारांश हैं, मानक की नकल नहीं।\n\n" +
        "आपके द्वारा जोड़ी गई फ़ोटो और रिकॉर्ड आपके हैं। वे केवल आपके फ़ोन पर सेव होते हैं और हमें नहीं भेजे जाते। आपके द्वारा बनाई गई रिपोर्ट आपके अपने रिकॉर्ड हैं, किसी प्राधिकरण द्वारा जारी प्रमाणपत्र नहीं।\n\n" +
        "यदि आपको लगता है कि यहाँ की कोई सामग्री आपके कॉपीराइट को प्रभावित करती है, तो हमें लिखें और हम शीघ्र इसकी समीक्षा करेंगे।\n\n" +
        "ऐप जैसा है वैसा दिया गया है। सुविधाएँ और ये नियम भविष्य के संस्करणों में बदल सकते हैं; अद्यतन संस्करण ब्लॉग पर पोस्ट किया जाएगा।\n\n" +
        "संपर्क: info.insiter@gmail.com"

// ---------------- Site detail ----------------
// Hierarchy: Site > Building / Floor > Element / Member.
// Sections: Elements/Members, Testing, Progress Notes, Site Photos, Cracks.

@Composable
fun SiteDetailScreen(
    vm: AppViewModel, data: AppData, building: Building,
    onRenameSite: () -> Unit,
    onAddPhoto: () -> Unit,
    onUpdateSitePhoto: () -> Unit = {},
    onAddCrack: () -> Unit,
    onAddPour: () -> Unit,
    onOpenCrack: (Long) -> Unit,
    onOpenPour: (Long) -> Unit,
    onOpenReports: () -> Unit,
    dashSection: String = "home",
    onDashSection: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    val strings = LocalStrings.current
    val toastContext = LocalContext.current
    val noteSavedMsg = trText("Note saved", "नोट सेव हो गया")
    var memberFormTarget by remember { mutableStateOf<Member?>(null) }
    var memberFormOpen by remember { mutableStateOf(false) }
    var deleteSite by remember { mutableStateOf(false) }
    var deleteMember by remember { mutableStateOf<Member?>(null) }
    var deletePhoto by remember { mutableStateOf<PhotoRecord?>(null) }
    var deleteProgress by remember { mutableStateOf<ProgressNote?>(null) }
    var progressText by remember(building.id) { mutableStateOf("") }
    var editingNote by remember { mutableStateOf<ProgressNote?>(null) }
    var menuNoteId by remember { mutableStateOf<Long?>(null) }
    var previewPhoto by remember { mutableStateOf<PhotoRecord?>(null) }
    var deleteCrack by remember { mutableStateOf<CrackRecord?>(null) }

    val members = data.members.filter { it.buildingId == building.id }
    val photos = data.photos.filter { it.buildingId == building.id }
    val cracks = data.cracks.filter { it.buildingId == building.id }
    val pours = data.pours.filter { it.buildingId == building.id }
    val progressNotes = data.progressNotes
        .filter { it.buildingId == building.id }
        .sortedByDescending { it.date }
    // Group elements under their Building / Floor inside this site.
    val memberGroups = members.groupBy { member ->
        listOf(member.block, member.floor)
            .filter { it.isNotBlank() }.joinToString(" | ")
            .ifBlank { strings.buildingFloorNotSet }
    }.toSortedMap()

    if (dashSection == "cracks") {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item {
                val ctx = LocalContext.current
                val scope = rememberCoroutineScope()
                var generating by remember { mutableStateOf(false) }
                Button(
                    onClick = {
                        if (!generating) {
                            generating = true
                            scope.launch {
                                val file = withContext(Dispatchers.IO) {
                                    generateSitePdf(
                                        ctx, building, members, photos, cracks,
                                        data.crackUpdates, pours, data.samples,
                                        data.specimens, progressNotes, "",
                                        PdfQuality.BALANCED
                                    )
                                }
                                generating = false
                                if (file == null) {
                                    Toast.makeText(ctx, strings.failedTryAgain, Toast.LENGTH_LONG).show()
                                } else {
                                    vm.addReport(ReportRecord(
                                        buildingId = building.id, siteName = building.name,
                                        fileName = file.name, filePath = file.absolutePath))
                                    openPdf(ctx, file)
                                }
                            }
                        }
                    },
                    enabled = !generating, modifier = Modifier.fillMaxWidth()
                ) { Text(trText("Generate Report PDF", "रिपोर्ट PDF बनाएँ")) }
                val siteReports = data.reports.filter { it.buildingId == building.id }
                    .sortedByDescending { it.createdAt }
                if (siteReports.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    Text(trText("Generated reports", "बनाई गई रिपोर्ट"),
                        fontWeight = FontWeight.SemiBold)
                    siteReports.forEach { report ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(report.fileName, modifier = Modifier.weight(1f),
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                            TextButton(onClick = { openPdf(ctx, java.io.File(report.filePath)) }) {
                                Text(trText("Download", "डाउनलोड"))
                            }
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
            if (cracks.isEmpty()) item {
                EmptyText(trText("No crack photo yet", "अभी कोई क्रैक फ़ोटो नहीं"))
            }
            items(cracks.sortedByDescending { it.date }) { crack ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onOpenCrack(crack.id) },
                    shape = RoundedCornerShape(14.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        if (crack.closePhotoPath.isNotBlank())
                            PhotoThumb(crack.closePhotoPath,
                                Modifier.fillMaxWidth().height(180.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(formatDate(crack.date), fontWeight = FontWeight.SemiBold)
                                Text(listOf(crack.title, crack.location, crack.note)
                                    .filter { it.isNotBlank() }.joinToString(" | "),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodySmall)
                            }
                            IconButton(onClick = { deleteCrack = crack }) {
                                Icon(Icons.Filled.Delete, contentDescription = strings.delete)
                            }
                        }
                    }
                }
            }
        }
        deleteCrack?.let { crack ->
            ConfirmDeleteDialog(crack.title,
                onDismiss = { deleteCrack = null },
                onConfirm = { vm.deleteCrack(crack); deleteCrack = null })
        }
        return
    }
    if (dashSection == "plans") {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item {
                Button(onClick = onAddPhoto, modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                    Text(trText("+ Add Plan", "+ योजना जोड़ें"))
                }
                if (photos.isEmpty())
                    EmptyText(trText("No plan / photo yet.", "अभी कोई योजना / फ़ोटो नहीं है।"))
            }
            items(photos.sortedByDescending { it.date }) { photo ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    shape = RoundedCornerShape(14.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        if (photo.photoPath.endsWith(".pdf", true)) {
                            val ctx = LocalContext.current
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("📄 PDF", modifier = Modifier.weight(1f),
                                    fontWeight = FontWeight.SemiBold)
                                Button(onClick = { openPdf(ctx, java.io.File(photo.photoPath)) }) {
                                    Text("Open PDF")
                                }
                            }
                        } else Box(Modifier.clickable { previewPhoto = photo }) {
                            PhotoThumb(photo.photoPath, Modifier.fillMaxWidth().height(200.dp))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(formatDate(photo.date), fontWeight = FontWeight.SemiBold)
                                if (photo.note.isNotBlank()) Text(photo.note,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            if (!photo.photoPath.endsWith(".pdf", true))
                                TextButton(onClick = { cropPhotoCenter43(photo.photoPath) }) {
                                    Text("Crop 4:3")
                                }
                            IconButton(onClick = { deletePhoto = photo }) {
                                Icon(Icons.Filled.Delete, contentDescription = strings.delete)
                            }
                        }
                    }
                }
            }
        }
        previewPhoto?.let { photo ->
            AlertDialog(onDismissRequest = { previewPhoto = null },
                title = { Text(trText("Plan / Photo", "योजना / फ़ोटो")) },
                text = { PhotoThumb(photo.photoPath, Modifier.fillMaxWidth().height(320.dp)) },
                confirmButton = {
                    TextButton(onClick = { previewPhoto = null }) { Text("Close") }
                })
        }
        deletePhoto?.let { photo ->
            ConfirmDeleteDialog(formatDate(photo.date),
                onDismiss = { deletePhoto = null },
                onConfirm = { vm.deletePhoto(photo); deletePhoto = null })
        }
        return
    }
    if (dashSection == "notes") {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item {
                FormField(strings.progressNote, progressText,
                    onValueChange = { progressText = it }, singleLine = false)
                Button(onClick = {
                    val editing = editingNote
                    if (editing != null) vm.saveProgressNote(editing.copy(note = progressText.trim()))
                    else vm.addProgressNote(ProgressNote(buildingId = building.id,
                        date = startOfToday(), note = progressText.trim()))
                    editingNote = null; progressText = ""
                    showToast(toastContext, noteSavedMsg)
                }, enabled = progressText.isNotBlank(),
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                    Text(if (editingNote != null) "Save Changes" else "Add Note")
                }
                if (progressNotes.isEmpty()) EmptyText(strings.noProgressNotes)
            }
            items(progressNotes) { note ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    shape = RoundedCornerShape(14.dp)) {
                    Row(modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = note.done,
                            onCheckedChange = { vm.saveProgressNote(note.copy(done = it)) })
                        Column(modifier = Modifier.weight(1f)) {
                            Text((if (note.pinned) "📌 " else "") + formatDate(note.date),
                                fontWeight = FontWeight.SemiBold)
                            Text(note.note,
                                textDecoration = if (note.done) TextDecoration.LineThrough else null)
                        }
                        Box {
                            IconButton(onClick = { menuNoteId = note.id }) {
                                Icon(Icons.Filled.MoreVert,
                                    contentDescription = trText("Task options", "काम के विकल्प"))
                            }
                            DropdownMenu(expanded = menuNoteId == note.id,
                                onDismissRequest = { menuNoteId = null },
                                modifier = Modifier.width(240.dp)) {
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Filled.Edit, contentDescription = null) },
                                    text = { Text(trText("Edit", "बदलें")) },
                                    onClick = { menuNoteId = null; editingNote = note; progressText = note.note })
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Filled.PushPin, contentDescription = null) },
                                    text = { Text(if (note.pinned)
                                        trText("Unpin from Dashboard", "डैशबोर्ड से पिन हटाएँ")
                                        else trText("Pin to Dashboard", "डैशबोर्ड पर पिन करें")) },
                                    onClick = { menuNoteId = null
                                        vm.saveProgressNote(note.copy(pinned = !note.pinned)) })
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Filled.Delete, contentDescription = null) },
                                    text = { Text(strings.delete) },
                                    onClick = { menuNoteId = null; deleteProgress = note })
                            }
                        }
                    }
                }
            }
        }
        deleteProgress?.let { note ->
            ConfirmDeleteDialog(note.note.take(60),
                onDismiss = { deleteProgress = null },
                onConfirm = { vm.deleteProgressNote(note); deleteProgress = null })
        }
        return
    }
    if (dashSection == "location") {
        val ctx = androidx.compose.ui.platform.LocalContext.current
        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(16.dp)) {
            Text(building.address.ifBlank {
                trText("Add Location", "स्थान जोड़ें")
            }, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(12.dp))
            if (building.mapsUrl.isNotBlank()) {
                Button(onClick = { openUrl(ctx, building.mapsUrl) },
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 14.dp, vertical = 8.dp)) {
                    Text(trText("📍 Open in Google Maps", "📍 Google Maps में खोलें"),
                        style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                Button(onClick = onRenameSite,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                    Text(trText("📍 Add Location", "📍 स्थान जोड़ें"),
                        style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        return
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            if (building.photoPath.isNotBlank()) {
                PhotoThumb(building.photoPath, Modifier.fillMaxWidth().height(240.dp).padding(bottom = 10.dp))
            }
            Text(building.name, style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold)
            Text(
                listOf(building.type, building.address, building.ownerName)
                    .filter { it.isNotBlank() }.joinToString(" | "),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (building.notes.isNotBlank()) Text(building.notes)
            Spacer(Modifier.height(8.dp))
            Text(
                trText("Crack photos", "क्रैक फ़ोटो") + " ${cracks.size} · " +
                    trText("Reports", "रिपोर्ट") + " ${data.reports.count { it.buildingId == building.id }} · " +
                    trText("Notes", "नोट्स") + " ${progressNotes.size}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                HomeTile(Icons.Filled.CameraAlt, "Add Crack Photo", Modifier.weight(1f), onAddCrack)
                Spacer(Modifier.width(10.dp))
                HomeTile(Icons.Filled.Schedule, "Crack History", Modifier.weight(1f)) {
                    onDashSection("cracks")
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.weight(1f)) {
                    HomeTile(Icons.Filled.PhotoLibrary, "Add Plan", Modifier.fillMaxWidth()) {
                        onDashSection("plans")
                    }
                    SmallFloatingActionButton(
                        onClick = onAddPhoto,
                        modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).size(38.dp),
                        containerColor = BrandOrange, contentColor = Color.White
                    ) { Icon(Icons.Filled.Add, contentDescription = "Add Plan") }
                }
                Spacer(Modifier.width(10.dp))
                HomeTile(Icons.Filled.Edit, "Notes & Tasks", Modifier.weight(1f)) {
                    onDashSection("notes")
                }
            }
            Spacer(Modifier.height(12.dp))
            val pinnedTasks = progressNotes.filter { it.pinned }
            if (pinnedTasks.isNotEmpty()) {
                Text("📌 " + trText("Pinned Tasks", "पिन किए गए काम"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                pinnedTasks.forEach { note ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        shape = RoundedCornerShape(14.dp)) {
                        Row(modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = note.done,
                                onCheckedChange = { vm.saveProgressNote(note.copy(done = it)) })
                            Column(modifier = Modifier.weight(1f)) {
                                Text(note.note,
                                    textDecoration = if (note.done) TextDecoration.LineThrough else null)
                                Text(formatDate(note.date),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            TextButton(onClick = {
                                vm.saveProgressNote(note.copy(pinned = false))
                            }) { Text(trText("Unpin", "पिन हटाएँ")) }
                        }
                    }
                }
            }
        }
    }

    if (memberFormOpen) {
        MemberFormDialog(
            buildingId = building.id, existing = memberFormTarget,
            onDismiss = { memberFormOpen = false },
            onSave = { vm.saveMember(it); memberFormOpen = false }
        )
    }
    if (deleteSite) {
        ConfirmDeleteDialog(
            "${building.name} (${strings.sites})",
            onDismiss = { deleteSite = false },
            onConfirm = { vm.deleteBuilding(building); deleteSite = false }
        )
    }
    deleteMember?.let { member ->
        ConfirmDeleteDialog(
            member.name,
            onDismiss = { deleteMember = null },
            onConfirm = { vm.deleteMember(member); deleteMember = null }
        )
    }
    deletePhoto?.let { photo ->
        ConfirmDeleteDialog(
            strings.sitePhoto,
            onDismiss = { deletePhoto = null },
            onConfirm = { vm.deletePhoto(photo); deletePhoto = null }
        )
    }
    deleteProgress?.let { note ->
        ConfirmDeleteDialog(
            strings.progressNote,
            onDismiss = { deleteProgress = null },
            onConfirm = { vm.deleteProgressNote(note); deleteProgress = null }
        )
    }
}

// ---------------- Crack detail ----------------

val SERIOUS_SIGNS = listOf(
    "Crack is growing",
    "Diagonal crack near column or beam",
    "Crack through the wall (both sides)",
    "Concrete pieces falling / steel visible",
    "Door or window now jammed",
    "Floor or roof sagging",
    "Water leaking through crack",
    "Crack wider than a coin edge"
)

@Composable
fun CrackDetailScreen(vm: AppViewModel, data: AppData, crack: CrackRecord, onBack: () -> Unit = {}) {
    val strings = LocalStrings.current
    var editOpen by remember { mutableStateOf(false) }
    var deleteOpen by remember { mutableStateOf(false) }
    var deleteUpdate by remember { mutableStateOf<com.insiter.app.data.CrackUpdate?>(null) }
    var updateNote by remember { mutableStateOf("") }
    var updateWidth by remember { mutableStateOf("") }
    var updatePhoto by remember { mutableStateOf("") }
    val updates = data.crackUpdates.filter { it.crackId == crack.id }.sortedByDescending { it.date }
    val memberName = data.members.firstOrNull { it.id == crack.memberId }?.name ?: ""

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(crack.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                listOf(crack.location, memberName, formatDate(crack.date))
                    .filter { it.isNotBlank() }.joinToString(" | "),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            if (crack.closePhotoPath.isNotBlank()) {
                Text(strings.closePhoto, fontWeight = FontWeight.SemiBold)
                PhotoThumb(crack.closePhotoPath, Modifier.fillMaxWidth().height(220.dp))
                Spacer(Modifier.height(8.dp))
            }
            if (crack.widePhotoPath.isNotBlank()) {
                Text(strings.widePhoto, fontWeight = FontWeight.SemiBold)
                PhotoThumb(crack.widePhotoPath, Modifier.fillMaxWidth().height(220.dp))
                Spacer(Modifier.height(8.dp))
            }
            Text("${strings.measuredWidth}: ${crack.widthMm?.let { "$it mm" } ?: strings.notMeasured}")
            Text("${strings.repeatCheck}: ${formatDate(crack.repeatDate)}" +
                if (crack.done) " (done)" else "")
            if (crack.seriousSigns.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    "Serious signs ticked: ${crack.seriousSigns}",
                    color = BrandOrange, fontWeight = FontWeight.SemiBold
                )
                Text(
                    "Please get this checked by a qualified engineer.",
                    color = BrandOrange
                )
            }
            if (crack.note.isNotBlank()) Text("${strings.notes}: ${crack.note}")
            if (crack.engineerRemark.isNotBlank()) {
                Text("${strings.engineerRemark}: ${crack.engineerRemark}")
            }
            Spacer(Modifier.height(8.dp))
            Row {
                OutlinedButton(onClick = { editOpen = true }) { Text(strings.edit) }
                Spacer(Modifier.width(8.dp))
                if (!crack.done) {
                    OutlinedButton(onClick = { vm.saveCrack(crack.copy(done = true)) }) {
                        Text(strings.markDone)
                    }
                    Spacer(Modifier.width(8.dp))
                }
                OutlinedButton(onClick = { deleteOpen = true }) { Text(strings.delete) }
            }

            SectionTitle(strings.historyTimeline)
            Text("Add an update when you check this crack again.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            FormField("Update note", updateNote) { updateNote = it }
            FormField("Width now (mm)", updateWidth) { updateWidth = it }
            PhotoField("Update photo", updatePhoto) { updatePhoto = it }
            Button(
                onClick = {
                    vm.addCrackUpdate(
                        CrackUpdate(
                            crackId = crack.id, date = startOfToday(),
                            note = updateNote, widthMm = updateWidth.toDoubleOrNull()?.takeIf { it > 0 && it.isFinite() },
                            photoPath = updatePhoto
                        )
                    )
                    updateNote = ""; updateWidth = ""; updatePhoto = ""
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text(strings.addUpdate) }
            if (updates.isEmpty()) EmptyText(strings.noUpdates)
        }
        items(updates) { update ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            formatDate(update.date), fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { deleteUpdate = update }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete update")
                        }
                    }
                    if (update.note.isNotBlank()) Text(update.note)
                    update.widthMm?.let { Text("Width: $it mm", color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    if (update.photoPath.isNotBlank()) {
                        PhotoThumb(update.photoPath, Modifier.fillMaxWidth().height(160.dp))
                    }
                }
            }
        }
        item {
            Spacer(Modifier.height(12.dp))
            Text(DISCLAIMER, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }

    if (editOpen) {
        CrackFormDialog(
            data = data, presetBuildingId = crack.buildingId, existing = crack,
            onDismiss = { editOpen = false },
            onSave = { vm.saveCrack(it); editOpen = false }
        )
    }
    deleteUpdate?.let { u ->
        ConfirmDeleteDialog(
            formatDate(u.date),
            onDismiss = { deleteUpdate = null },
            onConfirm = { vm.deleteCrackUpdate(u); deleteUpdate = null },
            permanent = true
        )
    }
    if (deleteOpen) {
        ConfirmDeleteDialog(
            "this crack record",
            onDismiss = { deleteOpen = false },
            onConfirm = { vm.deleteCrack(crack); deleteOpen = false }
        )
    }
}

// ---------------- Pour detail ----------------

@Composable
fun PourDetailScreen(vm: AppViewModel, data: AppData, pour: Pour, onBack: () -> Unit = {}) {
    val strings = LocalStrings.current
    var deleteOpen by remember { mutableStateOf(false) }
    var editOpen by remember { mutableStateOf(false) }
    val samples = data.samples.filter { it.pourId == pour.id }.sortedBy { it.plannedAgeDays }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(pour.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                "${strings.gradeLabel} ${pour.grade} | ${strings.castLabel} ${formatDate(pour.castingDate)}",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (pour.membersText.isNotBlank()) Text("${strings.membersLabel}: ${pour.membersText}")
            if (pour.notes.isNotBlank()) Text("${strings.notes}: ${pour.notes}")
            Spacer(Modifier.height(8.dp))
            Row {
                OutlinedButton(onClick = { editOpen = true }) { Text(strings.edit) }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { deleteOpen = true }) { Text(strings.delete) }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                strings.enterCubeNote,
                color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall
            )
        }
        items(samples) { sample ->
            val specimens = data.specimens.filter { it.sampleId == sample.id }
            val results = specimens.map { it.resultMpa }
            val average = Logic.cubeAverage(results)
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        "${sample.label} - ${strings.plannedLabel} ${formatDate(sample.plannedDate)}",
                        fontWeight = FontWeight.Bold
                    )
                    specimens.forEach { specimen ->
                        SpecimenRow(vm, specimen)
                    }
                    if (specimens.size < 6) {
                        TextButton(onClick = {
                            val next = (specimens.mapNotNull {
                                it.label.removePrefix("Cube ").toIntOrNull()
                            }.maxOrNull() ?: specimens.size) + 1
                            vm.addSpecimen(sample.id, "Cube $next")
                        }) { Text(strings.addCube) }
                    }
                    Text(
                        "${strings.averageTested}: " +
                            (average?.let { String.format(Locale.ENGLISH, "%.2f MPa", it) } ?: "-")
                    )
                    if (Logic.isIncomplete(results)) {
                        Text(strings.incompleteCubes, color = BrandOrange)
                    }
                    if (!Logic.isIncomplete(results) && Logic.needsEngineerReview(average, pour.grade, sample.plannedAgeDays)) {
                        Text(
                            "${strings.needsReview}: ${strings.averageTested} < ${pour.grade}.",
                            color = BrandOrange, fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
        item {
            Spacer(Modifier.height(12.dp))
            Text(DISCLAIMER, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }

    if (editOpen) {
        PourEditDialog(
            pour = pour,
            onDismiss = { editOpen = false },
            onSave = { vm.savePour(it); editOpen = false }
        )
    }
    if (deleteOpen) {
        ConfirmDeleteDialog(
            "this pour and its cube records",
            onDismiss = { deleteOpen = false },
            onConfirm = { vm.deletePour(pour); deleteOpen = false }
        )
    }
}

@Composable
fun SpecimenRow(vm: AppViewModel, specimen: Specimen) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    var deleteOpen by remember { mutableStateOf(false) }
    var resultText by remember(specimen.id, specimen.resultMpa) {
        mutableStateOf(specimen.resultMpa?.toString() ?: "")
    }
    var dateText by remember(specimen.id, specimen.testedDate) {
        mutableStateOf(dateInputText(specimen.testedDate ?: startOfToday()))
    }
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(specimen.label, modifier = Modifier.width(64.dp))
        OutlinedTextField(
            value = resultText, onValueChange = { resultText = it },
            label = { Text("MPa") }, singleLine = true,
            modifier = Modifier.weight(1f)
        )
        Spacer(Modifier.width(6.dp))
        OutlinedTextField(
            value = dateText, onValueChange = { dateText = it },
            label = { Text("yyyy-MM-dd") }, singleLine = true,
            modifier = Modifier.weight(1.2f)
        )
        IconButton(onClick = {
            val value = if (resultText.isBlank()) null else resultText.toDoubleOrNull()
            val tested = parseDate(dateText)
            when {
                resultText.isNotBlank() && !Logic.isValidCubeResult(value) ->
                    Toast.makeText(context, strings.invalidMpa, Toast.LENGTH_LONG).show()
                value != null && tested == null ->
                    Toast.makeText(context, strings.invalidMpa, Toast.LENGTH_LONG).show()
                else -> vm.saveSpecimen(
                    specimen.copy(
                        resultMpa = value,
                        testedDate = if (value != null) tested else null
                    )
                )
            }
        }) {
            Icon(Icons.Filled.Check, contentDescription = strings.save, tint = BrandBlue)
        }
        IconButton(onClick = { deleteOpen = true }) {
            Icon(Icons.Filled.Delete, contentDescription = strings.delete)
        }
    }
    if (deleteOpen) {
        ConfirmDeleteDialog(
            specimen.label,
            onDismiss = { deleteOpen = false },
            onConfirm = { vm.deleteSpecimen(specimen); deleteOpen = false },
            permanent = true
        )
    }
}

// ---------------- Forms ----------------

@Composable
fun FormDialog(
    title: String, saveEnabled: Boolean,
    onDismiss: () -> Unit, onSave: () -> Unit,
    content: @Composable () -> Unit
) {
    val strings = LocalStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) { content() }
        },
        confirmButton = {
            TextButton(onClick = onSave, enabled = saveEnabled) { Text(strings.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}

fun capWords(v: String): String =
    v.split(" ").joinToString(" ") { w -> w.replaceFirstChar { it.uppercase() } }

@Composable
fun SiteFormDialog(existing: Building?, onDismiss: () -> Unit, onSave: (Building) -> Unit) {
    val strings = LocalStrings.current
    var name by remember { mutableStateOf(existing?.name ?: "") }
    var city by remember { mutableStateOf(existing?.address ?: "") }
    var type by remember { mutableStateOf(when (existing?.type) {
        "House" -> "Residential"; "School", "Office", "Hospital", "Shop" -> "Commercial"
        null -> "Commercial"; else -> existing.type }) }
    var mapsUrl by remember { mutableStateOf(existing?.mapsUrl ?: "") }
    var photoPath by remember { mutableStateOf(existing?.photoPath ?: "") }
    var locStatus by remember { mutableStateOf("") }
    val context = androidx.compose.ui.platform.LocalContext.current
    val locSavedMsg = trText("Location saved ✓ — edit the Area / City box above if needed.", "स्थान सेव हो गया ✓ — ज़रूरत हो तो ऊपर क्षेत्र / शहर बॉक्स बदल लें।")
    val locFailMsg = trText("Location not available. You can still create the site.", "स्थान उपलब्ध नहीं है। आप फिर भी साइट बना सकते हैं।")
    fun saveDeviceLocation() {
        try {
            val lm = context.getSystemService(android.content.Context.LOCATION_SERVICE) as android.location.LocationManager
            val loc = listOf(android.location.LocationManager.GPS_PROVIDER, android.location.LocationManager.NETWORK_PROVIDER)
                .firstNotNullOfOrNull { provider -> try { lm.getLastKnownLocation(provider) } catch (_: Exception) { null } }
            if (loc != null) {
                mapsUrl = "https://www.google.com/maps?q=" + loc.latitude + "," + loc.longitude
                locStatus = locSavedMsg
                // Reverse-geocode on a background thread; detected area/city
                // fills the editable Area / City box, user can change it.
                Thread {
                    try {
                        @Suppress("DEPRECATION")
                        val addr = android.location.Geocoder(context, java.util.Locale.ENGLISH)
                            .getFromLocation(loc.latitude, loc.longitude, 1)?.firstOrNull()
                        if (addr != null) {
                            val area = addr.subLocality ?: addr.thoroughfare ?: addr.locality ?: ""
                            val cityName = addr.locality ?: addr.subAdminArea ?: addr.adminArea ?: ""
                            val place = listOf(area, cityName)
                                .filter { it.isNotBlank() }.distinct().joinToString(", ")
                            if (place.isNotBlank()) city = capWords(place).take(60)
                        }
                    } catch (_: Exception) { }
                }.start()
            } else locStatus = locFailMsg
        } catch (_: Exception) {
            locStatus = locFailMsg
        }
    }
    val locPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> if (granted) saveDeviceLocation()
        else locStatus = locFailMsg }
    FormDialog(
        title = if (existing == null) strings.addSite else strings.editSite,
        saveEnabled = name.isNotBlank(), onDismiss = onDismiss,
        onSave = {
            onSave(
                (existing ?: Building(name = name)).copy(
                    name = capWords(name.trim()).take(60), address = capWords(city.trim()).take(60), type = type, mapsUrl = mapsUrl, photoPath = photoPath
                )
            )
        }
    ) {
        FormField("Site name *", name, compact = true) { name = capWords(it).take(60) }
        OptionField(
            strings.type, type,
            listOf("Commercial", "Residential", "Personal", "Other")
        ) { type = it }
        FormField(trText("Area name", "क्षेत्र का नाम"), city, compact = true) { city = capWords(it).take(60) }
        PhotoField(trText("Site photo", "साइट फ़ोटो"), photoPath) { photoPath = it }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = {
            locPermission.launch(android.Manifest.permission.ACCESS_FINE_LOCATION)
        }, modifier = Modifier.fillMaxWidth()) {
            Text(if (mapsUrl.isBlank()) trText("📍 Use my location", "📍 मेरा स्थान उपयोग करें")
                 else trText("📍 Use my location", "📍 मेरा स्थान उपयोग करें"))
        }
        if (locStatus.isNotBlank()) Text(locStatus, style = MaterialTheme.typography.bodySmall)
        if (mapsUrl.isNotBlank()) TextButton(onClick = { openUrl(context, mapsUrl) }) {
            Text(trText("📍 Open in Google Maps", "📍 Google Maps में खोलें"))
        }
    }
}

@Composable
fun MemberFormDialog(
    buildingId: Long, existing: Member?,
    onDismiss: () -> Unit, onSave: (Member) -> Unit
) {
    val strings = LocalStrings.current
    var name by remember { mutableStateOf(existing?.name ?: "") }
    var type by remember { mutableStateOf(existing?.type ?: "Room") }
    var block by remember { mutableStateOf(existing?.block ?: "") }
    var floor by remember { mutableStateOf(existing?.floor ?: "") }
    var notes by remember { mutableStateOf(existing?.notes ?: "") }
    FormDialog(
        title = if (existing == null) strings.addElementMember
            else strings.editElementMember,
        saveEnabled = name.isNotBlank(), onDismiss = onDismiss,
        onSave = {
            onSave(
                (existing ?: Member(buildingId = buildingId, name = name)).copy(
                    name = name.trim(), type = type, block = block.trim(),
                    floor = floor.trim(), notes = notes.trim()
                )
            )
        }
    ) {
        FormField("Name (e.g. Room 101, Column C1) *", name) { name = it }
        OptionField(
            strings.type, type,
            listOf("Room", "Column", "Beam", "Slab", "Wall", "Staircase", "Other")
        ) { type = it }
        FormField(strings.buildingBlock, block) { block = it }
        FormField(strings.floor, floor) { floor = it }
        FormField(strings.notes, notes) { notes = it }
    }
}

/** Site dropdown. Duplicate site names get an id suffix so the right
 *  site is always selected when many sites exist. */
@Composable
fun SitePicker(data: AppData, selectedId: Long?, onSelect: (Long) -> Unit) {
    val strings = LocalStrings.current
    val labels = siteLabels(data)
    val selectedName = labels[selectedId] ?: strings.selectSite
    OptionField(trText("Site", "साइट"), selectedName, data.buildings.map { labels[it.id] ?: it.name }) { label ->
        data.buildings.firstOrNull { labels[it.id] == label }?.let { onSelect(it.id) }
    }
}

fun siteLabels(data: AppData): Map<Long, String> {
    val nameCounts = data.buildings.groupingBy { it.name }.eachCount()
    return data.buildings.associate { site ->
        site.id to if ((nameCounts[site.name] ?: 0) > 1) {
            "${site.name} (#${site.id})"
        } else {
            site.name
        }
    }
}

@Composable
fun MemberPicker(data: AppData, buildingId: Long?, selectedId: Long?, onSelect: (Long?) -> Unit) {
    val strings = LocalStrings.current
    val members = data.members.filter { it.buildingId == buildingId }
    // Show Building/Floor with the element so hierarchy stays clear.
    fun label(member: Member): String {
        val place = listOf(member.block, member.floor)
            .filter { it.isNotBlank() }.joinToString(" | ")
        return if (place.isBlank()) member.name else "${member.name} ($place)"
    }
    val labels = members.associate { it.id to label(it) }
    val selectedName = labels[selectedId] ?: "None"
    OptionField(
        strings.elementMemberOptional, selectedName,
        listOf("None") + members.map { labels[it.id] ?: it.name }
    ) { chosen ->
        onSelect(members.firstOrNull { labels[it.id] == chosen }?.id)
    }
}

@Composable
fun SitePhotoUpdateDialog(building: Building, onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var path by remember(building.id) { mutableStateOf(building.photoPath) }
    FormDialog(
        title = trText("Site Photo Update", "साइट फ़ोटो अपडेट"),
        saveEnabled = path.isNotBlank(),
        onDismiss = onDismiss,
        onSave = { onSave(cropPhotoCenter43(path)) }
    ) {
        Text(trText("Camera / Gallery, crop and compress, saved on this device.",
            "कैमरा / गैलरी, क्रॉप और कंप्रेस, इसी डिवाइस पर सेव।"),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall)
        PhotoField(trText("Site photo", "साइट फ़ोटो"), path) { path = it }
        if (path.isNotBlank()) {
            TextButton(onClick = { cropPhotoCenter43(path) }) { Text("Crop 4:3") }
        }
    }
}

@Composable
fun PhotoFormDialog(
    data: AppData, presetBuildingId: Long?,
    onDismiss: () -> Unit, onSave: (PhotoRecord) -> Unit
) {
    var buildingId by remember { mutableStateOf(presetBuildingId ?: data.buildings.firstOrNull()?.id) }
    var memberId by remember { mutableStateOf<Long?>(null) }
    var path by remember { mutableStateOf("") }
    var dateText by remember { mutableStateOf(dateInputText(startOfToday())) }
    var note by remember { mutableStateOf("") }
    val date = parseDate(dateText)
    FormDialog(
        title = trText("Add Plan", "योजना जोड़ें"),
        saveEnabled = buildingId != null && path.isNotBlank() && date != null,
        onDismiss = onDismiss,
        onSave = {
            onSave(
                PhotoRecord(
                    buildingId = buildingId!!, memberId = memberId,
                    photoPath = path, date = date!!, note = note.trim()
                )
            )
        }
    ) {
        SitePicker(data, buildingId) { buildingId = it; memberId = null }
        PhotoField(trText("Plan photo / PDF *", "योजना फ़ोटो / PDF *"), path, allowPdf = true, autoOpenChoice = true) { path = it }
        FormField("Date (yyyy-MM-dd)", dateText) { dateText = it }
        FormField(trText("Plan text", "योजना का विवरण"), note) { note = it }
    }
}

@Composable
fun CrackFormDialog(
    data: AppData, presetBuildingId: Long?, existing: CrackRecord? = null,
    onAddSite: () -> Unit = {},
    onDismiss: () -> Unit, onSave: (CrackRecord) -> Unit
) {
    var buildingId by remember {
        mutableStateOf(existing?.buildingId ?: presetBuildingId ?: data.buildings.firstOrNull()?.id)
    }
    var memberId by remember { mutableStateOf(existing?.memberId) }
    var title by remember { mutableStateOf(existing?.title ?: "") }
    var location by remember { mutableStateOf(existing?.location ?: "") }
    var closePath by remember { mutableStateOf(existing?.closePhotoPath ?: "") }
    var widePath by remember { mutableStateOf(existing?.widePhotoPath ?: "") }
    var dateText by remember {
        mutableStateOf(dateInputText(existing?.date ?: startOfToday()))
    }
    var widthText by remember { mutableStateOf(existing?.widthMm?.toString() ?: "") }
    var note by remember { mutableStateOf(existing?.note ?: "") }
    var remark by remember { mutableStateOf(existing?.engineerRemark ?: "") }
    var repeatText by remember {
        mutableStateOf(existing?.repeatDate?.let { dateInputText(it) } ?: "")
    }
    var signs by remember {
        mutableStateOf(
            existing?.seriousSigns?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() }
                ?.toSet() ?: emptySet()
        )
    }
    val date = parseDate(dateText)
    val repeatDate = if (repeatText.isBlank()) null else parseDate(repeatText)
    val repeatValid = repeatText.isBlank() || repeatDate != null

    FormDialog(
        title = if (existing == null) "Crack Record" else "Edit Crack Record",
        saveEnabled = buildingId != null && closePath.isNotBlank() && date != null && repeatValid,
        onDismiss = onDismiss,
        onSave = {
            val base = existing ?: CrackRecord(
                buildingId = buildingId!!, title = title, date = date!!
            )
            onSave(
                base.copy(
                    buildingId = buildingId!!, memberId = memberId,
                    title = title.trim().ifBlank { "Crack photo" }, location = location.trim(),
                    closePhotoPath = closePath, widePhotoPath = widePath,
                    date = date!!, widthMm = widthText.toDoubleOrNull()?.takeIf { it > 0 && it.isFinite() },
                    seriousSigns = signs.joinToString(", "),
                    note = note.trim(), engineerRemark = remark.trim(),
                    repeatDate = repeatDate
                )
            )
        }
    ) {
        if (data.buildings.isEmpty()) {
            Text(trText("Add a site first", "पहले साइट जोड़ें"),
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onAddSite, modifier = Modifier.fillMaxWidth()) {
                Text(trText("+ Add Site", "+ साइट जोड़ें"))
            }
        } else {
            SitePicker(data, buildingId) { buildingId = it; memberId = null }
        }
        PhotoField(trText("Crack photo", "क्रैक फ़ोटो"), closePath, autoOpenChoice = existing == null) { closePath = it }
        if (closePath.isNotBlank()) {
            FormField(trText("Remark", "टिप्पणी"), remark) { remark = it }
            val remarkChips = listOf("Wall crack", "Column crack", "Beam crack",
                "Slab crack", "Plaster crack", "Dampness / Seepage",
                "Honeycombing", "No crack observed")
            remarkChips.chunked(3).forEach { rowChips ->
                Row(Modifier.fillMaxWidth()) {
                    rowChips.forEach { chip ->
                        AssistChip(
                            onClick = {
                                remark = when {
                                    remark.isBlank() -> chip
                                    remark.contains(chip) -> remark
                                    else -> remark.trimEnd().removeSuffix(",") + ", " + chip
                                }
                            },
                            label = { Text(chip, style = MaterialTheme.typography.bodySmall) },
                            modifier = Modifier.padding(end = 6.dp, top = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PourFormDialog(
    data: AppData, presetBuildingId: Long,
    onDismiss: () -> Unit, onSave: (Pour) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("M25") }
    var castingText by remember { mutableStateOf(dateInputText(startOfToday())) }
    var membersText by remember { mutableStateOf("") }
    var memberId by remember { mutableStateOf<Long?>(null) }
    var notes by remember { mutableStateOf("") }
    val casting = parseDate(castingText)
    FormDialog(
        title = "Concrete Pour",
        saveEnabled = title.isNotBlank() && casting != null,
        onDismiss = onDismiss,
        onSave = {
            onSave(
                Pour(
                    buildingId = presetBuildingId, title = title.trim(), grade = grade,
                    castingDate = casting!!, membersText = membersText.trim(),
                    memberId = memberId, notes = notes.trim()
                )
            )
        }
    ) {
        FormField("Title (e.g. Slab S1 pour) *", title) { title = it }
        OptionField(
            "Grade", grade,
            listOf("M10", "M15", "M20", "M25", "M30", "M35", "M40")
        ) { grade = it }
        FormField("Casting date (yyyy-MM-dd)", castingText) { castingText = it }
        Text(
            "7-day and 28-day cube samples (3 cubes each) will be created automatically.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        FormField("Members (e.g. Slab S1, Beam B2)", membersText) { membersText = it }
        MemberPicker(data, presetBuildingId, memberId) { memberId = it }
        FormField("Notes", notes) { notes = it }
    }
}

@Composable
fun PourEditDialog(pour: Pour, onDismiss: () -> Unit, onSave: (Pour) -> Unit) {
    var title by remember { mutableStateOf(pour.title) }
    var grade by remember { mutableStateOf(pour.grade) }
    var membersText by remember { mutableStateOf(pour.membersText) }
    var notes by remember { mutableStateOf(pour.notes) }
    FormDialog(
        title = "Edit Pour", saveEnabled = title.isNotBlank(),
        onDismiss = onDismiss,
        onSave = {
            onSave(
                pour.copy(
                    title = title.trim(), grade = grade,
                    membersText = membersText.trim(), notes = notes.trim()
                )
            )
        }
    ) {
        FormField("Title *", title) { title = it }
        OptionField(
            "Grade", grade,
            listOf("M10", "M15", "M20", "M25", "M30", "M35", "M40")
        ) { grade = it }
        Text("${LocalStrings.current.castingDate}: ${formatDate(pour.castingDate)}", color = MaterialTheme.colorScheme.onSurfaceVariant)
        FormField("Members", membersText) { membersText = it }
        FormField("Notes", notes) { notes = it }
    }
}

@Composable
fun ReminderFormDialog(
    data: AppData, onDismiss: () -> Unit, onSave: (Reminder) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var dateText by remember { mutableStateOf(dateInputText(startOfToday())) }
    var note by remember { mutableStateOf("") }
    var buildingId by remember { mutableStateOf<Long?>(null) }
    val date = parseDate(dateText)
    FormDialog(
        title = "Add Reminder",
        saveEnabled = title.isNotBlank() && date != null,
        onDismiss = onDismiss,
        onSave = {
            onSave(
                Reminder(
                    buildingId = buildingId, title = title.trim(),
                    date = date!!, note = note.trim()
                )
            )
        }
    ) {
        FormField("Title *", title) { title = it }
        FormField("Date (yyyy-MM-dd)", dateText) { dateText = it }
        val labels = siteLabels(data)
        val siteName = labels[buildingId] ?: "None"
        OptionField(
            LocalStrings.current.siteOptional, siteName,
            listOf("None") + data.buildings.map { labels[it.id] ?: it.name }
        ) { label ->
            buildingId = data.buildings.firstOrNull { labels[it.id] == label }?.id
        }
        FormField("Note", note) { note = it }
    }
}
