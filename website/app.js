"use strict";
/* InSitEr website: Language Hindi/English + Theme Dark/Light/System.
   No backend. Choices are saved in this browser only. */
const I18N = {
  en: {
    tagline:"Site records, made simple", navFeatures:"Features", navHealth:"Health Score",
    navSettings:"Settings", navLearn:"Learn", themeLight:"Light", themeDark:"Dark", themeSystem:"System",
    eyebrow:"For owners, schools, contractors and engineers",
    heroTitle:"Every site record in one simple app.",
    heroLead:"Site > Building/Floor > Element/Member. Save site and crack photos with date, record pours and cube tests, get due reminders, and make a clean PDF report — on your phone, without internet.",
    ctaFeatures:"See features", ctaLearn:"Learn on the blog",
    stripLight:"Light and fast", stripOffline:"Works offline", stripNoLogin:"No login",
    stripLang:"Hindi / English", stripTheme:"Dark / Light theme",
    heroNote:"Records stay on your phone. Android app first; this website and the blog serve everyone else.",
    siteHealth:"Site Health Score", demoSite:"Govt. Senior Secondary School",
    demoChecks:"8 of 12 checks complete", complete:"Complete", pending:"Pending", overdue:"Overdue",
    engineerDecides:"Score = checks done. Engineer decides.",
    addSite:"Add Site", newRecord:"New record", sitePhoto:"Site Photo", photoDate:"Photo with date",
    crackPhoto:"Crack Photo", compareLater:"Compare later", mySites:"My Sites", savedCount:"3 saved",
    dueCube:"Cube test — 28 days", dueCubeSub:"Column C1 pour · M30",
    navHome:"Home", navSites:"Sites", navDue:"Due", navReports:"Reports",
    featuresTitle:"Simple outside. Full detail inside.",
    featuresLead:"A room owner or school caretaker can start in one tap. An engineer gets member size, grade, pour date, cube load and crack width inside the record.",
    fSiteT:"Sites", fSiteD:"Add Site with only a name. My Sites keeps every site with its check counts. Rename a site anytime — records stay linked.",
    fMemberT:"Members", fMemberD:"Site > Building/Floor > Element/Member: column, beam, slab, wall, staircase, room or block, each with photos, checks, remarks and history.",
    fCrackT:"Crack photos", fCrackD:"Close and wide photo with a simple checklist and repeat reminder, so the same crack can be compared over time.",
    fCubeT:"Pour and cube tests", fCubeD:"Pour, sample and cube specimens with 7-day and 28-day due dates. Enter load, strength is calculated, average is shown.",
    fDueT:"Due reminders", fDueD:"Overdue first, then today, then coming days — cube tests, crack repeat photos and your own reminders, with phone notification.",
    fPdfT:"PDF reports", fPdfD:"Site-wise PDF on the phone: open it, save it, share it. Make a PDF from selected photos, with Small, Balanced or High image quality.",
    healthTitle:"Health Score means checks done. Nothing more.",
    healthD1:"InSitEr shows how many scheduled checks are Complete, Pending and Overdue, plus how many records are saved for the site. There is no percentage and no marks out of 100.",
    healthD2:"Photos, checklists and Health Score counts are not a structural safety certificate and do not prove that a building is safe or unsafe. Final assessment must be done by a qualified engineer after inspection and proper testing where required.",
    healthScore:"Health Score",
    healthFixed:"This shows record and due status only. It is not a safety certificate. Final decision is by a qualified engineer.",
    settingsTitle:"Settings, your way",
    settingsLead:"The same choices are in the app Settings and work here on this page. Try them:",
    language:"Language", theme:"Theme", themeSub:"Dark / Light / System",
    sOfflineT:"Light, fast, offline", sOfflineD:"No login, no cloud, no heavy extras. Core records, PDF and Photos to PDF work without internet.",
    sPhotoT:"Photo compression", sPhotoD:"Saved photos are compressed so storage stays low; your gallery original is never changed.",
    sCacheT:"Cache limit", sCacheD:"Choose a cache limit and clear cache anytime. Clearing cache never deletes sites, records, photos or PDFs.",
    sBackupT:"Backup and restore", sBackupD:"Export records and photos to one file, restore anytime.",
    learnTitle:"Learn, then record",
    learnLead:"Articles from insiterapp.blogspot.com, topic-wise. Search by title or keyword, or tap a topic. The app Learn slide opens the same searchable list.",
    openBlog:"Open the InSitEr blog",
    about:"About InSitEr", aboutD:"What InSitEr is, who it is for, and what it does not claim.",
    privacy:"Privacy Policy", privacyD:"Records stay on your phone. Read how data is handled.",
    terms:"Terms and Conditions", termsD:"InSitEr is a record and reminder tool. The engineer decides.",
    functions:"Functions", dailyWork:"Daily site work", pourCube:"Pour & Cube", pdfReport:"PDF Report",
    calcOther:"Calculator & Other", siteCalc:"Site calculators", cubeStrength:"Cube Strength",
    concreteVolume:"Concrete Volume", unitConvert:"Unit Convert", searchArticles:"Search articles",
    learnSlideD:"Cube, rebound, UPV, crack and curing guides — search by title or keyword.",
    searchLearn:"Search Learn ›", photo:"Photo", photoRecords:"Photo records", photosToPdf:"Photos to PDF",
    sitePhotoCheck:"Site Photo Check", photoCheckD:"Take today’s site photo. Compare with last time.",
    fCalcT:"Calculator & Other", fCalcD:"Cube strength, concrete volume and unit conversion with simple verified formulas and units always shown.",
    fLearnT:"Learn articles", fLearnD:"Blog guides by topic, searchable by title and keywords: cube, rebound, UPV, crack, curing and the InSitEr app.",
    searchPh:"Search title or keyword — e.g. cube, crack", topicAll:"All", readBlog:"Read on blog ›",
    noArticles:"No article matches. Try another keyword or topic.",
    disclaimer:"InSitEr is a record and reminder tool. Photos, checklists, and Health Score counts in this app are not a structural safety certificate and do not prove that a building is safe or unsafe. Final assessment must be done by a qualified engineer after inspection and proper testing where required."
  },
  hi: {
    tagline:"साइट रिकॉर्ड, आसान तरीके से", navFeatures:"फीचर्स", navHealth:"हेल्थ स्कोर",
    navSettings:"सेटिंग्स", navLearn:"सीखें", themeLight:"लाइट", themeDark:"डार्क", themeSystem:"सिस्टम",
    eyebrow:"मालिक, स्कूल, ठेकेदार और इंजीनियर के लिए",
    heroTitle:"हर साइट का रिकॉर्ड, एक आसान ऐप में।",
    heroLead:"साइट > बिल्डिंग/फ्लोर > एलिमेंट/मेंबर। तारीख के साथ साइट और दरार की फोटो रखें, ढलाई और क्यूब टेस्ट का रिकॉर्ड बनाएं, ड्यू रिमाइंडर पाएं और साफ PDF रिपोर्ट बनाएं — अपने फोन पर, बिना इंटरनेट के।",
    ctaFeatures:"फीचर्स देखें", ctaLearn:"ब्लॉग पर सीखें",
    stripLight:"हल्का और तेज़", stripOffline:"ऑफलाइन चलता है", stripNoLogin:"लॉगिन नहीं",
    stripLang:"हिन्दी / English", stripTheme:"डार्क / लाइट थीम",
    heroNote:"रिकॉर्ड आपके फोन पर ही रहते हैं। पहले Android ऐप; बाकी सबके लिए यह वेबसाइट और ब्लॉग है।",
    siteHealth:"साइट हेल्थ स्कोर", demoSite:"राजकीय वरिष्ठ माध्यमिक विद्यालय",
    demoChecks:"12 में से 8 जांच पूरी", complete:"पूरी", pending:"बाकी", overdue:"समय बीत गया",
    engineerDecides:"स्कोर = पूरी हुई जांच। फैसला इंजीनियर का।",
    addSite:"साइट जोड़ें", newRecord:"नया रिकॉर्ड", sitePhoto:"साइट फोटो", photoDate:"तारीख के साथ फोटो",
    crackPhoto:"दरार फोटो", compareLater:"बाद में तुलना करें", mySites:"मेरी साइटें", savedCount:"3 सेव हैं",
    dueCube:"क्यूब टेस्ट — 28 दिन", dueCubeSub:"कॉलम C1 ढलाई · M30",
    navHome:"होम", navSites:"साइटें", navDue:"ड्यू", navReports:"रिपोर्ट",
    featuresTitle:"बाहर से आसान। अंदर पूरी जानकारी।",
    featuresLead:"कमरे का मालिक या स्कूल का केयरटेकर एक टैप में शुरू कर सकता है। इंजीनियर को रिकॉर्ड के अंदर मेंबर का साइज़, ग्रेड, ढलाई की तारीख, क्यूब लोड और दरार की चौड़ाई मिलती है।",
    fSiteT:"साइटें", fSiteD:"सिर्फ नाम से साइट जोड़ें। मेरी साइटें में हर साइट जांच की गिनती के साथ रहती है। साइट का नाम कभी भी बदलें — रिकॉर्ड जुड़े रहते हैं।",
    fMemberT:"मेंबर", fMemberD:"साइट > बिल्डिंग/फ्लोर > एलिमेंट/मेंबर: कॉलम, बीम, स्लैब, दीवार, सीढ़ी, कमरा या ब्लॉक — हर एक के साथ फोटो, जांच, टिप्पणी और इतिहास।",
    fCrackT:"दरार फोटो", fCrackD:"पास की और दूर की फोटो, आसान चेकलिस्ट और दोबारा फोटो का रिमाइंडर, ताकि उसी दरार की समय के साथ तुलना हो सके।",
    fCubeT:"ढलाई और क्यूब टेस्ट", fCubeD:"ढलाई, सैंपल और क्यूब, 7 दिन और 28 दिन की ड्यू तारीख के साथ। लोड डालें, मजबूती अपने आप निकलती है, औसत भी दिखता है।",
    fDueT:"ड्यू रिमाइंडर", fDueD:"पहले समय बीता हुआ, फिर आज, फिर आने वाले दिन — क्यूब टेस्ट, दरार की दोबारा फोटो और आपके अपने रिमाइंडर, फोन नोटिफिकेशन के साथ।",
    fPdfT:"PDF रिपोर्ट", fPdfD:"फोन पर साइट अनुसार PDF: खोलें, सेव करें, शेयर करें। चुनी हुई फोटो से PDF बनाएं — छोटी फाइल, संतुलित या उच्च गुणवत्ता के साथ।",
    healthTitle:"हेल्थ स्कोर का मतलब है पूरी हुई जांच। बस इतना ही।",
    healthD1:"InSitEr बताता है कि कितनी तय जांच पूरी हैं, कितनी बाकी हैं और कितनी का समय बीत गया है, साथ में साइट के सेव रिकॉर्ड की गिनती। इसमें कोई प्रतिशत नहीं है और 100 में से नंबर भी नहीं हैं।",
    healthD2:"फोटो, चेकलिस्ट और हेल्थ स्कोर की गिनती कोई संरचनात्मक सुरक्षा प्रमाणपत्र नहीं है और यह साबित नहीं करती कि इमारत सुरक्षित है या असुरक्षित। अंतिम आकलन योग्य इंजीनियर द्वारा निरीक्षण और जरूरत पड़ने पर सही टेस्टिंग के बाद ही होना चाहिए।",
    healthScore:"हेल्थ स्कोर",
    healthFixed:"यह केवल रिकॉर्ड और ड्यू स्थिति दिखाता है। यह सुरक्षा प्रमाणपत्र नहीं है। अंतिम फैसला योग्य इंजीनियर का होता है।",
    settingsTitle:"सेटिंग्स, आपके हिसाब से",
    settingsLead:"यही विकल्प ऐप की सेटिंग्स में भी हैं और इस पेज पर भी काम करते हैं। आज़माकर देखें:",
    language:"भाषा", theme:"थीम", themeSub:"डार्क / लाइट / सिस्टम",
    sOfflineT:"हल्का, तेज़, ऑफलाइन", sOfflineD:"लॉगिन नहीं, क्लाउड नहीं, भारी चीज़ें नहीं। मुख्य रिकॉर्ड, PDF और फोटो से PDF बिना इंटरनेट के चलते हैं।",
    sPhotoT:"फोटो कंप्रेशन", sPhotoD:"सेव की गई फोटो कंप्रेस होती हैं ताकि स्टोरेज कम लगे; आपकी गैलरी की असली फोटो कभी नहीं बदलती।",
    sCacheT:"कैश सीमा", sCacheD:"कैश सीमा चुनें और कभी भी कैश साफ करें। कैश साफ करने से साइट, रिकॉर्ड, फोटो या PDF कभी नहीं मिटते।",
    sBackupT:"बैकअप और रिस्टोर", sBackupD:"रिकॉर्ड और फोटो एक फाइल में निकालें, कभी भी वापस लाएं।",
    learnTitle:"पहले सीखें, फिर रिकॉर्ड करें",
    learnLead:"insiterapp.blogspot.com के लेख, विषय अनुसार। शीर्षक या कीवर्ड से खोजें, या विषय पर टैप करें। ऐप की सीखें स्लाइड भी यही खोजने योग्य सूची खोलती है।",
    openBlog:"InSitEr ब्लॉग खोलें",
    about:"InSitEr के बारे में", aboutD:"InSitEr क्या है, किसके लिए है, और यह क्या दावा नहीं करता।",
    privacy:"गोपनीयता नीति", privacyD:"रिकॉर्ड आपके फोन पर रहते हैं। पढ़ें कि डेटा कैसे संभाला जाता है।",
    terms:"नियम और शर्तें", termsD:"InSitEr रिकॉर्ड और रिमाइंडर का साधन है। फैसला इंजीनियर का होता है।",
    functions:"फंक्शन", dailyWork:"रोज़ का साइट काम", pourCube:"ढलाई और क्यूब", pdfReport:"PDF रिपोर्ट",
    calcOther:"कैलकुलेटर और अन्य", siteCalc:"साइट कैलकुलेटर", cubeStrength:"क्यूब मजबूती",
    concreteVolume:"कंक्रीट आयतन", unitConvert:"यूनिट बदलें", searchArticles:"लेख खोजें",
    learnSlideD:"क्यूब, रिबाउंड, UPV, दरार और क्योरिंग गाइड — शीर्षक या कीवर्ड से खोजें।",
    searchLearn:"सीखें खोजें ›", photo:"फोटो", photoRecords:"फोटो रिकॉर्ड", photosToPdf:"फोटो से PDF",
    sitePhotoCheck:"साइट फोटो जांच", photoCheckD:"आज की साइट फोटो लें। पिछली बार से तुलना करें।",
    fCalcT:"कैलकुलेटर और अन्य", fCalcD:"क्यूब मजबूती, कंक्रीट आयतन और यूनिट बदलना — आसान सत्यापित फॉर्मूले, यूनिट हमेशा साथ।",
    fLearnT:"सीखने के लेख", fLearnD:"विषय अनुसार ब्लॉग गाइड, शीर्षक और कीवर्ड से खोजने योग्य: क्यूब, रिबाउंड, UPV, दरार, क्योरिंग और InSitEr ऐप।",
    searchPh:"शीर्षक या कीवर्ड खोजें — जैसे cube, crack", topicAll:"सभी", readBlog:"ब्लॉग पर पढ़ें ›",
    noArticles:"कोई लेख नहीं मिला। दूसरा कीवर्ड या विषय आज़माएं।",
    disclaimer:"InSitEr रिकॉर्ड और रिमाइंडर का साधन है। इस ऐप में फोटो, चेकलिस्ट और हेल्थ स्कोर की गिनती कोई संरचनात्मक सुरक्षा प्रमाणपत्र नहीं है और यह साबित नहीं करती कि इमारत सुरक्षित है या असुरक्षित। अंतिम आकलन योग्य इंजीनियर द्वारा निरीक्षण और जरूरत पड़ने पर सही टेस्टिंग के बाद ही होना चाहिए।"
  }
};

const store = {
  get(k, fallback) { try { return localStorage.getItem(k) || fallback; } catch (e) { return fallback; } },
  set(k, v) { try { localStorage.setItem(k, v); } catch (e) { /* private mode: choice still applies now */ } }
};

const params = new URLSearchParams(location.search);
let lang = params.get("lang") || store.get("insiter-lang", "en");
if (!I18N[lang]) lang = "en";
let themeChoice = params.get("theme") || store.get("insiter-theme", "system");
if (!["dark", "light", "system"].includes(themeChoice)) themeChoice = "system";

const media = window.matchMedia("(prefers-color-scheme: dark)");

function applyLang() {
  const dict = I18N[lang];
  document.documentElement.lang = lang === "hi" ? "hi" : "en";
  document.querySelectorAll("[data-i18n]").forEach((el) => {
    const key = el.getAttribute("data-i18n");
    if (dict[key]) el.textContent = dict[key];
  });
  document.querySelectorAll("[data-i18n-ph]").forEach((el) => {
    const key = el.getAttribute("data-i18n-ph");
    if (dict[key]) el.setAttribute("placeholder", dict[key]);
  });
  document.querySelectorAll("[data-lang-btn]").forEach((btn) => {
    btn.setAttribute("aria-pressed", String(btn.getAttribute("data-lang-btn") === lang));
  });
  store.set("insiter-lang", lang);
}

function applyTheme() {
  const effective = themeChoice === "system" ? (media.matches ? "dark" : "light") : themeChoice;
  document.documentElement.setAttribute("data-theme", effective);
  document.querySelectorAll("[data-theme-btn]").forEach((btn) => {
    btn.setAttribute("aria-pressed", String(btn.getAttribute("data-theme-btn") === themeChoice));
  });
  store.set("insiter-theme", themeChoice);
}

document.querySelectorAll("[data-lang-btn]").forEach((btn) => {
  btn.addEventListener("click", () => { lang = btn.getAttribute("data-lang-btn"); applyLang(); });
});
document.querySelectorAll("[data-theme-btn]").forEach((btn) => {
  btn.addEventListener("click", () => { themeChoice = btn.getAttribute("data-theme-btn"); applyTheme(); });
});
if (media.addEventListener) media.addEventListener("change", () => { if (themeChoice === "system") applyTheme(); });

/* Home carousel: dots follow swipe, tap dot to slide */
const carousel = document.getElementById("homeCarousel");
const dotsBox = document.getElementById("carouselDots");
if (carousel && dotsBox) {
  const slides = Array.from(carousel.children);
  slides.forEach((slide, i) => {
    const dot = document.createElement("button");
    dot.type = "button";
    dot.setAttribute("aria-label", "Slide " + (i + 1));
    dot.setAttribute("aria-pressed", String(i === 0));
    dot.addEventListener("click", () => slide.scrollIntoView({ behavior: "smooth", inline: "start", block: "nearest" }));
    dotsBox.appendChild(dot);
  });
  carousel.addEventListener("scroll", () => {
    const idx = Math.min(slides.length - 1, Math.max(0, Math.round(carousel.scrollLeft / (slides[0].offsetWidth + 12))));
    Array.from(dotsBox.children).forEach((d, i) => d.setAttribute("aria-pressed", String(i === idx)));
  }, { passive: true });
}

/* Learn articles: search title/keywords + topic chips */
const learnSearch = document.getElementById("learnSearch");
const topicChips = document.getElementById("topicChips");
const articleCards = Array.from(document.querySelectorAll(".article-card"));
const noArticles = document.getElementById("noArticles");
let activeTopic = "All";
function filterArticles() {
  const q = (learnSearch ? learnSearch.value : "").trim().toLowerCase();
  let shown = 0;
  articleCards.forEach((card) => {
    const topicOk = activeTopic === "All" || card.getAttribute("data-topic") === activeTopic;
    const textOk = !q || card.getAttribute("data-search").includes(q);
    const show = topicOk && textOk;
    card.hidden = !show;
    if (show) shown += 1;
  });
  if (noArticles) noArticles.hidden = shown !== 0;
}
if (learnSearch) learnSearch.addEventListener("input", filterArticles);
if (topicChips) {
  topicChips.querySelectorAll("[data-topic-btn]").forEach((btn) => {
    btn.addEventListener("click", () => {
      activeTopic = btn.getAttribute("data-topic-btn");
      topicChips.querySelectorAll("[data-topic-btn]").forEach((b) =>
        b.setAttribute("aria-pressed", String(b === btn)));
      filterArticles();
    });
  });
}

document.getElementById("year").textContent = String(new Date().getFullYear());
applyLang();
applyTheme();
