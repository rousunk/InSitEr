# InSitEr

![InSitEr logo](logo/logo.svg)

> Logo note: the final square logo above (`logo/logo.svg`, vector of the final square logo) is the one logo for app, blog, website, and documents. Use this same logo everywhere; do not use different-colour versions.

**InSitEr** is a simple, light, fast, offline Android app to keep site-wise and member-wise records in one place: site photos, crack photos with history, concrete pour and cube test records, due reminders, remarks, and PDF reports.

Made for site/building/room owners, schools, contractors, site and structural engineers, auditors, and testers — one simple app, no login, records stay on the phone. In the app the top word is **Site** (Add Site, My Sites, Sites, Site Photo), with hierarchy **Site > Building/Floor > Element/Member** everywhere.

![InSitEr final home](design/screenshots/figma-home-final.svg)

![InSitEr design screens](design/screenshots/home-carousel.svg)

**Learn / blog:** https://insiterapp.blogspot.com

## Features (V1)

- **Home:** sliding fast-access carousel — Add Site (Site Health Score) / Functions / Calculator & Other / Learn / Photo — plus one orange **Site Photo Check** big card and Due Today preview. Less clutter, no duplicate Add/My tiles. Brand colours navy/blue/orange only, exact final logo.
- **Bottom tabs:** Home, Sites, Due, Reports.
- **Hierarchy:** Site > Building/Floor > Element/Member (column, beam, slab, wall, room, etc.). Rename a site anytime (My Sites card menu or Site Detail pencil); records stay linked.
- **Site photo record:** dated photos with notes, stored privately in the app, compressed on save (gallery original untouched).
- **Crack record:** close + wide photo, simple observation checklist, repeat-photo reminder, dated history, remark history.
- **Pour and cube test:** pour → sample → specimens, 7-day/28-day due dates, individual results, average, below-grade review prompt.
- **Due:** overdue, today, and upcoming tests/checks in one list, with local notification.
- **Health Score:** Complete / Pending / Overdue counts + total record count per site. No percentage, no marks out of 100.
- **PDF report:** site-wise report generated on the phone, shareable via WhatsApp/email. **Open PDF** to read generated/past PDFs, Save PDF, Share.
- **Photos to PDF:** select site/member photos or gallery images, set order, make an A4 PDF offline. **PDF image quality:** Small file / Balanced (default) / High quality compression choice.
- **Learn articles:** insiterapp.blogspot.com articles topic-wise, searchable by title/keywords with topic chips (Cube, Rebound, UPV, Crack, Curing, InSitEr App), 6 article cards.
- **Calculator & Other:** cube strength, concrete volume, unit conversion — verified formulas, units shown.
- **Settings:** Language **Hindi (हिन्दी) / English**, Theme **Dark / Light / System**, due reminders, PDF & Photos, Storage & Cache (cache limit + clear cache), backup/restore, **Terms and Conditions, Privacy Policy, About**.
- **Local backup and restore:** export records + photos to one file, restore anytime.
- **Light, fast, offline first:** no login, no account, no cloud, no heavy SDKs; thumbnail lists and compressed photos keep it light. Internet is used only for the Learn blog and Privacy/Terms pages.

Next phase (planned, not in V1): rebound hammer and UPV test records, IS-code references, site progress record. (Basic calculators and Learn article search are in V1.)

## Status

- **V1 Android app code:** in `app/` (native Kotlin, Android mobile only).
- **Design:** Figma/design material in `design/`.
- **Planning:** final V1 plan in `docs/FINAL_PLANNING.md`; developer setup in `docs/DEVELOPER_HANDOVER.md`.
- **Blog:** live at https://insiterapp.blogspot.com (articles, About, Privacy Policy, Terms).
- **Website:** built locally in `website/` (`index.html`, `styles.css`, `app.js`, logo asset) — responsive, Hindi/English + Dark/Light/System toggles, no backend. Not deployed yet; deployment only on owner instruction. Blog remains the public home until then.
- No public APK/Play Store release yet.

## Repository structure

```text
insiter/
├── app/          Android app code (Kotlin)
├── docs/         Final planning + developer handover
├── design/       Figma/design screens and references
├── logo/         Final logo files
├── blog-posts/   Blog article drafts
├── blog-pages/   Blog pages (About, Contact, Privacy, Terms)
├── planning/     Older planning drafts
└── website/      Website (built locally, not deployed; blog is current public home)
```

## Disclaimer

InSitEr is a record and reminder tool. Photos, checklists, and Health Score counts in this app are not a structural safety certificate and do not prove that a building is safe or unsafe. Final assessment must be done by a qualified engineer after inspection and proper testing where required.
