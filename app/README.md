# InSitEr Android App

Kotlin + Jetpack Compose + Room. Local only: no login, no cloud, no Firebase.
Package `com.insiter.app`, minSdk 24, targetSdk 35.
Brand colours only: navy, blue, orange. Exact final square logo in the app
and launcher icon.

Terminology: the user-facing word is **Site** everywhere (Add Site, My Sites,
Sites tab, Site Photo, Rename Site, multiple sites). Hierarchy inside a site:
**Site > Building / Floor > Element / Member**. Internal Room entity/table
names still say `Building`/`buildings` so existing data and backups keep
working; backup files now write `sites`/`siteId` and import still accepts old
`buildings`/`buildingId` backups.

## Open and build

1. Open this folder (`insiter/app`) in Android Studio.
2. If `gradle/wrapper/gradle-wrapper.jar` is missing (GitHub connector cannot push binary), restore it first: `base64 -d gradle/wrapper/gradle-wrapper.jar.b64 > gradle/wrapper/gradle-wrapper.jar` (Windows: certutil -decode). Android Studio can also regenerate the wrapper.
3. Let Gradle sync (first sync downloads dependencies; complete wrapper included: gradlew, gradlew.bat, gradle-wrapper.jar, Gradle 8.7).
4. Run on a phone/emulator, or Build > Build APK(s).

Versions (known-compatible set): AGP 8.5.2, Kotlin 2.0.20, KSP 2.0.20-1.0.25,
Compose BOM 2024.09.00, Room 2.6.1. JDK 17. No image/PDF library is used;
only Android Bitmap, PdfDocument and PdfRenderer.

Note: this code was written without an Android SDK available, so it has not
been compiled yet. First Android Studio sync/build is the real compile check.

## Home

- Header with final logo, big orange **Site Photo Check** fast-access card,
  compact Site Health card (first site, record counts only, no safety claim).
- Fast-access carousel (HorizontalPager, dots, no auto-scroll):
  1. Add Site, 2. Functions (crack / testing / due / reports),
  3. Calculator / Other Tools, 4. Learn, 5. Photo (site / crack photo).
- Only four tiles below: My Sites, Site Photo, Crack Photo, Due Today.
  No duplicate Add Site tile.
- Calculator: concrete volume (with dry-volume estimate), steel weight
  (d x d / 162 x length x quantity), unit conversion. Estimate only.
- Learn: the 6 published blog articles (Cube, Rebound, UPV, Crack, Curing,
  App) hardcoded with topic, title, keywords and live URL. List and search
  work offline; opening an article uses the browser (online only).

## What the app does

- Bottom navigation: Home / Sites / Due / Reports, plus Settings.
- Sites: add many sites, rename/edit a site from the list or site page.
- Inside a site: Elements/Members grouped by Building/Floor, Testing
  (concrete pours and cube tests), Progress Notes, Site Photos, Crack Records.
- Site photo records: photo picker or camera, date + note. Photos are saved
  compressed (max 1920 px, JPEG 82, EXIF rotation applied); thumbnails are
  decoded sampled (max 1024 px), so the app stays light and fast offline.
- Crack records: close + wide photo, serious-signs checklist, optional
  measured width, repeat-check date, engineer remark, history timeline.
- Concrete pours: grade, casting date, elements; auto-creates 7-day and
  28-day samples with 3 cube specimens each; specimen-wise MPa results,
  average of tested only, incomplete flag, low average flagged
  "Needs engineer review". The app never declares pass/fail or safe/unsafe.
- Due list: cube tests, crack re-checks, user reminders; mark done.
- Reports: one PDF per site with elements/members, testing, progress notes
  and compressed photos embedded. Quality choice High (2400 px, JPEG 90),
  Balanced (1600 px, JPEG 80), Small (1024 px, JPEG 65). Open PDF in the
  phone's PDF viewer, or Share.
- PDF tools: Images to PDF (select many images), Compress Images (one JPG,
  or a ZIP for many), Compress PDF (pages rendered smaller and re-encoded;
  pages become images, so text is not selectable). Same quality choice.
- Settings: Language Hindi/English and Theme Dark/Light/System, both saved
  in SharedPreferences and applied immediately to navigation, home,
  settings and headings. Backup export/import, storage size, Learn, in-app
  Privacy Policy and Terms text with full blog page links, demo data,
  About with version.
- Storage limits: app cache kept within 50 MB; generated PDFs/compressed
  files keep the newest 30 within 100 MB (they can be regenerated).
  Site data and photos are never auto-deleted.
- Database version 2 (migration from v1 adds progress notes and member
  building/block; existing data is untouched).
- Demo data: Settings > Load Demo Data adds a clearly labelled demo site.

## Not yet

Rebound hammer / UPV reading records, IS code references, nearby engineers,
login/cloud sync, notifications scheduling.

## Structure

- `app/src/main/java/com/insiter/app/MainActivity.kt` - entry, theme resolution
- `.../data/Data.kt` - Room entities, DAO, database, migration
- `.../data/AppViewModel.kt` - state flows, settings, mutations, demo data
- `.../domain/Logic.kt` - pure logic (cube average, health, calculator)
- `.../ui/App.kt` - all screens (home carousel, learn, calculator, sites,
  reports/PDF tools, settings/legal, site detail, forms)
- `.../ui/Theme.kt` - navy/blue/orange light and dark schemes
- `.../util/Utils.kt` - dates, compressed photos, PDF report/tools, backup,
  cache limits, sharing/opening files
- `.../util/AppSettings.kt` - language/theme persistence, English/Hindi strings
- `.../util/LearnArticles.kt` - 6 published blog articles (offline list)
- `app/src/test/java/com/insiter/app/LogicTest.kt` - unit tests for Logic

Run unit tests with `./gradlew testDebugUnitTest` (after wrapper creation).

## Pre-APK fixes (28 Dec 2026)

Backup import validates in staging and replaces data in one transaction (invalid backup leaves current data intact); pour creation and member deletion are transactional with orphan guard; photo/PDF/backup writes are atomic with unique filenames; due/planned dates use local calendar; cube MPa must be positive with tested date, 3-specimen completeness and age-aware (7 vs 28 day) review flag; Hindi main screens, system Back handler.

## Update — 28 Dec 2026
- Home banner slider (3 slides, swipe/dots, no auto-rotate); site dashboard with Notes & Tasks and Site Images (crop + compress).
- Feed loads automatically from the blog with scroll pagination, recent first, pin up to 3 articles, full article in-app.
- Clear Back button on every feature page; back goes one step at a time to the site dashboard.
- Delete confirmation ("Are you sure you want to delete this?") on every delete; Recycle Bin in Settings with count, Restore, Delete permanently, Clear / Delete All.
- Note: Recycle Bin will be automatically cleared every 30 days. All data is local device storage.
- Dashboard clean (no duplicate Edit/Location buttons, no highlighted Record Status — only a small factual count line: Crack photos · Reports · Notes): Crack History full date-wise list, Report PDFs history list (date/time + site, download/open again, delete/Clear All to Recycle Bin with restore), Site Photo / Update screen (camera/gallery, crop/compress, back to dashboard), Plan / Photos full list with + Add Plan / Photo (photo + text, crop/compress, preview, delete to Bin), Location in one place (area/city, Google Maps; location changes from Edit Site).
- My Sites card: three-dot (⋮) menu with Edit Site (name/city/type/location), Open in Google Maps and Delete (confirmation, Recycle Bin); no separate Open/Relocate buttons on the card or dashboard Location tile — location changes from Edit Site. Small crack-photos count on the card.
- Feed cards: three-dot (⋮) menu with Pin/Unpin (max 3 pin, pinned on top; 4th pin asks to unpin one first) and Hide/Unhide (hidden posts stay local, bring back from the Hidden button). Terms and Conditions, Privacy Policy and About InSitEr blog posts are filtered out of Feed and Latest Blog for every user (URL slug + title, website + app + /api/feed); they stay inside Settings/About.
- Reload stays on the same page (website hash route `#/site/<id>`, `#/article/<url>`, `#/is/<index>` + saved route; app saved state for tab/site/article/IS code). Bottom navigation Home / Sites / Feed / IS Codes refreshes that page on every click, including repeat clicks (Feed/Home re-fetch the latest blog posts). Any open ⋮ menu/popup closes on outside/side click; with a menu open, the first card click only closes the menu (dashboard/article does not open), the next click opens it; going back to a list always shows menus closed. (Local, pending deploy approval.)
- Dashboard: Notes & Tasks subtitle is "Notes and tasks"; Location Open in Google Maps button is small; all dashboard tiles equal height; No Edit Site button on the dashboard top card — Edit Site is only in the My Sites card ⋮ menu; site photo shows big at the top of the dashboard. Every photo add (site, crack, site photo update, plan, scanner) asks Camera or Gallery on phone, gallery directly on desktop (app: Camera/Gallery dialog). Crack History opens a new page (not popup) with full image + date + remark list, Generate Report PDF button and generated PDF list on the same page, Back to dashboard; there is no separate Generate Report PDF tile. Crack photo form: photo, then Remark (no "optional", no star), then Save. Site Photo Update tile opens Camera/Gallery choice directly. (Local, pending deploy approval.)
- Professional header: Home par logo + InSitEr; har inner page par back arrow icon + page title (Dashboard / Crack History / Add Plan / Notes & Tasks etc), inner page par logo nahi, neeche duplicate My Sites/Back button nahi. Dashboard top card par Edit Site nahi (sirf My Sites card ⋮ menu me), Notes & Tasks section me Back button nahi. Safe area: Android status bar/navigation bar transparent, header status bar ke neeche aur bottom nav navigation bar ke upar safe inset me, koi overlap nahi; website phone browser me safe-area-inset top/bottom/left/right, viewport-fit=cover. (Local, pending deploy approval.)

Dashboard: 4 cards only (Add Crack Photo, Crack History, Add Plan, Notes & Tasks); report inside Crack History; plan image/PDF + text. Local, deploy pending owner approval.
- Header final: main bottom-tab pages (Home/Sites/Feed/IS Codes) par back button NAHI, header me sirf page naam (Home par logo); inner pages (Dashboard/Crack History/Add Plan/article/IS detail/Calculator/Scanner/Settings) par back arrow + title. Toast: delete/pin/hide/save har action par professional plain-text toast, koi emoji/check nahi, halka chhota message. (Local, pending deploy approval.)

## 28 Dec 2026 final fixes (app + website synced)
- Home **Add Crack Photo / Site Photo Check** opens Camera/Gallery directly (no Add Site popup); choose the site in the form, remark appears after the photo.
- Bottom tab double-tap refreshes with a top refresh bar only — content never blanks, no "Refreshed" toast. Feed is cached on device and updates in the background.
- No repeated body headings (Sites/Feed/IS Codes heading is in the header only); Settings gear icon is visible in the header.
- Dashboard is only 4 cards (Add Crack Photo, Crack History, Add Plan with + inside the card, Notes & Tasks) — old Elements/Testing clutter removed, card text fully visible.
- Feed article and IS detail back arrow is in the header. IS PDFs open **inside the app** (page scroll, table-of-contents page jump) and inside the website.
- Feed pin maximum 3; pin toast follows the selected language (English in English mode).
