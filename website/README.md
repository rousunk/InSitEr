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
