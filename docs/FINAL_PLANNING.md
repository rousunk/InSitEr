# InSitEr — Final Planning (V1)

**Status:** Final planning for V1. Owner-approved direction, 28 Dec 2026.
**Product in one line:** InSitEr is a simple, light, fast, offline Android app to keep site-wise and member-wise photos, crack records, concrete pour/cube test records, due reminders, remarks, and PDF reports in one place.
**Naming rule (owner correction):** the top user-facing word is **Site** — Add Site, My Sites, Sites (bottom nav), Site Photo, Site Detail, Rename Site. "Building" is used only for the level inside a site (Building/Floor). **Hierarchy everywhere: Site > Building/Floor > Element/Member.** A Site contains Buildings/Floors (e.g. Main Building · Ground Floor); each Building/Floor contains Elements/Members (column, beam, slab, wall, room). Photos, cracks, pours, due items and remarks attach at the right level and roll up to the Site Health Score.
- **Home (less clutter):** top Site Health area is a sliding fast-access carousel with 5 slides — **Add Site** (with Site Health Score + My Sites) / **Functions** (Crack Photo, Pour & Cube, Due, PDF Report) / **Calculator & Other** / **Learn** (search articles) / **Photo** (Site Photo, Crack Photo, Photos to PDF) — with dots, swipe or tap. Below it one orange **Site Photo Check** big card (fast access: take today's site photo, compare with last time), then Due Today preview. No duplicate Add/My tiles, no extra tile grid.
- **Learn articles:** blog articles from insiterapp.blogspot.com listed topic-wise in the app/website, searchable by title and keywords, with topic chips (All, Cube, Rebound, UPV, Crack, Curing, InSitEr App) and 6 article cards. Article metadata (title, topic, keywords) is bundled for fast offline search; reading an article opens the blog and needs internet.
- **Brand:** navy/blue/orange only, exact final logo everywhere (never recoloured, no extra decorative colours), professional modern layout. Status keeps text labels Complete/Pending/Overdue.
**Platform:** Android mobile only. Native Kotlin. No iOS app in V1 (iOS users use the blog/website).
**Cost rule:** Economic and simple. No paid backend, no cloud bill, no login system in V1.

---

## 1. Non-negotiable rules

- InSitEr records evidence. It does **not** declare any building or member finally "safe" or "unsafe".
- The **Health Score** label is kept because the owner wants a word common people understand easily. But it shows only **Complete / Pending / Overdue counts + total record count**. No percentage, no marks out of 100, no green "Safe" tick.
- Health Score is **not a safety certificate**. Final decision is always by a qualified engineer after inspection and proper testing where needed.
- No login, no OTP, no account, no Firebase, no cloud sync in V1.
- All records stay on the phone: local Room database + app-private photo storage.
- Nearby-engineer search/marketplace: **ignored** (not in V1, not promised).
- No APK is to be built or shared until the owner says so (see `DEVELOPER_HANDOVER.md`).
- Same final logo everywhere: `logo/InSitEr Logo Final Square.png`. No different-colour versions.

## 2. Who uses it

One app, one simple structure, different depth of use. No separate modes, no role lock in V1.

| User | Main job | First thing they use |
|---|---|---|
| Site / building / room owner | Site photos, crack photos, due checks, learn warning signs | Home carousel + Site Photo Check |
| School / institution caretaker | Block/room-wise photo record, repeat crack checks | My Sites, Crack Photo, Due |
| Contractor / supervisor | Pour record, cube samples, test due dates | Due, Add Site, site record |
| Site / structural engineer | Member-wise records, crack history, remarks, PDF report | Sites → Member → Reports |
| Auditor / tester | Old records, pending items, cube results, chronology | Site detail, Due, PDF |

## 3. V1 scope

### In V1 (core)

1. Site record (Add Site / edit / **Rename Site** / delete with warning).
2. Building/Floor record inside a site (e.g. Main Building · Ground Floor; add/edit/rename/delete with warning).
3. Element/Member / room / location record inside a Building/Floor (column, beam, slab, wall, staircase, foundation, room, block, other).
4. Site photo record with date and note; stored copy compressed (gallery original untouched).
5. Crack photo record: close photo + wide location photo, simple observation checklist, repeat reminder, remark history.
6. Concrete pour → batch/sample → specimens (cube) record with results.
7. Due screen: cube test due dates, crack repeat dates, user reminders; local notification.
8. Remark history on crack/element/building-floor/site (new remark added, old remarks never overwritten silently).
9. Health Score card per site (rolled up from building/floor and element checks): Complete / Pending / Overdue + record count.
10. PDF report, site-wise (grouped Building/Floor > Element/Member), generated on phone: **Open PDF** (read generated/past PDFs), Save PDF, share via Android share sheet. **Photos to PDF:** select site/member photos or gallery images, set order, make A4 PDF. **PDF image quality** compression choice: Small file / Balanced (default) / High quality.
11. Local backup (export) and restore (import) — database + photos together.
12. Settings: **Language Hindi (हिन्दी) / English**, **Theme Dark / Light / System** (default System), reminder time, PDF & Photos, Storage & Cache (cache limit + clear cache), backup/restore entry, **Terms and Conditions, Privacy Policy, About**, blog link.
13. Learn articles: searchable topic-wise article list (title/keywords, topic chips, 6 cards) opening insiterapp.blogspot.com articles; Home carousel Learn slide opens it.
14. Calculator & Other: cube strength, concrete volume, unit conversion (verified formulas, units shown).
15. Home carousel + orange Site Photo Check big card (less clutter, no duplicate tiles).
16. Light, fast, offline: no heavy SDKs, thumbnail lists, compressed photos, bounded cache (Section 5.12).

### Next phase (after V1 is stable and owner approves)

- Rebound hammer test record (readings, average, range; no direct strength conversion).
- UPV test record (path length, transit time, velocity; cautious wording with source).
- IS code / reference section (official/authorised links only, no copied code PDFs).
- More site calculators (basic cube strength / concrete volume / unit conversion are in V1).
- Site progress record (dated progress photos/notes per site).
- Crack before/after slider, photo annotation, CSV/Excel export. (Hindi interface is in V1 — see Settings.)

### Not planned / ignored

- Nearby engineer, marketplace, booking, payments.
- Login, cloud sync, team sharing, web dashboard (only if a real need comes later; then re-plan, do not bolt on).
- AI crack detection or photo-based safety judgement.
- iOS app (website/blog serves iOS users for now).

## 4. Navigation and the 11 screens

Bottom navigation (4 tabs, always visible on main screens):

**Home | Sites | Due | Reports**

Learn is a Home carousel slide + searchable article list, not a bottom tab. Settings opens from the gear icon on Home. Add/edit forms open as sheets/dialogs inside their screen — they are not separate navigation destinations. Total: **11 screens**.

| # | Screen | What it does |
|---|---|---|
| 1 | **Home** | Logo + InSitEr name, gear (Settings). Sliding carousel: **Add Site** (Site Health Score) / **Functions** / **Calculator & Other** / **Learn** / **Photo**, dots; orange **Site Photo Check** big card; Due Today preview. No duplicate tiles. |
| 2 | **Sites (My Sites)** | List of sites with cover photo, name, type, Health Score mini-line (Complete/Pending/Overdue). Search by site name/place. Add Site button. Card menu: Rename Site / Edit / Delete. Empty state guides first site. |
| 3 | **Site Detail** | Site info, Health Score card, breadcrumb Site > Building/Floor > Element/Member, Buildings/Floors list, sections: Elements, Photos, Cracks, Pours & Cubes, Remarks. Pencil = Rename Site. Buttons: Add Building/Floor, Add Element, Site Photo, Crack Photo, Add Pour, Make PDF. |
| 4 | **Element/Member Detail** | One element/member inside its Building/Floor: info, photo timeline, crack records, linked pours, remark history. Add photo / crack / remark from here. |
| 5 | **Photo / Crack Record** | Add and view: site photo (simple) or crack record (close + wide photo, checklist, repeat date, remarks). Crack view shows dated history of the same crack location. |
| 6 | **Pour & Cube** | Add pour (date, grade, members covered), add sample set, add specimens, enter results when tested. Shows due dates and result average. |
| 7 | **Due** | All pending work in one list: Overdue first, then Today, then Upcoming. Cube tests, crack repeat photos, user reminders. Mark done / reschedule. |
| 8 | **Reports** | Pick site → choose sections (Full / Photos / Tests / Photos to PDF) → PDF image quality → preview → generate PDF → **Open PDF / Save PDF / Share**. List of past generated PDFs; tap any PDF to open it. |
| 9 | **Learn Articles** | Searchable topic-wise article list: search title/keywords, topic chips, 6 article cards; tap opens the insiterapp.blogspot.com article. Search works offline from bundled metadata; reading needs internet. |
| 10 | **Settings** | Language Hindi/English, Theme Dark/Light/System, reminder time, PDF & Photos (quality), Storage & Cache (cache limit, clear cache), backup export, restore import, storage used, Terms and Conditions, Privacy Policy, About, blog link, app version. |

### Home layout (final, less clutter)

- Top Site Health area = sliding carousel, 5 slides: **Add Site** (Site Health Score + My Sites) / **Functions** / **Calculator & Other** / **Learn** / **Photo**, with dots; swipe or tap dot.
- One orange **Site Photo Check** big card below the carousel (fast access).
- Due Today preview below (real counts only; if nothing due: "No test due today.")
- No duplicate Add/My tiles and no extra tile grid.

Rules:

- One action, one primary place. No duplicate Add/My tiles. Brand colours navy/blue/orange only, exact final logo.
- No fake numbers anywhere. Every count comes from the user's real records.
- Large tiles, big text, icon + words together. A room owner or school caretaker should understand Home without training.
- Plain words only, in **Hindi (हिन्दी) and English** (Settings → Language; saved choice, applies at once). Default English. User-entered names/notes are never auto-translated; blog/Learn stays English only.

## 5. Main flows

### 5.1 First use

1. App opens directly to Home. No login, no OTP, no profile.
2. Empty Home/Sites state: "Add your first site" button.
3. Disclaimer line visible in Settings/About and on PDF: record tool only, engineer decides finally.

### 5.2 Add Site / Rename Site

1. Home carousel **Add Site** slide (or Sites → Add Site).
2. Only **Site name is compulsory**. Type (Home/Room, School, Commercial, Industrial, Site under construction, Other), area/address, owner/organisation, year built, floors, cover photo — all optional.
3. Save Site → Site Detail opens → Add Building/Floor → Add Element/Member inside it.
4. **Rename site:** My Sites card menu → Rename Site, or Site Detail pencil → edit Site name (same form) → Save Site. All members, photos, cracks, pours, due items and remarks stay linked to the same site; new reports/PDFs use the new name, old generated PDFs keep the name they were made with.

### 5.3 Add Building/Floor, then Element/Member

1. Site Detail → Add Building/Floor (name e.g. Main Building · Ground Floor; rename/edit same form).
2. Building/Floor → Add Element/Member.
3. Type: Column, Beam, Slab, Wall, Staircase, Foundation, Room, Block, Other.
4. Name/identity compulsory (e.g. C-12, Beam B-4, Classroom 6, North Wall). Location note, size, grade if known, photo — optional (floor comes from its Building/Floor).
5. Save → element appears under its Building/Floor, breadcrumb Site > Building/Floor > Element/Member shown on detail.

### 5.4 Site photo

1. Home orange **Site Photo Check** card (or carousel Photo slide → Site Photo) → select site (building/floor and element optional) → camera or gallery → date auto (editable for old photos) → short note → save.
2. Photo is compressed and copied into app-private storage (Section 5.12). Gallery original is never changed and never depended on.

### 5.5 Crack photo

1. Home carousel Functions/Photo → **Crack Photo** → select site > building/floor > element/member or wall location.
2. Guided capture: **one close photo** of the crack + **one wide photo** showing where it is. Prompt to keep a coin/ruler/scale in the close photo if possible.
3. Simple checklist (observation only, "Not sure" always allowed):
   - Where: wall / beam / column / slab / staircase / other
   - Direction: vertical / horizontal / diagonal / map-like / not sure
   - Width: hairline / thin / wide / not sure; measured width in mm optional (manual entry only)
   - Length increasing? Yes / No / Not sure
   - Water leakage or dampness? Yes / No
   - Rust stain, concrete falling, exposed steel? Yes / No
   - Door/window jamming or floor slope? Yes / No / Not sure
4. Set repeat-photo reminder (suggested 30 days, editable).
5. Save → crack appears in member/site crack history with date.
6. If serious signs are selected (rust/exposed steel, concrete falling, increasing crack, jamming/slope): show plain prompt — "These signs need inspection by a qualified engineer. This app cannot decide safety from a photo." No red "Unsafe" verdict, no green "Safe".

### 5.6 Pour and cube

See logic in Section 7. Flow: Site → Add Pour → date, grade, quantity (optional), members covered → Add Sample (sample ID, casting date/time, number of specimens) → app creates 7-day and 28-day due items → on test day, Due → open sample → enter specimen results → average shown → remark.

### 5.7 Due

1. Due tab lists Overdue → Today → Upcoming, each row: what, which site/member, due date.
2. Tap a cube item → goes to that sample to enter results. Tap a crack item → goes to add repeat photo. Tap a reminder → mark done or reschedule.
3. Marking done must connect to the real entry (result/photo) where possible, not just hide the row.
4. Local notification on due date at the time set in Settings. Notification permission asked politely, app works fully if denied (Due tab still shows everything).

### 5.8 Remark history

- Remarks can be added on site, member, crack record, and pour/sample.
- Each remark: text, date-time auto, optional name/designation of who wrote it.
- History is append-only in normal use: adding a new remark never edits the old one. This keeps an honest audit trail for engineer/auditor.

### 5.9 PDF report, Open PDF, Photos to PDF (site-wise)

1. Reports tab (or Site Detail → Make PDF) → select site.
2. Choose sections: site details, members, photos, crack history, pour/cube results, due/pending items, remarks. Or **Photos to PDF:** select site/member photos or gallery images, set order, optional date/note caption per photo, one photo per A4 page (grid only if user chooses it later).
3. Enter prepared-by name/designation (optional), engineer remark space.
4. Choose **PDF image quality** (compression for photos inside the PDF): Small file / Balanced (default) / High quality. Show the choice before generating; remember last choice in Settings → PDF & Photos.
5. Generate PDF on phone (offline) → **Open PDF** to read it (in-app viewer or system PDF viewer via file provider), **Save PDF** to a user-chosen place, or Share via Android share sheet (WhatsApp, email, Drive, etc.).
6. Past generated PDFs are listed in Reports; tapping one opens it. Deleting a listed PDF deletes only that file, never site records.
7. PDF must contain: logo, site name, report date, Health Score counts (Complete/Pending/Overdue, no percentage), dated photos with captions, cube table with units, pending items, remark history, and the disclaimer (Section 9).
8. File name clean, e.g. `InSitEr Report - School Block A - 2026-12-28.pdf`.

### 5.10 Backup / restore

- Settings → Backup: one export file containing database records + photo files. User saves/shares it where they want (Drive, WhatsApp to self, computer).
- Settings → Restore: pick backup file → confirm (warns current data will be replaced) → restore.
- App reminds user to take backup, because V1 has no cloud: phone loss/uninstall without backup = data loss. Say this plainly in Settings.

### 5.11 Settings: Language, Theme, Terms / Privacy / About

- **Language:** Hindi (हिन्दी) / English. Full app UI strings in both; choice saved on phone and applied at once without losing entered data. Numbers, dates and units stay clear in both. User-entered text is shown as typed. Blog/Learn articles stay English only.
- **Theme:** Dark / Light / System (default System). Choice saved, applies at once. Same final logo and navy/blue/orange identity in both themes; status always has a text label, never colour only.
- **Terms and Conditions** and **Privacy Policy:** Settings rows opening the blog pages (https://insiterapp.blogspot.com/p/terms-and-conditions.html and https://insiterapp.blogspot.com/p/privacy-policy.html). Needs internet; offline shows a plain "needs internet" message and never blocks records.
- **About InSitEr:** in-app screen (logo, version, what the app does, disclaimer, blog link, contact info.insiter@gmail.com). Works offline.
- Settings also holds: profile/prepared-by defaults, due reminder time, PDF & Photos quality, Storage & Cache, backup/restore.

### 5.12 Light, fast, offline, image compression, cache limit

- **Offline:** every core flow works in aeroplane mode — sites, members, photos, cracks, pours/cubes, due, Health Score, PDF generate/open, Photos to PDF, backup/restore, Settings, About. Only Learn/blog and Privacy/Terms web pages need internet.
- **Light/fast:** no Firebase/analytics/ads/heavy SDKs; lists show thumbnails only (decode sampled, never full-size in a list); lazy lists; no work on the main thread for compression/PDF; keep dependencies minimal (Section 11).
- **Image compression on save:** stored copy is resized/re-encoded (default Balanced: max edge about 1920 px, JPEG quality about 82; Small: about 1280 px / 70; High: about 2560 px / 90 — exact values tunable in code, behaviour fixed). Gallery original is untouched. Crack photos must stay readable at Balanced; user can choose High in Settings → PDF & Photos. Same quality presets drive PDF image compression.
- **Cache limit:** Settings → Storage & Cache shows storage used, cache used, cache limit choice 100 / 200 / 500 MB (default 200 MB) and Clear cache. Cache holds only disposable thumbnails/temp previews; oldest items are trimmed automatically past the limit. Clearing cache never deletes sites, records, stored photos, generated PDFs or backups.
- Storage used (records + photos + PDFs + cache, shown separately) is visible in Settings so a low-storage phone is never surprised.

## 6. Health Score — exact meaning

Label on screen: **Health Score**. Below it, always these four numbers for that site:

- **Complete:** scheduled checks finished (cube results entered, repeat crack photos taken, reminders marked done).
- **Pending:** scheduled checks due today or in future, not yet done.
- **Overdue:** scheduled checks whose date has passed and are not done.
- **Records:** total records saved for the site (photos + crack records + pours + samples + remarks).

Fixed line under the card: *"This shows record and due status only. It is not a safety certificate. Final decision is by a qualified engineer."*

Never show: percentage, marks/100, star rating, "Safe", "Passed", "Certified" from app calculation.

## 7. Cube logic (pour → batch/sample → specimens)

Structure (important, do not flatten):

- **Pour:** one concreting event in a site. Date, concrete grade (e.g. M20, M25), quantity optional, members/elements covered (one pour can cover several members), contractor/supplier note optional, remark.
- **Sample (batch sample set):** taken from a pour. Sample ID (user's own, e.g. S-01), casting date/time, lab name optional, curing note optional.
- **Specimens:** individual cubes in that sample. Specimen ID/label, size (default 150 mm, editable), test age planned (default 7-day and 28-day sets, editable), test date, result.

Result entry, two honest ways:

1. Enter failure load (kN) → app calculates strength = load ÷ loaded area, shown in N/mm² (MPa), inputs visible.
2. Or enter strength directly in N/mm² from lab report.

Rules:

- Individual specimen results are always stored and shown. Average is calculated per sample per test age; average never replaces individual values.
- Due items auto-created from casting date: 7-day and 28-day (both editable; user can add another age).
- Age at test auto-calculated from casting and test dates.
- If average is below the entered grade value, show only: *"Below entered grade — engineer review needed."* Do **not** show final Pass/Fail acceptance: proper acceptance depends on sampling and code criteria which V1 does not implement, and the app must not issue a false certificate.
- Lab report photo/PDF attachment optional per sample.
- Units shown everywhere: N/mm², mm, kN, days.

## 8. Crack logic

- One crack record = one observation of one crack location on one date (close + wide photo, checklist, note).
- Repeat observation of the same crack = new dated record linked to the same member/location, so history reads as a timeline: first seen → repeat photos → remarks.
- Width is manual observation only (category + optional measured mm). App does not measure crack width from photo.
- Serious-sign checklist answers trigger the engineer-inspection prompt (5.5) and the item stays visible in site detail until a remark records engineer review. The app itself never closes it as "safe".
- Repeat reminder date feeds Due screen and Health Score Pending/Overdue counts.

## 9. Disclaimer (use word-for-word in app, PDF, blog, Play listing)

> InSitEr is a record and reminder tool. Photos, checklists, and Health Score counts in this app are not a structural safety certificate and do not prove that a building is safe or unsafe. Final assessment must be done by a qualified engineer after inspection and proper testing where required.

## 10. Data model (Room, local only)

Every entity: stable `id`, `createdAt`, `updatedAt`. Dates stored unambiguously, displayed in Indian format (28 Dec 2026). Photos stored as files in app-private storage; database stores file path, never photo BLOB.

| Entity | Key fields |
|---|---|
| Site | name (required; Rename Site edits this), type, area/address, owner/organisation, yearBuilt, coverPhotoPath, notes |
| BuildingFloor | siteId, name (required, e.g. Main Building · Ground Floor), levelNote, notes |
| Member (Element) | buildingFloorId, type, name/identity (required), locationNote, sizeNote, gradeIfKnown, photoPath, notes |
| PhotoRecord | siteId, buildingFloorId (optional), memberId (optional), kind (site/member/other), filePath (compressed copy), capturedAt, note |
| CrackRecord | siteId, buildingFloorId, memberId, observedAt, closePhotoPath, widePhotoPath, locationType, direction, widthCategory, measuredWidthMm, increasing, leakage, rustOrSpalling, jammingOrSlope, note, repeatDate, engineerReviewPromptShown |
| Pour | buildingId, pourDate, grade, quantityM3, supplier/contractor note, notes; memberIds covered (link table) |
| CubeSample | pourId, sampleIdLabel, castingDateTime, labName, curingNote, attachmentPath |
| CubeSpecimen | sampleId, specimenLabel, sizeMm, plannedAgeDays, testDate, failureLoadKn, strengthNmm2 (entered or calculated), remark |
| DueItem / Reminder | siteId, buildingFloorId (optional), memberId (optional), relatedType + relatedId (sample/crack/manual), title, dueDate, status (pending/done), doneAt |
| Remark | siteId/buildingFloorId/memberId/crackId/sampleId (one target), text, authorName, authorDesignation, createdAt |
| ReportRecord | siteId, sectionsChosen (incl. Photos to PDF), preparedBy, designation, engineerRemark, imageQuality (small/balanced/high), generatedAt, pdfPath |
| Settings | language (en/hi), theme (dark/light/system), reminderTime, pdfImageQuality, cacheLimitMb (100/200/500), lastBackupAt, preparedBy defaults |

Data rules:

- Delete site/member: confirm dialog naming how many linked records/photos will also be deleted. No silent cascade surprise.
- Backup = records + photo files in one archive. Database-only backup is a bug.
- Calculated values (average, strength, age, counts) always show their inputs.
- Renaming a site or building/floor changes only its name; ids and all linked records are unchanged. Hierarchy is Site > Building/Floor > Element/Member in data, UI breadcrumbs, PDF grouping and search.
- No location/GPS collection in V1. No contacts, no account identifiers.

## 11. Technology (simple, economic, beginner-friendly)

- Kotlin, single Android app module, Jetpack Compose + Material 3.
- Room database. Manual dependency wiring (no heavy DI framework).
- Camera/gallery via Android system intents / photo picker — minimum permissions.
- Local notifications via WorkManager/AlarmManager as appropriate; handle Android 13+ notification permission.
- PDF via Android `PdfDocument` (no paid library); Open PDF via in-app viewer or system viewer with `FileProvider`; Photos to PDF from stored/gallery images with the chosen compression quality.
- Language: Android string resources for English + Hindi (हिन्दी); no runtime translation service. Theme: Compose Material 3 dark/light colour schemes from the navy/blue/orange tokens, System follows the phone.
- Images: sampled decoding + thumbnails for lists, compression on save, bounded LRU thumbnail/temp cache with user cache limit.
- Learn article metadata (title/topic/keywords for the 6 blog articles) bundled in app for offline search; tapping a card opens the blog article URL. Update metadata when new articles publish; no feed parsing needed in V1.
- No Firebase, no analytics SDK, no ads SDK in V1 — keep the app light and fast. Internet used only for Learn/blog and Privacy/Terms pages.

## 12. Build order

1. Project shell: theme (navy/blue/orange only, exact final logo), bottom navigation, Home carousel + orange Site Photo Check card, 11 screen placeholders.
2. Room database + entities + backup-safe file storage helper.
3. Sites list (My Sites) + Add/Edit/Rename Site + Site Detail.
4. Buildings/Floors + Elements/Members add/list/detail (hierarchy breadcrumbs).
5. Site photo (with compression) + crack record (capture, checklist, timeline, repeat date).
6. Pour → sample → specimens + result entry + calculations.
7. Due screen + reminders + notifications + Health Score counts.
8. Remark history.
9. PDF report generation + Open PDF + Photos to PDF + image quality + share.
10. Backup export / restore import.
11. Learn article search (bundled title/topic/keywords metadata, topic chips), Calculator & Other, Settings (Language Hindi/English, Theme Dark/Light/System, Storage & Cache limit), Terms/Privacy/About, disclaimer placement.
12. Testing pass (Section 13), polish, owner review. **APK only after owner approval.**

Each step: run on phone/emulator, screenshot-check every screen before showing owner.

## 13. Testing checklist

- Fresh install: empty states correct, no login wall, Home carousel slides/dots and orange Site Photo Check card work, no duplicate tiles.
- Hierarchy: create Site > Building/Floor > Element/Member, rename each level, records stay linked; PDF groups by Building/Floor > Element.
- Learn search: title/keyword search and topic chips filter the 6 article cards correctly; no-match state shows.
- Add site with name only; rename site (records/due/PDF name behaviour correct); add member; long names and mixed Hindi/English notes do not break layout.
- Language switch Hindi ⇄ English and Theme Dark/Light/System apply at once, survive restart, lose no entered data; every screen checked in Hindi and in Dark.
- Camera photo and gallery photo both save and survive app restart.
- Crack flow: close + wide, serious-sign prompt appears, repeat date lands in Due.
- Cube: casting date → 7/28 due dates correct; load→strength calculation checked by hand; average correct; below-grade wording correct, no Pass/Fail.
- Due: overdue/today/upcoming ordering; mark done via real result entry; notification fires; permission denied still works.
- Health Score counts change correctly after complete/pending/overdue events; no % anywhere.
- PDF: site-wise, photos not stretched, tables fit A4, disclaimer present, Open PDF reads generated + past PDFs, Photos to PDF order/captions correct, Small/Balanced/High file sizes differ as expected, share sheet works.
- Backup → uninstall/reinstall or clear data → restore → records + photos back.
- Offline: aeroplane mode — everything except Learn and Privacy/Terms web pages works (About works offline).
- Light/fast/storage: large photo compresses on save and stays readable (crack detail), lists scroll with thumbnails, cache trims at the set limit, Clear cache deletes no records/photos/PDFs, storage figures in Settings are correct.
- Delete site with linked records: warning count correct.
- Small/low-end Android phone + one recent Android version.
- Every screenshot viewed by the developer before sending to owner: right page, right data, no error/empty state, no debug text, no overlapping text.

## 14. Risks and controls

| Risk | Control |
|---|---|
| Owner treats Health Score as safety proof | Counts only, no %/100, fixed disclaimer line under card and in PDF |
| Photo overclaim ("app checked my building") | Called photo record/observation; serious signs → engineer prompt; no diagnosis wording |
| Cube result misread as Pass/Fail certificate | Individual + average shown; below-grade = review needed; no acceptance claim |
| Data loss (local only) | Backup/restore in V1, plain warning in Settings, last-backup date shown |
| Photo storage growth | Compression on save keeping crack readability, quality choice, cache limit + clear cache, storage used shown in Settings |
| App feels heavy/slow on low-end phone | No heavy SDKs, thumbnail lists, sampled decoding, offline PDF/compression off main thread; test on small/low-end phone |
| Scope creep delaying V1 | This document is the freeze; rebound/UPV records are next phase (basic calculators are V1) |
| Notification not firing (battery limits) | Due tab is source of truth; notification is a bonus; test on real phone |
| Blog/internet down | Learn fails gracefully; core records never blocked |
| Copyright (IS codes, images) | Official links only in next phase; blog images credited; no copied code text/PDF |
| Demo dishonesty | Say clearly what is built vs next phase; never demo future features as ready |

## 15. Civilathon demo (one story, 2–3 minutes)

Use one realistic example (school/home site), real-looking data prepared in advance.

1. **Problem:** records scattered — cube results in registers, crack photos lost in gallery, test dates missed.
2. **Home:** carousel Add Site / Functions / Calculator & Other / Learn / Photo, orange Site Photo Check card, Due preview.
3. **Owner flow:** open school site > Main Building · Ground Floor > Column C-12 → crack close + wide photo → simple checklist → repeat reminder set.
4. **Engineer flow:** member Column C-12 → pour → cube sample → 7/28-day due → result entered, average shown.
5. **Due + Health Score:** overdue item visible; Health Score shows Complete/Pending/Overdue + records — explain clearly: *"not a safety certificate, engineer decides."*
6. **Report:** generate site-wise PDF with photos, cube table, pending item, disclaimer; Open PDF, then share. Show Photos to PDF + quality choice if time.
7. **Learn:** search "cube" in Learn articles, filter by topic, open one blog article.
8. **Close:** "InSitEr organises evidence and reminds on time. It supports the engineer; it does not replace the engineer. Rebound/UPV records and IS-code references are the next phase; basic calculators and searchable Learn articles are in V1."

Never claim in demo: AI safety detection, app certifies safe, exact strength from photo, cloud/team features already available.

## 16. Next phase detail (plan later, do not build in V1)

1. **Rebound hammer:** member-wise readings, average/range, instrument/surface/orientation fields, photo; wording: surface hardness only, no direct MPa conversion.
2. **UPV:** path length + transit time → velocity, transmission type, multiple readings; quality bands only with verified source wording + caution.
3. **IS code/reference:** official/authorised links and original summaries only.
4. **Calculator:** more verified site calculators with formula + units shown (basic cube strength / concrete volume / unit conversion are V1).
5. **Site progress:** dated progress photos/notes per site/member.
6. Then: crack compare slider, annotation, CSV export, report templates. (Hindi UI and Dark/Light/System theme are V1.)

Each next-phase item needs owner approval and its own small plan before coding.

---

## Appendix A — Reference apps studied (patterns only, nothing copied)

Quick web research, 28 Dec 2026. Only general UI/workflow patterns were noted; InSitEr screens, text, and design are original and much simpler (single-user, offline, no account).

1. **Fieldwire (Hilti)** — construction field app. Patterns noted: inspection/checklist templates, progress photos with annotation, punch/snag list with status, detailed inspection reports, offline plan viewing.
   Source: https://play.google.com/store/apps/details?id=net.fieldwire.app
2. **SafetyCulture (iAuditor, now Mitti)** — inspection platform. Patterns noted: checklist-first flow, photo evidence attached to an item, follow-up actions with due dates/reminders, instant professional report sharing, offline inspection then sync.
   Source: https://play.google.com/store/apps/details?id=com.safetyculture.iauditor
3. **Civil Construction Lab Pro** — civil lab/QA-QC app. Patterns noted: concrete cube strength logging with 7-day/28-day tracking, photo evidence on test records, PDF test reports from phone, offline working, dashboard compliance flags.
   Source: https://play.google.com/store/apps/details?id=com.civillabpro.app
4. **eQC (QC Flow), India** — QA/QC and lab testing for civil construction. Patterns noted: cube casting dates with 7/28-day schedules, failure load → automatic strength check, one-click A4 PDF reports, registers with status history.
   Source: https://eqc.co.in/

Patterns adopted in principle for InSitEr V1: photo attached to the record it belongs to; due/overdue list as a main tab; checklist with plain options; PDF generated on phone; offline-first. Patterns deliberately **not** adopted: accounts/teams/cloud sync, template builders, dashboards with scores/percentages, subscriptions.
