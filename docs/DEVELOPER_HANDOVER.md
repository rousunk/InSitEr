# InSitEr — Developer Handover

For whoever builds/continues the InSitEr Android app. Read `docs/FINAL_PLANNING.md` first — it is the frozen V1 plan. This file is only about setup, structure, and working rules.

## 1. Golden rules

1. **Do not build, sign, share, or upload any APK/AAB until the owner explicitly says so.** Running the app on your own emulator/phone for testing is fine; handing over an installable file is not, until approved.
2. Android mobile only, native Kotlin, simple and economic. No iOS work.
3. No login, no Firebase, no cloud, no analytics/ads SDK in V1. If a feature seems to need a server, stop and ask the owner first.
4. Health Score shows Complete / Pending / Overdue + record count only. Never add percentage, marks/100, or "Safe/Pass/Certified" wording.
5. Disclaimer text from FINAL_PLANNING Section 9 must stay in app and PDF, word-for-word.
6. Same final logo everywhere: `logo/InSitEr Logo Final Square.png`. Do not recolour or redesign it.
7. Nearby-engineer/marketplace features: ignored, do not build.
8. Rebound hammer, UPV, IS-code section, calculator, site progress = next phase. Do not build in V1 without owner approval.
9. Top user-facing word is **Site**: Add Site, My Sites, Sites (bottom nav), Site Photo, Site Detail, Rename Site. "Building" only for Building/Floor inside a site. **Hierarchy everywhere: Site > Building/Floor > Element/Member.** A Site contains Buildings/Floors (e.g. Main Building · Ground Floor); each Building/Floor contains Elements/Members (column, beam, slab, wall, room). Photos, cracks, pours, due items and remarks attach at the right level and roll up to the Site Health Score. Renaming a site/building-floor changes only its name.
13. **Home (less clutter):** top Site Health area is a sliding fast-access carousel with 5 slides — **Add Site** (with Site Health Score + My Sites) / **Functions** (Crack Photo, Pour & Cube, Due, PDF Report) / **Calculator & Other** / **Learn** (search articles) / **Photo** (Site Photo, Crack Photo, Photos to PDF) — with dots, swipe or tap. Below it one orange **Site Photo Check** big card (fast access: take today's site photo, compare with last time), then Due Today preview. No duplicate Add/My tiles, no extra tile grid.
14. **Learn articles:** blog articles from insiterapp.blogspot.com listed topic-wise in the app/website, searchable by title and keywords, with topic chips (All, Cube, Rebound, UPV, Crack, Curing, InSitEr App) and 6 article cards. Article metadata (title, topic, keywords) is bundled for fast offline search; reading an article opens the blog and needs internet.
15. **Brand:** navy/blue/orange only, exact final logo everywhere (never recoloured, no extra decorative colours), professional modern layout. Status keeps text labels Complete/Pending/Overdue.
10. Settings must include: Language **Hindi (हिन्दी) / English**, Theme **Dark / Light / System** (default System), **Terms and Conditions, Privacy Policy, About**, PDF & Photos, Storage & Cache. Language/theme choices are saved and apply at once.
11. PDF: generated and past PDFs must **open** (in-app or system viewer), **Photos to PDF** must work offline, and **PDF image quality** (Small file / Balanced default / High quality) controls photo compression inside the PDF.
12. Keep it light, fast and offline: no heavy SDKs, thumbnail lists, compressed stored photos, bounded cache with user cache limit. Clearing cache must never delete sites, records, stored photos, PDFs or backups.

## 2. Repository structure

```text
insiter/
├── README.md              Repo front page (features, status, disclaimer)
├── app/                   Android app code (Kotlin) — the only code folder
├── docs/                  Planning and handover documents
│   ├── FINAL_PLANNING.md
│   └── DEVELOPER_HANDOVER.md   (this file)
├── design/                Figma exports / design screens and references
├── logo/                  Final logo files (use InSitEr Logo Final Square.png)
├── blog-posts/            Blog article drafts (published on Blogspot)
├── blog-pages/            Blog pages: About, Contact, Privacy, Terms, SEO setup
├── planning/              Older planning drafts (history; FINAL_PLANNING wins)
└── website/               Website built locally (index.html/styles.css/app.js + logo asset), NOT deployed; blog is current public home
```

- App code lives in `app/` only. Do not scatter code in repo root.
- Website lives in `website/` only (`index.html`, `styles.css`, `app.js`, `assets/logo.png` copy of final logo). Do not deploy it or push GitHub without owner instruction.
- Design/Figma material lives in `design/`. Do not put design exports inside `app/` except the actual Android resources (launcher icon, drawables) the build needs.
- If `planning/` drafts disagree with `docs/FINAL_PLANNING.md`, FINAL_PLANNING is correct.

## 3. Setup (Android Studio)

1. Install latest stable **Android Studio** (free) from the official Android developer site.
2. In Android Studio: **Open** → select the `app/` folder (the Android project root). Let Gradle sync finish. First sync needs internet and may take some minutes.
3. JDK: use the JDK bundled with Android Studio (Settings → Build Tools → Gradle → Gradle JDK). Do not install a separate JDK unless sync fails.
4. SDK: install the Android SDK platform matching `compileSdk` in the project when Android Studio prompts. Accept licences.
5. Phone testing (preferred): enable Developer Options + USB debugging on an Android phone, connect by USB, select the phone in the device dropdown.
   Emulator alternative: Device Manager → create a phone (e.g. Pixel, recent API) → start it.
6. Press **Run ▶**. App should open to Home with bottom tabs Home / Sites / Due / Reports.

Beginner notes:

- If Gradle sync fails, read the first red error line only; most beginner errors are missing SDK platform or no internet during first sync.
- Do not upgrade Gradle/Kotlin/Compose versions casually. Change one version at a time, run the app, then commit.
- Keep dependencies minimal: Compose Material 3, Room, WorkManager (reminders), AndroidX core/activity. Every new library needs a reason written in the commit/PR note.

## 4. How to run and test

- **Run:** Run ▶ in Android Studio on phone/emulator. This is the normal way to check work.
- **Unit tests:** right-click test folder → Run tests, or `./gradlew test` inside `app/`.
- **Manual test pass:** follow FINAL_PLANNING Section 13 checklist before showing any build to the owner.
- **Screenshot rule:** view every screenshot yourself before sending: right page, right data, no error/empty state, no debug/fixture text, no duplicate headings, no overlapping text, correct labels. Never send an unchecked screenshot.
- **No APK handover:** `Build > Build APK` output stays on your machine until owner approves sharing (Rule 1). Debug run on device ≠ APK release.

## 5. Coding rules (keep it beginner-simple)

- Single app module, single Activity, Jetpack Compose screens: the 11 screens in FINAL_PLANNING Section 4 (Home carousel + orange Site Photo Check card; Learn article search with bundled title/topic/keywords metadata). Do not add extra top-level screens without updating the plan with owner approval.
- Package by feature, plain names, e.g. `home`, `sites`, `member`, `crack`, `pour`, `due`, `reports`, `learn`, `settings`, `data`, `ui`.
- Room for all records; photos as files in app-private storage (`filesDir`), path stored in DB. Never store photo BLOBs in Room.
- Manual wiring of database/repositories (no Hilt/Dagger) unless the project genuinely outgrows it and owner agrees.
- All user text in plain simple words, in **Hindi (हिन्दी) and English** string resources (no hardcoded UI strings, no runtime translation service). Units always shown (N/mm², mm, kN, days). Dates displayed like `28 Dec 2026`. User-entered text is shown as typed.
- Theme Dark / Light / System from navy/blue/orange tokens; same final logo in both themes, never recoloured; status always has a text label.
- Photos: compress on save into app-private storage (Balanced default; Small/High presets in FINAL_PLANNING 5.12), gallery original untouched; lists decode thumbnails only (sampled), never full-size.
- Cache: bounded LRU thumbnail/temp cache, user limit 100/200/500 MB (default 200 MB) in Settings → Storage & Cache, auto-trim past limit, Clear cache deletes cache only.
- PDF: `PdfDocument`, Open PDF via in-app/system viewer (`FileProvider`), Photos to PDF offline, image quality preset applied to embedded photos.
- Calculations (cube strength, average, age, Health Score counts) in small pure functions with unit tests; UI only displays results with inputs visible.
- Remark history is append-only: no edit-in-place of old remarks.
- Delete site/member: confirmation dialog with linked-record count first.
- Backup must include database records **and** photo files; test restore after clearing app data.
- Permissions: camera/photo picker and notifications only, asked at the moment of use with a plain reason. App must work if notification permission is denied.
- No hardcoded fake data in release screens. Sample/demo data only behind a clearly separate debug/demo path, never mixed with user records.
- Commit small and often with clear messages (e.g. `Add crack record screen with checklist`). Never commit keystores, passwords, or `.env` files.

## 6. Content and links

- Blog (Learn articles): https://insiterapp.blogspot.com
- Privacy Policy and Terms live on the blog; app Settings links to https://insiterapp.blogspot.com/p/privacy-policy.html and https://insiterapp.blogspot.com/p/terms-and-conditions.html. About is an in-app screen (works offline). If blog URLs change, update Settings links, website footer links and `website/README.md` together.
- Blog language: English only. App language V1: **Hindi (हिन्दी) and English** (Settings → Language). Website also has Hindi/English + Dark/Light/System toggles.

## 7. Definition of done for V1

- All 11 screens working offline (except reading Learn articles and Privacy/Terms web pages; article search and About offline), per FINAL_PLANNING Sections 4–8, hierarchy Site > Building/Floor > Element/Member, Home carousel + orange Site Photo Check, no duplicate tiles, navy/blue/orange only, exact final logo.
- Language Hindi ⇄ English and Theme Dark/Light/System verified on every screen, saved across restart.
- Testing checklist (FINAL_PLANNING Section 13) passed on a real phone, including a small/low-end phone for light/fast check.
- Backup/restore verified with photos; cache limit/clear-cache verified to delete no records.
- PDF verified: A4-readable, disclaimer present, Open PDF (generated + past), Photos to PDF, Small/Balanced/High quality sizes, share works.
- Owner has reviewed screenshots/video of every screen.
- Only after owner approval: build APK/AAB, prepare Play Store listing (privacy link, data-safety declaration matching local-only behaviour, screenshots from the real app, no safety-certification claims).
