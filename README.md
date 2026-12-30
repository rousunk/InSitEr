# InSitEr

**Your site record, in your pocket.**

InSitEr is a simple site-record app for building owners, site engineers, contractors, auditors, testers and civil engineering students. Add a site, save crack photos date-wise with a short remark, compare old and new photos, and generate a clean PDF report.

- Website: https://insiter.vercel.app
- Google Play: https://play.google.com/store/apps/details?id=com.insiter.app
- Learn blog: https://insiterapp.blogspot.com
- Contact: info.insiter@gmail.com

## Features

- **Sites** — add a site with name, area, type, site photo and optional location.
- **Crack photos** — camera or gallery, date-wise, with remark suggestions.
- **Crack history** — old and new photos of the same site, in order.
- **PDF report** — photo, date and remark in a clean report, ready to share.
- **Add Plan** — plan photos and PDF documents with related text.
- **Notes & Tasks** — simple notes and tasks per site, with pin to dashboard.
- **Scanner PDF** — scan pages or photos, save, share and compress PDFs.
- **Calculator** — quick daily calculations with history.
- **IS Codes** — 10 important codes with important points, formula, table of contents and easy topic access to the PDF.
- **Learn Feed** — practical civil engineering articles inside the app, updated daily from the blog.
- **Languages** — English, Hinglish and Hindi.
- **Recycle Bin** — deleted records can be restored within 30 days.

## Simple tech stack

- **App:** Android app (Kotlin) for phone.
- **Website:** responsive website, live on Vercel, same core flow.
- **Backend:** no server. Records and photos stay in the local database and storage on the user's device, so there is no recurring database or server cost.
- **Blog:** learn articles and blog images are stored free on Blogspot and load automatically in the app and website.
- **No login:** no account, no authentication. Open the app and start recording.

## Privacy

InSitEr is private by design. Site photos and records stay on the user's device and are not uploaded to a server, so the developer cannot see user data. Location is used only when the user taps "Use my location".

## Backup and import

Users can take a backup of their data anytime and import it again after deleting the app or changing the device.

## Important note

InSitEr supports observation and documentation. It does not declare a building safe or unsafe, and it does not pass or fail any material. The final decision is always by a qualified engineer after proper inspection and testing.

IS Code PDFs are BIS copyright and are not hosted by InSitEr. Please verify the current edition with BIS.

## Project structure

```text
app/          Android app
website/      Website
blog-posts/   Learn blog posts
blog-pages/   Blog pages (About, Privacy, Terms)
docs/         Planning documents
design/       Design screens
logo/         Logo files
```
