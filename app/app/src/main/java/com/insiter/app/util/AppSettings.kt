package com.insiter.app.util

import android.content.Context

/** User-facing language. Internal records/DB names do not change with language. */
enum class AppLanguage { ENGLISH, HINGLISH, HINDI }

enum class AppThemeMode { SYSTEM, LIGHT, DARK }

/**
 * Tiny SharedPreferences store for language + theme only.
 * All site data stays in Room; no account, no cloud, no extra library.
 */
object AppSettings {
    private const val PREFS = "insiter_settings"
    private const val KEY_LANGUAGE = "language"
    private const val KEY_THEME = "theme_mode"

    fun loadLanguage(context: Context): AppLanguage =
        try {
            AppLanguage.valueOf(
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .getString(KEY_LANGUAGE, AppLanguage.ENGLISH.name)
                    ?: AppLanguage.ENGLISH.name
            )
        } catch (e: Exception) {
            AppLanguage.ENGLISH
        }

    fun saveLanguage(context: Context, language: AppLanguage) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_LANGUAGE, language.name).apply()
    }

    fun loadThemeMode(context: Context): AppThemeMode =
        try {
            AppThemeMode.valueOf(
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .getString(KEY_THEME, AppThemeMode.SYSTEM.name)
                    ?: AppThemeMode.SYSTEM.name
            )
        } catch (e: Exception) {
            AppThemeMode.SYSTEM
        }

    fun saveThemeMode(context: Context, mode: AppThemeMode) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_THEME, mode.name).apply()
    }
}

/**
 * Main UI labels from a string map (English / Hindi).
 * Typed accessors keep call sites compile-safe; a missing key falls back
 * to the key itself so a typo is visible instead of crashing.
 * Detailed form guidance may stay English in this version; navigation,
 * home tiles, settings and section headings are fully switched.
 */
class UiStrings(private val map: Map<String, String>) {
    private fun s(key: String): String = map[key] ?: key

    val home get() = s("home")
    val sites get() = s("sites")
    val due get() = s("due")
    val reports get() = s("reports")
    val settings get() = s("settings")
    val back get() = s("back")
    val addSite get() = s("add_site")
    val editSite get() = s("edit_site")
    val renameSite get() = s("rename_site")
    val deleteSite get() = s("delete_site")
    val mySites get() = s("my_sites")
    val sitePhoto get() = s("site_photo")
    val crackPhoto get() = s("crack_photo")
    val learn get() = s("learn")
    val learnSub get() = s("learn_sub")
    val tagline get() = s("tagline")
    val healthScore get() = s("health_score")
    val complete get() = s("complete")
    val pending get() = s("pending")
    val overdue get() = s("overdue")
    val records get() = s("records")
    val dueToday get() = s("due_today")
    val seeAll get() = s("see_all")
    val nothingDueToday get() = s("nothing_due_today")
    val healthNote get() = s("health_note")
    val upcoming get() = s("upcoming")
    val done get() = s("done")
    val addReminder get() = s("add_reminder")
    val noSitesYet get() = s("no_sites_yet")
    val addSiteFirst get() = s("add_site_first")
    val photos get() = s("photos")
    val cracks get() = s("cracks")
    val pours get() = s("pours")
    val elementsMembers get() = s("elements_members")
    val addElementMember get() = s("add_element_member")
    val editElementMember get() = s("edit_element_member")
    val noElementsYet get() = s("no_elements_yet")
    val testing get() = s("testing")
    val concretePours get() = s("concrete_pours")
    val addPour get() = s("add_pour")
    val noPoursYet get() = s("no_pours_yet")
    val progressNotes get() = s("progress_notes")
    val progressNote get() = s("progress_note")
    val addProgressNote get() = s("add_progress_note")
    val noProgressNotes get() = s("no_progress_notes")
    val sitePhotos get() = s("site_photos")
    val addSitePhoto get() = s("add_site_photo")
    val noPhotoRecords get() = s("no_photo_records")
    val crackRecords get() = s("crack_records")
    val addCrackRecord get() = s("add_crack_record")
    val noCrackRecords get() = s("no_crack_records")
    val crackRecord get() = s("crack_record")
    val concretePour get() = s("concrete_pour")
    val edit get() = s("edit")
    val delete get() = s("delete")
    val save get() = s("save")
    val cancel get() = s("cancel")
    val siteName get() = s("site_name")
    val selectSite get() = s("select_site")
    val siteOptional get() = s("site_optional")
    val elementMemberOptional get() = s("element_member_optional")
    val sitePhotoRecord get() = s("site_photo_record")
    val choosePhoto get() = s("choose_photo")
    val camera get() = s("camera")
    val type get() = s("type")
    val address get() = s("address")
    val ownerName get() = s("owner_name")
    val notes get() = s("notes")
    val language get() = s("language")
    val english get() = s("english")
    val hindi get() = s("hindi")
    val hinglish get() = s("hinglish")
    val theme get() = s("theme")
    val system get() = s("system")
    val light get() = s("light")
    val dark get() = s("dark")
    val backup get() = s("backup")
    val backupNote get() = s("backup_note")
    val exportBackup get() = s("export_backup")
    val importBackup get() = s("import_backup")
    val storage get() = s("storage")
    val storageNote get() = s("storage_note")
    val learnAndLegal get() = s("learn_and_legal")
    val learnBlog get() = s("learn_blog")
    val privacyPolicy get() = s("privacy_policy")
    val terms get() = s("terms")
    val openFullPageOnline get() = s("open_full_page_online")
    val demo get() = s("demo")
    val loadDemoData get() = s("load_demo_data")
    val about get() = s("about")
    val version get() = s("version")
    val aboutText get() = s("about_text")
    val sitePdfReport get() = s("site_pdf_report")
    val sitePdfNote get() = s("site_pdf_note")
    val preparedBy get() = s("prepared_by")
    val pdfTools get() = s("pdf_tools")
    val quality get() = s("quality")
    val high get() = s("high")
    val balanced get() = s("balanced")
    val small get() = s("small")
    val openPdf get() = s("open_pdf")
    val open get() = s("open")
    val share get() = s("share")
    val imagesToPdf get() = s("images_to_pdf")
    val compressImages get() = s("compress_images")
    val compressPdf get() = s("compress_pdf")
    val pdfToolsNote get() = s("pdf_tools_note")
    val generating get() = s("generating")
    val noViewer get() = s("no_viewer")
    val failedTryAgain get() = s("failed_try_again")
    val sitePhotoCheck get() = s("site_photo_check")
    val sitePhotoCheckSub get() = s("site_photo_check_sub")
    val siteHealth get() = s("site_health")
    val functions get() = s("functions")
    val functionsSub get() = s("functions_sub")
    val calculator get() = s("calculator")
    val calculatorSub get() = s("calculator_sub")
    val otherTools get() = s("other_tools")
    val photo get() = s("photo")
    val photoSub get() = s("photo_sub")
    val addSiteSub get() = s("add_site_sub")
    val learnSub2 get() = s("learn_sub2")
    val openLearn get() = s("open_learn")
    val searchArticles get() = s("search_articles")
    val noArticles get() = s("no_articles")
    val articlesOnlineNote get() = s("articles_online_note")
    val buildingBlock get() = s("building_block")
    val floor get() = s("floor")
    val buildingFloorNotSet get() = s("building_floor_not_set")
    val hierarchyNote get() = s("hierarchy_note")
    val cannotUndo get() = s("cannot_undo")
    val nothingDue get() = s("nothing_due")
    val dueNote get() = s("due_note")
    val markDone get() = s("mark_done")
    val closePhoto get() = s("close_photo")
    val widePhoto get() = s("wide_photo")
    val measuredWidth get() = s("measured_width")
    val notMeasured get() = s("not_measured")
    val repeatCheck get() = s("repeat_check")
    val engineerRemark get() = s("engineer_remark")
    val historyTimeline get() = s("history_timeline")
    val addUpdate get() = s("add_update")
    val noUpdates get() = s("no_updates")
    val addCube get() = s("add_cube")
    val incompleteCubes get() = s("incomplete_cubes")
    val needsReview get() = s("needs_review")
    val averageTested get() = s("average_tested")
    val invalidMpa get() = s("invalid_mpa")
    val demoNote get() = s("demo_note")
    val importReplaceNote get() = s("import_replace_note")
    val seriousSigns get() = s("serious_signs")
    val castingDate get() = s("casting_date")
    val membersLabel get() = s("members_label")
    val gradeLabel get() = s("grade_label")
    val castLabel get() = s("cast_label")
    val plannedLabel get() = s("planned_label")
    val enterCubeNote get() = s("enter_cube_note")
}

fun uiStrings(language: AppLanguage): UiStrings = UiStrings(
    when (language) {
        AppLanguage.HINDI -> HINDI_STRINGS
        // Hinglish: same Hindi meaning, written in English (Roman) letters.
        AppLanguage.HINGLISH -> HINDI_STRINGS.mapValues { hinglishText(it.value) }
        AppLanguage.ENGLISH -> ENGLISH_STRINGS
    }
)

/** Hindi (Devanagari) text -> Hinglish (Roman letters), meaning unchanged. */
fun hinglishText(text: String): String =
    text.replace('।', '.').split(Regex("(?<=\\s)|(?=\\s)")).joinToString("") { part ->
        if (part.any { it in '\u0900'..'\u097F' })
            part.replace(Regex("[\u0900-\u097F]+")) { hinglishWord(it.value) }
        else part
    }

private val HINGLISH_WORDS = mapOf(
    "साइट" to "site", "साइटें" to "sites", "साइटों" to "sites", "रिकॉर्ड" to "record",
    "फ़ोटो" to "photo", "क्रैक" to "crack", "रिपोर्ट" to "report", "कैलकुलेटर" to "calculator",
    "स्कैनर" to "scanner", "हिस्ट्री" to "history", "फ़ीड" to "feed", "कोड" to "code",
    "ऐप" to "app", "सेटिंग्स" to "settings", "ब्लॉग" to "blog", "होम" to "home",
    "डेटा" to "data", "डिवाइस" to "device", "लोकल" to "local", "स्टोरेज" to "storage",
    "इंजीनियर" to "engineer", "कंक्रीट" to "concrete", "क्यूब" to "cube", "ग्रेड" to "grade",
    "कवर" to "cover", "क्योरिंग" to "curing", "सीमेंट" to "cement", "स्टील" to "steel",
    "कॉलम" to "column", "बीम" to "beam", "दीवार" to "wall", "भवन" to "building",
    "टंकी" to "tank", "पानी" to "water", "भार" to "load", "पवन" to "wind",
    "भूकंप" to "earthquake", "क्षेत्र" to "area", "शहर" to "city", "नाम" to "name",
    "तारीख़" to "date", "टिप्पणी" to "remark", "महत्वपूर्ण" to "important",
    "बिंदु" to "points", "फ़ॉर्मूला" to "formula", "सुरक्षा" to "safety",
    "नियम" to "terms", "शर्तें" to "conditions", "गोपनीयता" to "privacy",
    "नीति" to "policy", "जानकारी" to "about", "संपर्क" to "contact",
    "भाषा" to "language", "अंग्रेज़ी" to "English", "हिन्दी" to "Hindi",
    "में" to "mein", "है" to "hai", "हैं" to "hain", "नहीं" to "nahin",
    "करें" to "karen", "जोड़ें" to "joden", "देखें" to "dekhen", "खोलें" to "kholen",
    "चुनें" to "chunen", "लिखें" to "likhen", "जाँचें" to "janchen", "बनाएँ" to "banayen",
    "सेव" to "save", "चाहिए" to "chahiye", "के" to "ke", "की" to "ki", "का" to "ka",
    "को" to "ko", "से" to "se", "पर" to "par", "और" to "aur", "या" to "ya",
    "भी" to "bhi", "ही" to "hi", "यह" to "yeh", "इस" to "is", "अपनी" to "apni",
    "अपना" to "apna", "अपने" to "apne", "आपकी" to "aapki", "आपका" to "aapka",
    "आपके" to "aapke", "आप" to "aap", "सभी" to "sabhi", "कोई" to "koi",
    "कुछ" to "kuch", "अभी" to "abhi", "पहले" to "pehle", "ऊपर" to "upar",
    "नीचे" to "neeche", "यहाँ" to "yahan", "कैसे" to "kaise", "कब" to "kab",
    "क्या" to "kya", "सही" to "sahi", "सरल" to "simple", "आसान" to "aasaan",
    "तरीके" to "tareeke", "हिसाब" to "hisaab", "साथ" to "saath", "बिना" to "bina",
    "लिए" to "liye", "द्वारा" to "dwara", "अनुसार" to "anusar", "स्थिति" to "condition",
    "सामान्य" to "normal", "मुख्य" to "main", "पुराना" to "purana", "पुराने" to "purane",
    "कम" to "kam", "अधिक" to "adhik", "न्यूनतम" to "minimum", "अधिकतम" to "maximum",
    "दिन" to "din", "समय" to "samay", "काम" to "kaam", "तरह" to "tarah",
    "प्रकार" to "type", "सूची" to "list", "विषय" to "topics", "लेख" to "article",
    "छवि" to "image", "स्रोत" to "source", "मूल" to "original", "सामग्री" to "content",
    "मेरी" to "meri", "मेरे" to "mere", "जोड़ी" to "jodi", "गई" to "gayi",
    "लर्निंग" to "learning", "डिफ़ॉल्ट" to "default", "जुड़े" to "jude", "होता" to "hota", "होती" to "hoti",
    "होते" to "hote", "इसी" to "isi", "उसी" to "usi"
)

private fun hinglishWord(word: String): String {
    HINGLISH_WORDS[word]?.let { return it }
    val cons = mapOf('क' to "k", 'ख' to "kh", 'ग' to "g", 'घ' to "gh", 'ङ' to "ng",
        'च' to "ch", 'छ' to "chh", 'ज' to "j", 'झ' to "jh", 'ञ' to "ny", 'ट' to "t",
        'ठ' to "th", 'ड' to "d", 'ढ' to "dh", 'ण' to "n", 'त' to "t", 'थ' to "th",
        'द' to "d", 'ध' to "dh", 'न' to "n", 'प' to "p", 'फ' to "ph", 'ब' to "b",
        'भ' to "bh", 'म' to "m", 'य' to "y", 'र' to "r", 'ल' to "l", 'व' to "v",
        'श' to "sh", 'ष' to "sh", 'स' to "s", 'ह' to "h")
    val nukta = mapOf('क' to "q", 'ख' to "kh", 'ग' to "g", 'ज' to "z",
        'ड' to "d", 'ढ' to "dh", 'फ' to "f")
    val vow = mapOf('अ' to "a", 'आ' to "aa", 'इ' to "i", 'ई' to "ee", 'उ' to "u",
        'ऊ' to "oo", 'ऋ' to "ri", 'ए' to "e", 'ऐ' to "ai", 'ओ' to "o", 'औ' to "au")
    val mat = mapOf('ा' to "aa", 'ि' to "i", 'ी' to "ee", 'ु' to "u", 'ू' to "oo",
        'ृ' to "ri", 'े' to "e", 'ै' to "ai", 'ो' to "o", 'ौ' to "au", 'ॉ' to "o", 'ॅ' to "e")
    val out = StringBuilder(); var i = 0
    while (i < word.length) {
        val c = word[i]
        when {
            cons.containsKey(c) -> {
                var base = cons[c]!!; i++
                if (i < word.length && word[i] == '़') { nukta[c]?.let { base = it }; i++ }
                when {
                    i < word.length && word[i] == '्' -> { out.append(base); i++ }
                    i < word.length && mat.containsKey(word[i]) -> { out.append(base).append(mat[word[i]]); i++ }
                    else -> out.append(base).append('a')
                }
            }
            vow.containsKey(c) -> { out.append(vow[c]); i++ }
            c == 'ं' || c == 'ँ' -> { out.append('n'); i++ }
            c == 'ः' -> { out.append('h'); i++ }
            c == '्' || c == '़' -> i++
            c in '०'..'९' -> { out.append(c - '०'); i++ }
            else -> { out.append(c); i++ }
        }
    }
    var result = out.toString()
    if (result.endsWith("aa")) result = result.dropLast(1)
    if (result.endsWith("a")) result = result.dropLast(1)
    return result.ifEmpty { word }
}

private val ENGLISH_STRINGS: Map<String, String> = mapOf(
    "home" to "Home",
    "sites" to "Sites",
    "due" to "Due",
    "reports" to "Reports",
    "settings" to "Settings",
    "back" to "Back",
    "add_site" to "Add Site",
    "edit_site" to "Edit Site",
    "rename_site" to "Rename Site",
    "delete_site" to "Delete Site",
    "my_sites" to "My Sites",
    "site_photo" to "Site Photo",
    "crack_photo" to "Crack Photo",
    "learn" to "Feed",
    "learn_sub" to "Learn topics related to your field — trending guides and practical site learnings",
    "tagline" to "Site records, photos and tests",
    "health_score" to "Health Score",
    "complete" to "Complete",
    "pending" to "Pending",
    "overdue" to "Overdue",
    "records" to "Records",
    "due_today" to "Due Today",
    "see_all" to "See all",
    "nothing_due_today" to "Nothing due today.",
    "health_note" to "Record-keeping status only. This is not a safety certificate. " +
        "Final decision must be taken by a qualified engineer.",
    "upcoming" to "Upcoming",
    "done" to "Done",
    "add_reminder" to "Add Reminder",
    "no_sites_yet" to "No sites added yet. Create your first site above to start recording crack photos and reports.",
    "add_site_first" to "Add a site first",
    "photos" to "Photos",
    "cracks" to "Cracks",
    "pours" to "Pours",
    "elements_members" to "Elements / Members",
    "add_element_member" to "Add Element / Member",
    "edit_element_member" to "Edit Element / Member",
    "no_elements_yet" to "No elements yet. Add rooms, columns, beams...",
    "testing" to "Testing",
    "concrete_pours" to "Concrete Pours and Cube Tests",
    "add_pour" to "Add Concrete Pour",
    "no_pours_yet" to "No pours yet.",
    "progress_notes" to "Progress Notes",
    "progress_note" to "Progress note",
    "add_progress_note" to "Add Progress Note",
    "no_progress_notes" to "No progress notes yet.",
    "site_photos" to "Site Photos",
    "add_site_photo" to "Add Site Photo",
    "no_photo_records" to "No photo records yet.",
    "crack_records" to "Crack Records",
    "add_crack_record" to "Add Crack Record",
    "no_crack_records" to "No crack records yet.",
    "crack_record" to "Crack Record",
    "concrete_pour" to "Concrete Pour",
    "edit" to "Edit",
    "delete" to "Delete",
    "save" to "Save",
    "cancel" to "Cancel",
    "site_name" to "Site name *",
    "select_site" to "Select site",
    "site_optional" to "Site (optional)",
    "element_member_optional" to "Element / Member (optional)",
    "site_photo_record" to "Site Photo Record",
    "choose_photo" to "Choose photo",
    "camera" to "Camera",
    "type" to "Type",
    "address" to "Address",
    "owner_name" to "Owner name",
    "notes" to "Notes",
    "language" to "Language",
    "english" to "English",
    "hindi" to "Hindi",
    "hinglish" to "Hinglish",
    "theme" to "Theme",
    "system" to "System",
    "light" to "Light",
    "dark" to "Dark",
    "backup" to "Backup",
    "backup_note" to "All data stays on this phone. Export one backup file " +
        "(sites, records and photos) and keep it safe. Import replaces current data.",
    "export_backup" to "Export Backup",
    "import_backup" to "Import Backup",
    "storage" to "Storage and Offline",
    "storage_note" to "Works offline. Only Learn and legal pages open online in the browser. " +
        "Photos are saved compressed (max 1920 px, JPEG 82). App cache is kept within 50 MB.",
    "learn_and_legal" to "Learn and Legal",
    "learn_blog" to "Learn (Blog, online)",
    "privacy_policy" to "Privacy Policy",
    "terms" to "Terms and Conditions",
    "open_full_page_online" to "Open Full Page Online",
    "demo" to "Demo",
    "load_demo_data" to "Load Demo Data",
    "about" to "About",
    "version" to "Version",
    "about_text" to "InSitEr. Local-only site records: elements/members, testing, " +
        "progress notes, photos, cracks, due reminders and PDF reports. No login, no cloud.",
    "site_pdf_report" to "Site PDF Report",
    "site_pdf_note" to "One PDF per site: elements/members, testing, progress notes, " +
        "compressed photos, cracks and cube results.",
    "prepared_by" to "Prepared by (typed name, not verified)",
    "pdf_tools" to "PDF Tools",
    "quality" to "Quality",
    "high" to "High",
    "balanced" to "Balanced",
    "small" to "Small",
    "open_pdf" to "Open PDF",
    "open" to "Open",
    "share" to "Share",
    "images_to_pdf" to "Images to PDF",
    "compress_images" to "Compress Images",
    "compress_pdf" to "Compress PDF",
    "pdf_tools_note" to "Quality controls image size in the PDF. Balanced keeps photos clear " +
        "for site records. Compress PDF turns pages into images, so text will not be selectable.",
    "generating" to "Generating, please wait...",
    "no_viewer" to "No app found to open this file. Use Share instead.",
    "failed_try_again" to "Could not create the file. Please try again.",
    "site_photo_check" to "Site Photo Check",
    "site_photo_check_sub" to "Fast access: take or add a site photo with date and note",
    "site_health" to "Site Health",
    "functions" to "Functions",
    "functions_sub" to "Crack, cube testing, due work and reports",
    "calculator" to "Calculator",
    "calculator_sub" to "Concrete volume, steel weight and unit conversion",
    "other_tools" to "Calculator / Other Tools",
    "photo" to "Photo",
    "photo_sub" to "Site photo and crack photo records",
    "add_site_sub" to "Create a new site. You can keep many sites.",
    "learn_sub2" to "Trending topics and practical site learnings",
    "open_learn" to "Open Learn",
    "search_articles" to "Search articles (cube, crack, curing...)",
    "no_articles" to "No article found. Try another word.",
    "articles_online_note" to "Articles open online on the InSitEr blog. The list and search work offline.",
    "building_block" to "Building / Block (e.g. Main Building)",
    "floor" to "Floor (e.g. Ground)",
    "building_floor_not_set" to "Building / Floor not set",
    "hierarchy_note" to "Site > Building / Floor > Element / Member",
    "cannot_undo" to "This cannot be undone.",
    "nothing_due" to "Nothing due. Add a pour, crack re-check or reminder.",
    "due_note" to "Cube tests, crack re-checks and your reminders. Open a cube test to enter results.",
    "mark_done" to "Mark Done",
    "close_photo" to "Close photo",
    "wide_photo" to "Wide photo",
    "measured_width" to "Measured width",
    "not_measured" to "not measured",
    "repeat_check" to "Repeat check",
    "engineer_remark" to "Engineer remark",
    "history_timeline" to "History Timeline",
    "add_update" to "Add Update",
    "no_updates" to "No updates yet.",
    "add_cube" to "Add Cube",
    "incomplete_cubes" to "Incomplete - some cubes not tested yet (3 needed).",
    "needs_review" to "Needs engineer review",
    "average_tested" to "Average of tested",
    "invalid_mpa" to "Enter a valid result above 0 MPa (max 200).",
    "demo_note" to "A clearly labelled demo site will be added. You can delete it later.",
    "import_replace_note" to "Current data on this phone will be replaced by the backup. Invalid backup will not change current data.",
    "serious_signs" to "Serious signs checklist",
    "casting_date" to "Casting date",
    "members_label" to "Members",
    "grade_label" to "Grade",
    "cast_label" to "Cast",
    "planned_label" to "planned",
    "enter_cube_note" to "Enter each cube result in MPa. Average uses tested cubes only."
)

private val HINDI_STRINGS: Map<String, String> = mapOf(
    "home" to "होम",
    "sites" to "साइट्स",
    "due" to "बाकी काम",
    "reports" to "रिपोर्ट",
    "settings" to "सेटिंग्स",
    "back" to "वापस",
    "add_site" to "साइट जोड़ें",
    "edit_site" to "साइट बदलें",
    "rename_site" to "साइट का नाम बदलें",
    "delete_site" to "साइट हटाएँ",
    "my_sites" to "मेरी साइट्स",
    "site_photo" to "साइट फोटो",
    "crack_photo" to "दरार फोटो",
    "learn" to "सीखें",
    "learn_sub" to "अपने क्षेत्र से जुड़े विषय सीखें — ट्रेंडिंग गाइड और व्यावहारिक साइट लर्निंग",
    "tagline" to "साइट रिकॉर्ड, फोटो और टेस्ट",
    "health_score" to "हेल्थ स्कोर",
    "complete" to "पूरा",
    "pending" to "बाकी",
    "overdue" to "समय बीत गया",
    "records" to "रिकॉर्ड",
    "due_today" to "आज के काम",
    "see_all" to "सभी देखें",
    "nothing_due_today" to "आज कोई काम बाकी नहीं है।",
    "health_note" to "यह सिर्फ रिकॉर्ड की स्थिति है। यह सुरक्षा प्रमाणपत्र नहीं है। " +
        "अंतिम निर्णय योग्य इंजीनियर ही लेगा।",
    "upcoming" to "आने वाला",
    "done" to "हो गया",
    "add_reminder" to "रिमाइंडर जोड़ें",
    "no_sites_yet" to "अभी कोई साइट नहीं जोड़ी गई है। क्रैक फ़ोटो और रिपोर्ट रिकॉर्ड करना शुरू करने के लिए ऊपर अपनी पहली साइट बनाएँ।",
    "add_site_first" to "पहले एक साइट जोड़ें",
    "photos" to "फोटो",
    "cracks" to "दरारें",
    "pours" to "पोर",
    "elements_members" to "एलिमेंट / मेंबर",
    "add_element_member" to "एलिमेंट / मेंबर जोड़ें",
    "edit_element_member" to "एलिमेंट / मेंबर बदलें",
    "no_elements_yet" to "अभी कोई एलिमेंट नहीं है। कमरे, कॉलम, बीम जोड़ें...",
    "testing" to "टेस्टिंग",
    "concrete_pours" to "कंक्रीट पोर और क्यूब टेस्ट",
    "add_pour" to "कंक्रीट पोर जोड़ें",
    "no_pours_yet" to "अभी कोई पोर नहीं है।",
    "progress_notes" to "प्रगति नोट्स",
    "progress_note" to "प्रगति नोट",
    "add_progress_note" to "प्रगति नोट जोड़ें",
    "no_progress_notes" to "अभी कोई प्रगति नोट नहीं है।",
    "site_photos" to "साइट फोटो",
    "add_site_photo" to "साइट फोटो जोड़ें",
    "no_photo_records" to "अभी कोई फोटो रिकॉर्ड नहीं है।",
    "crack_records" to "दरार रिकॉर्ड",
    "add_crack_record" to "दरार रिकॉर्ड जोड़ें",
    "no_crack_records" to "अभी कोई दरार रिकॉर्ड नहीं है।",
    "crack_record" to "दरार रिकॉर्ड",
    "concrete_pour" to "कंक्रीट पोर",
    "edit" to "बदलें",
    "delete" to "हटाएँ",
    "save" to "सेव करें",
    "cancel" to "रद्द करें",
    "site_name" to "साइट का नाम *",
    "select_site" to "साइट चुनें",
    "site_optional" to "साइट (वैकल्पिक)",
    "element_member_optional" to "एलिमेंट / मेंबर (वैकल्पिक)",
    "site_photo_record" to "साइट फोटो रिकॉर्ड",
    "choose_photo" to "फोटो चुनें",
    "camera" to "कैमरा",
    "type" to "प्रकार",
    "address" to "पता",
    "owner_name" to "मालिक का नाम",
    "notes" to "नोट्स",
    "language" to "भाषा",
    "english" to "English",
    "hindi" to "हिन्दी",
    "hinglish" to "Hinglish",
    "theme" to "थीम",
    "system" to "सिस्टम",
    "light" to "लाइट",
    "dark" to "डार्क",
    "backup" to "बैकअप",
    "backup_note" to "सारा डेटा इसी फोन में रहता है। एक बैकअप फाइल " +
        "(साइट्स, रिकॉर्ड और फोटो) निकालकर सुरक्षित रखें। इम्पोर्ट करने पर मौजूदा डेटा बदल जाएगा।",
    "export_backup" to "बैकअप निकालें",
    "import_backup" to "बैकअप इम्पोर्ट करें",
    "storage" to "स्टोरेज और ऑफलाइन",
    "storage_note" to "ऐप ऑफलाइन चलता है। सिर्फ सीखें और कानूनी पेज ब्राउज़र में ऑनलाइन खुलते हैं। " +
        "फोटो कंप्रेस करके सेव होते हैं (अधिकतम 1920 px, JPEG 82)। ऐप कैश 50 MB के अंदर रखा जाता है।",
    "learn_and_legal" to "सीखें और कानूनी जानकारी",
    "learn_blog" to "सीखें (ब्लॉग, ऑनलाइन)",
    "privacy_policy" to "गोपनीयता नीति",
    "terms" to "नियम और शर्तें",
    "open_full_page_online" to "पूरा पेज ऑनलाइन खोलें",
    "demo" to "डेमो",
    "load_demo_data" to "डेमो डेटा जोड़ें",
    "about" to "ऐप के बारे में",
    "version" to "वर्ज़न",
    "about_text" to "InSitEr। सिर्फ फोन में रहने वाले साइट रिकॉर्ड: एलिमेंट/मेंबर, टेस्टिंग, " +
        "प्रगति नोट्स, फोटो, दरारें, बाकी काम और PDF रिपोर्ट। कोई लॉगिन नहीं, कोई क्लाउड नहीं।",
    "site_pdf_report" to "साइट PDF रिपोर्ट",
    "site_pdf_note" to "हर साइट की एक PDF: एलिमेंट/मेंबर, टेस्टिंग, प्रगति नोट्स, " +
        "कंप्रेस फोटो, दरारें और क्यूब रिज़ल्ट।",
    "prepared_by" to "तैयार किया (लिखा नाम, सत्यापित नहीं)",
    "pdf_tools" to "PDF टूल्स",
    "quality" to "क्वालिटी",
    "high" to "हाई",
    "balanced" to "बैलेंस्ड",
    "small" to "छोटा साइज़",
    "open_pdf" to "PDF खोलें",
    "open" to "खोलें",
    "share" to "शेयर करें",
    "images_to_pdf" to "फोटो से PDF",
    "compress_images" to "फोटो कंप्रेस करें",
    "compress_pdf" to "PDF कंप्रेस करें",
    "pdf_tools_note" to "क्वालिटी से PDF में फोटो का साइज़ तय होता है। बैलेंस्ड में फोटो साइट रिकॉर्ड के लिए साफ रहता है। " +
        "PDF कंप्रेस करने पर पेज फोटो बन जाते हैं, इसलिए टेक्स्ट चुन नहीं पाएंगे।",
    "generating" to "बन रहा है, कृपया प्रतीक्षा करें...",
    "no_viewer" to "यह फाइल खोलने वाला ऐप नहीं मिला। शेयर का उपयोग करें।",
    "failed_try_again" to "फाइल नहीं बन सकी। कृपया फिर कोशिश करें।",
    "site_photo_check" to "साइट फोटो चेक",
    "site_photo_check_sub" to "तुरंत: तारीख और नोट के साथ साइट फोटो लें या जोड़ें",
    "site_health" to "साइट हेल्थ",
    "functions" to "फंक्शन",
    "functions_sub" to "दरार, क्यूब टेस्टिंग, बाकी काम और रिपोर्ट",
    "calculator" to "कैलकुलेटर",
    "calculator_sub" to "कंक्रीट वॉल्यूम, स्टील वजन और यूनिट बदलना",
    "other_tools" to "कैलकुलेटर / अन्य टूल्स",
    "photo" to "फोटो",
    "photo_sub" to "साइट फोटो और दरार फोटो रिकॉर्ड",
    "add_site_sub" to "नई साइट बनाएँ। आप कई साइट्स रख सकते हैं।",
    "learn_sub2" to "ट्रेंडिंग विषय और व्यावहारिक साइट लर्निंग",
    "open_learn" to "सीखें खोलें",
    "search_articles" to "आर्टिकल खोजें (cube, crack, curing...)",
    "no_articles" to "कोई आर्टिकल नहीं मिला। दूसरा शब्द आज़माएँ।",
    "articles_online_note" to "आर्टिकल InSitEr ब्लॉग पर ऑनलाइन खुलते हैं। लिस्ट और खोज ऑफलाइन चलती है।",
    "building_block" to "बिल्डिंग / ब्लॉक (जैसे Main Building)",
    "floor" to "फ्लोर (जैसे Ground)",
    "building_floor_not_set" to "बिल्डिंग / फ्लोर नहीं लिखा",
    "hierarchy_note" to "साइट > बिल्डिंग / फ्लोर > एलिमेंट / मेंबर",
    "cannot_undo" to "यह वापस नहीं होगा।",
    "nothing_due" to "कुछ बाकी नहीं है। पोर, दरार दोबारा जाँच या रिमाइंडर जोड़ें।",
    "due_note" to "क्यूब टेस्ट, दरार दोबारा जाँच और आपके रिमाइंडर। रिज़ल्ट डालने के लिए क्यूब टेस्ट खोलें।",
    "mark_done" to "हो गया लिखें",
    "close_photo" to "पास की फोटो",
    "wide_photo" to "दूर की फोटो",
    "measured_width" to "नापी चौड़ाई",
    "not_measured" to "नापी नहीं",
    "repeat_check" to "दोबारा जाँच",
    "engineer_remark" to "इंजीनियर की टिप्पणी",
    "history_timeline" to "पुराना रिकॉर्ड",
    "add_update" to "अपडेट जोड़ें",
    "no_updates" to "अभी कोई अपडेट नहीं है।",
    "add_cube" to "क्यूब जोड़ें",
    "incomplete_cubes" to "अधूरा है - कुछ क्यूब टेस्ट नहीं हुए (3 चाहिए)।",
    "needs_review" to "इंजीनियर जाँच जरूरी",
    "average_tested" to "टेस्ट हुए क्यूब का औसत",
    "invalid_mpa" to "0 से ऊपर सही रिज़ल्ट डालें MPa में (अधिकतम 200)।",
    "demo_note" to "स्पष्ट लिखा डेमो साइट जुड़ेगा। बाद में हटा सकते हैं।",
    "import_replace_note" to "फोन का मौजूदा डेटा बैकअप से बदल जाएगा। गलत बैकअप से मौजूदा डेटा नहीं बदलेगा।",
    "serious_signs" to "गंभीर संकेत सूची",
    "casting_date" to "कास्टिंग तारीख",
    "members_label" to "मेंबर",
    "grade_label" to "ग्रेड",
    "cast_label" to "कास्ट",
    "planned_label" to "तय तारीख",
    "enter_cube_note" to "हर क्यूब का रिज़ल्ट MPa में डालें। औसत सिर्फ टेस्ट हुए क्यूब का होगा।"
)
