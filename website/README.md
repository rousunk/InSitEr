# InSitEr Website

Built locally. **Not deployed, not pushed to GitHub.** Deploy only on owner instruction
(free subdomain first, e.g. Vercel/Firebase; buy a domain only if needed).

## Files

```text
website/
├── index.html        One-page site: hero + app preview, features, Health Score, Settings, Learn
├── styles.css        Navy/blue/orange, Light + Dark theme tokens, responsive phone + desktop
├── app.js            Language Hindi/English + Theme Dark/Light/System toggles (no backend)
└── assets/logo.png   Copy of final logo (../logo/InSitEr Logo Final Square.png), same logo everywhere
```

## What it carries

- Same UI/UX as the app, shrunk for web: navy/blue/orange only, exact final logo, phone preview with
  sliding carousel (Add Site / Functions / Calculator & Other / Learn / Photo), orange Site Photo Check
  big card, Sites bottom nav, Due badge. Less clutter, no duplicate Add/My tiles.
- Hierarchy Site > Building/Floor > Element/Member in hero, features and phone preview.
- Features: Site (incl. Rename Site), Member, Crack, Cube/Pour, Due, PDF
  (Open PDF, Photos to PDF, Small/Balanced/High image quality).
- Health Score explanation: Complete / Pending / Overdue counts only, no percentage,
  no safety claim, engineer-decides disclaimer.
- Settings toggles working in JS: Language Hindi (हिन्दी) / English and
  Theme Dark / Light / System, saved in the browser (`localStorage`).
- Light/fast/offline points: photo compression, cache limit, backup/restore.
- Learn articles: searchable by title/keywords with topic chips (All/Cube/Rebound/UPV/Crack/Curing/
  InSitEr App), 6 article cards linking to https://insiterapp.blogspot.com; search/filter works in JS.
- About, Privacy Policy, Terms and Conditions links to the blog pages.
- Basic title/meta/Open Graph only; no SEO work, no backend, no external fonts or libraries.
- Footer with links, contact info.insiter@gmail.com and the disclaimer.
- App download link: add at the bottom only when the app is released. No placeholder link.

## Current public home: the blog

- **Blog:** https://insiterapp.blogspot.com (articles, About, Contact, Privacy Policy, Terms).
- The Android app's **Learn** tile opens this blog. iOS users use the blog/website; no iOS app.
- Do not move Privacy/Terms off the blog — the app and this website link to the blog pages.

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
