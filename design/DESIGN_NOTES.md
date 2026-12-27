# InSitEr — UI/UX Design Notes (V1)

Design file: `index.html` (all 11 screens, phone frames 390 × 844, grid view).
Logo asset: `assets/logo.png` (copy of final square logo — same logo everywhere, no colour variants).

## Design idea

- Owner first: simple words on Home ("Add Site", "Site Photo", "Crack Photo", "Due Today"), big tiles, one tap to start.
- Top user-facing word is **Site**: Add Site, My Sites, Sites (bottom nav), Site Photo, Site Detail, Rename Site. "Building" is used only for the level inside a site (Building/Floor).
- **Hierarchy everywhere: Site > Building/Floor > Element/Member.** A Site contains Buildings/Floors (e.g. Main Building · Ground Floor); each Building/Floor contains Elements/Members (column, beam, slab, wall, room). Photos, cracks, pours, due items and remarks attach at the right level and roll up to the Site Health Score.
- **Home (less clutter):** top Site Health area is a sliding fast-access carousel with 5 slides — **Add Site** (with Site Health Score + My Sites) / **Functions** (Crack Photo, Pour & Cube, Due, PDF Report) / **Calculator & Other** / **Learn** (search articles) / **Photo** (Site Photo, Crack Photo, Photos to PDF) — with dots, swipe or tap. Below it one orange **Site Photo Check** big card (fast access: take today's site photo, compare with last time), then Due Today preview. No duplicate Add/My tiles, no extra tile grid.
- **Learn articles:** blog articles from insiterapp.blogspot.com listed topic-wise in the app/website, searchable by title and keywords, with topic chips (All, Cube, Rebound, UPV, Crack, Curing, InSitEr App) and 6 article cards. Article metadata (title, topic, keywords) is bundled for fast offline search; reading an article opens the blog and needs internet.
- **Brand:** navy/blue/orange only, exact final logo everywhere (never recoloured, no extra decorative colours), professional modern layout. Status keeps text labels Complete/Pending/Overdue.
- Engineer detail inside: member size, grade, pour date, cube load/strength, rebound reading, crack width — shown on detail screens, not on Home.
- Health Score = checks done only: "8 of 12 checks complete" + Complete / Pending / Overdue counts.
  No percentage. No safety/pass claim anywhere. Every score/report screen carries:
  "Engineer makes the final decision."

## Design system

| Item | Value |
|---|---|
| Navy (primary, headers, health card) | `#0B2340`, gradient to `#12315A` / `#17518F` |
| Blue (actions, links, active tab) | `#1677E0`, light fill `#E7F1FC` |
| Orange (accent, logo dot, FAB, crack) | `#F97316`, light fill `#FFF1E6` |
| Background | `#F2F6FB`, cards white, border `#DCE6F2` |
| Text | Ink `#16283F`, muted `#63758C` |
| Status colours | Complete green `#178A50`, Pending amber `#B96A00`, Overdue red `#D93B3B` |
| Font | Inter / system sans (Roboto on Android). Titles 23–25, card title 16–17, body 13.5–15.5 |
| Radius | Cards/tiles 20, inputs/buttons 15–16, chips pill, phone frame 38 |
| Spacing | Screen padding 18, card padding 16, gap 12–14 |
| Touch targets | Tiles min 84 high, buttons 56, inputs 56, icon buttons 48, bottom nav 78 — all above 48dp minimum |
| Icons | 2px stroke line icons, rounded caps (Material Symbols style in Figma/Android) |

Status is never colour-only: every status also has a text label (Complete / Pending / Overdue).

### Theme: Dark / Light / System
- Settings → Theme: **Dark / Light / System** (default System), choice saved on phone, applies at once.
- Light theme = table above. Dark theme keeps same navy/blue/orange identity and same final logo (never recoloured): background deep navy `#08182E`, cards `#10263F`, border `#24405F`, text `#EDF4FC`, muted `#A9BED4`; blue/orange/status colours stay recognisable and every status keeps its text label.
- Design file shows the Light theme; Dark is the same layout with the dark tokens above — no separate screens.

## Navigation (Final V1)

**Home (less clutter):** top Site Health area is a sliding fast-access carousel with 5 slides — **Add Site** (with Site Health Score + My Sites) / **Functions** (Crack Photo, Pour & Cube, Due, PDF Report) / **Calculator & Other** / **Learn** (search articles) / **Photo** (Site Photo, Crack Photo, Photos to PDF) — with dots, swipe or tap. Below it one orange **Site Photo Check** big card (fast access: take today's site photo, compare with last time), then Due Today preview. No duplicate Add/My tiles, no extra tile grid.

Bottom bar, 4 items: **Home · Sites · Due (badge = due count) · Reports**.
Settings opens from gear icon on Home (top right). Learn is a wide tile on Home and a list inside Settings.
Detail/form/flow screens replace the bottom bar with one clear action bar (e.g. Save, Share Report).

## Screens (11)

1. **Home** — logo + InSitEr, Settings gear, sliding carousel (Add Site with Site Health Score Complete/Pending/Overdue / Functions / Calculator & Other / Learn / Photo) with dots, orange **Site Photo Check** big card, Due Today preview (2 items). No duplicate Add/My tiles.
2. **Sites list (My Sites)** — search site name/place, All/Pending/Overdue/Complete filters, site cards with check counts, orange Add Site button, card menu Rename Site / Edit / Delete.
3. **Site detail** — front photo, Health Score, pencil = Rename Site / Edit site, breadcrumb Site > Building/Floor > Element/Member, Buildings/Floors list with Add Building/Floor, tabs Elements/Photos/Cracks/Pours/Tests, element rows, recent photos, cracks & pours.
4. **Element/Member detail (Column C1, Main Building · Ground Floor)** — latest photo with crack, size 300 × 450 mm, M30, pour date, crack width,
   checks checklist, history, Add Photo / Crack Photo actions.
5. **Add Site / Rename Site form** — photo first, Site name (only required field), Site type chips, floors, year built, place, contact, note. Same form renames/edits a site; all records stay linked to the same site.
6. **Crack Photo flow** — 3 steps (Photo → Size → Save), viewfinder with corner guides + cm scale card reminder,
   width (mm), length (m), location chips, note. Saved with date for later compare.
7. **Cube / Pour** — Pour P-04, M30, pour date, cubes cast, slump; 7-day results table (load kN, strength MPa, average);
   28-day overdue entry; strength auto-calculated from load. No pass/fail wording.
8. **Due Today** — Overdue first, then Today, then Coming Days; tick box to complete; reminder note.
9. **Report / PDF** — PDF-style page: logo, site, summary table, photos, Health Score line,
   engineer name/signature box. Actions: **Open PDF** (read generated/past PDF in app or system viewer), Save PDF, Share.
   **Photos to PDF:** select site/member photos or gallery images, set order, optional date caption, generate A4 PDF offline.
   **PDF image quality (compression):** Small file / Balanced (default) / High quality — shown before generating.
10. **Settings & Learn** — profile; **Language: Hindi (हिन्दी) / English**; **Theme: Dark / Light / System**; Search Learn Articles entry;
    due reminders toggle; PDF & Photos (Open PDF, Photos to PDF, quality); Storage & Cache (photo compression,
    cache limit, clear cache); backup/export; Learn guides (cube, rebound hammer, UPV, crack check);
    **Privacy Policy, Terms and Conditions, About InSitEr**.
11. **Learn Articles** — search box (title/keywords), topic chips All/Cube/Rebound/UPV/Crack/Curing/InSitEr App, 6 article cards (topic, title, keywords) from insiterapp.blogspot.com; tap opens the blog article.

## Main flows

- **New site:** Home carousel Add Site → photo + Site name → Save → Site detail → Add Building/Floor → Add Element/Member inside it.
- **Site Photo Check:** Home orange big card → camera → site photo saved with date → compare with previous site photo.
- **Rename site:** My Sites card menu → Rename Site (or Site detail pencil) → edit Site name → Save Site. Records, photos and due items stay with the site; new reports use the new name.
- **Crack compare:** Home carousel Functions/Photo → Crack Photo → choose site > building/floor > element/member → photo with scale → width/length → Save.
  Due reminder brings user back to take the same photo again; both photos shown side by side in member history.
- **Cube test:** Site → Pours → Add Pour (grade, date) → app creates 7-day and 28-day due items →
  Due Today → enter load → strength auto-calculated → saved in report.
- **Report:** Site detail → Make Report → preview → choose Full/Photos/Tests/Photos to PDF → choose PDF image quality → Open PDF / Save PDF / Share. Past PDFs: tap to open.

## Demo data used

Govt. Senior Secondary School site (3 floors, built 2009), Column C1 (300 × 450 mm, M30, crack 0.3 mm),
Pour P-04 (18 Nov 2026, 7-day avg. 22.7 MPa, 28-day overdue), plus Sharma Residence and Community Hall.
All values are demo only.

## Figma import notes

- This HTML is the design reference. In Figma, create frames 390 × 844 (iPhone size; Android scales the same layout).
- Recreate with Auto Layout: screen = vertical stack, padding 18, gap 14; tiles = 2-column grid, gap 12.
- Make components: Bottom Nav (4 states), Health Score Card, Tile, Site Card, Status Chip
  (Complete/Pending/Overdue), List Row, Input, Choice Chip, Primary/Orange/Ghost Button, Due Row.
- Colour styles: use the hex table above. Text styles: Title 23 Bold, Card Title 16.5 Bold, Body 13.5, Caption 12.
- Icons: Material Symbols (rounded, weight 500) match the stroke style used here.
- Logo: import `assets/logo.png` as-is; do not recolour.
- Alternative: use an HTML-to-Figma plugin on `index.html` for a first draft, then clean up into components —
  expect manual fixing of gradients and the CSS-drawn building/crack illustrations (replace with real photos in app).

## Rules kept

- App UI in **Hindi (हिन्दी) and English** (Settings → Language, saved choice). Simple owner words outside, engineer terms inside detail screens. Blog/Learn stays English only. User-entered names/notes are never auto-translated.
- Theme **Dark / Light / System** (default System), same logo and navy/blue/orange in both themes.
- No percentage score, no "safe"/"pass" claim, engineer-decides note on score, crack, cube and report screens.
- Works offline wording ("saved on this phone") — matches local-storage-first plan. Only Learn and Privacy/Terms web pages need internet; About is in-app and works offline.
- Light and fast: no heavy SDKs, thumbnail lists (never full-size photos in lists), compressed stored photos, PDF generated on phone.
- Image compression: stored copy is compressed (gallery original untouched); crack detail must stay readable — user can pick High quality in PDF & Photos.
- Cache limit: Settings → Storage & Cache shows cache used, limit choice (100 / 200 / 500 MB, default 200 MB) and Clear cache. Cache = thumbnails/temp previews only; clearing it never deletes sites, records, photos or PDFs.
- Terms and Conditions, Privacy Policy and About are always reachable from Settings (Privacy/Terms open the blog pages; About opens in app).
