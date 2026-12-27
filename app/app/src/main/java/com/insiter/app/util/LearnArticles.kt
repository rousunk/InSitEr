package com.insiter.app.util

/**
 * Published InSitEr blog articles, hardcoded so the Learn list and search
 * work offline and the app stays light. Only opening an article needs
 * internet (browser). URLs verified live on insiterapp.blogspot.com,
 * 28 Dec 2026. Update this list when a new article is published.
 */
data class LearnArticle(
    val topic: String,
    val title: String,
    val keywords: String,
    val url: String
)

val LEARN_ARTICLES: List<LearnArticle> = listOf(
    LearnArticle(
        topic = "Cube Test",
        title = "Concrete Cube Test: How to Read 7-Day and 28-Day Results",
        keywords = "cube compressive strength 7 day 28 day m20 m25 grade result",
        url = "https://insiterapp.blogspot.com/2026/12/concrete-cube-test-7-day-28-day-result.html"
    ),
    LearnArticle(
        topic = "Rebound Hammer",
        title = "Rebound Hammer Test: 5 Common Mistakes While Taking Readings",
        keywords = "rebound hammer schmidt ndt surface hardness reading mistake",
        url = "https://insiterapp.blogspot.com/2026/12/rebound-hammer-test-common-mistakes.html"
    ),
    LearnArticle(
        topic = "UPV Test",
        title = "UPV Test: How to Check Concrete Quality Without Breaking It",
        keywords = "upv ultrasonic pulse velocity ndt quality void honeycomb",
        url = "https://insiterapp.blogspot.com/2026/12/upv-test-concrete-quality.html"
    ),
    LearnArticle(
        topic = "Crack Inspection",
        title = "Cracks in Walls and Columns: When Normal, When Dangerous",
        keywords = "crack wall column diagonal width dangerous repair inspection",
        url = "https://insiterapp.blogspot.com/2026/12/crack-in-wall-or-column-normal-or-danger.html"
    ),
    LearnArticle(
        topic = "Concrete Curing",
        title = "Concrete Curing on Site: Right Method and Common Mistakes",
        keywords = "curing water ponding gunny bag days opc ppc slab column",
        url = "https://insiterapp.blogspot.com/2026/12/concrete-curing-correct-method.html"
    ),
    LearnArticle(
        topic = "InSitEr App",
        title = "InSitEr App: The Complete Site Test Record in One Place, " +
            "Features and How It Is Different",
        keywords = "insiter app features site record report health score",
        url = "https://insiterapp.blogspot.com/2026/12/insiter-app-features-site-test-recor.html"
    )
)
