package com.insiter.app.util

/**
 * Published InSitEr blog articles, hardcoded so the Learn list and search
 * work offline and the app stays light. Articles and card images are loaded once and
 * cached, so opening a card needs no reload. URLs verified live on insiterapp.blogspot.com,
 * 28 Dec 2026. Update this list when a new article is published.
 */
data class LearnArticle(
    val topic: String,
    val title: String,
    val shortTitle: String,
    val keywords: String,
    val url: String,
    val imageUrl: String,
    val published: String = ""
)

val LEARN_ARTICLES: List<LearnArticle> = listOf(
    LearnArticle(
        topic = "Cube Test",
        title = "Concrete Cube Test: How to Read 7-Day and 28-Day Results",
        shortTitle = "Concrete Cube Test",
        keywords = "cube compressive strength 7 day 28 day m20 m25 grade result",
        url = "https://insiterapp.blogspot.com/2026/12/concrete-cube-test-7-day-28-day-result.html",
        imageUrl = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEgxtXS27gkxF-z899Kp2MKSOPLDbOn1RN1C7FGsQcu4AfsfQDrBBjO3Ba4JbA5wB8PRZvqdFWcimD1iXh5HVBFamsuTX4Uf91G1ksBOBqUqvvVPtDTtFjtaxdUoK-9MKINlM02MHpdhdZHB1w4o0SMHkJho5qDK_O4JD2CUB3Vzc6mHupdQ0k52jW81Tk0/w320/01-cube-test.jpg"
    ),
    LearnArticle(
        topic = "Rebound Hammer",
        title = "Rebound Hammer Test: 5 Common Mistakes While Taking Readings",
        shortTitle = "Rebound Hammer Test",
        keywords = "rebound hammer schmidt ndt surface hardness reading mistake",
        url = "https://insiterapp.blogspot.com/2026/12/rebound-hammer-test-common-mistakes.html",
        imageUrl = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEhPnvd4cKw7pDmU9fwA9ndbfLgzqQPvOlmWDgL-tyNOdrbTwAcIYRvagK__C_Mzeg35g67HMK67NmhFKawrXa8XmuuuxohGdUirtVdaY9yNKaVG-BUpuh4jpyZawiPcysj26qovJmiM1_EJLi3HEXntZdnFqT1ChaM4HX95z6drq6heVXPzTORO1epXNes/w320/02-rebound-hammer.jpg"
    ),
    LearnArticle(
        topic = "UPV Test",
        title = "UPV Test: How to Check Concrete Quality Without Breaking It",
        shortTitle = "UPV Test",
        keywords = "upv ultrasonic pulse velocity ndt quality void honeycomb",
        url = "https://insiterapp.blogspot.com/2026/12/upv-test-concrete-quality.html",
        imageUrl = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEi0BVZ4GwJkUhjM8Ck7-qxO8qCZtvbu2ECJG0ZF-lEfLtC_5G2qzZlptbUmWFQMVdx0hy0uIEv35DoPCkAXn0xWcxUESPdFH5-fK28hjIPmLsKJjI6XcuDELEZefs6PrRyEToks5DScG2bwgqtfg2ih0MCg6Ytg5y_5QdVHffuTCCgQLaGCbdsDMda32dY/w320/03-upv-test.jpg"
    ),
    LearnArticle(
        topic = "Crack Inspection",
        title = "Cracks in Walls and Columns: When Normal, When Dangerous",
        shortTitle = "Reading Cracks",
        keywords = "crack wall column diagonal width dangerous repair inspection",
        url = "https://insiterapp.blogspot.com/2026/12/crack-in-wall-or-column-normal-or-danger.html",
        imageUrl = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEgIpPtUzdqT6aJ2-0igzDQobsJSAh-sMKIr1vA5WxJAYLjZL7Y4VIGX3oRD1GY3aJBBeo5QSoIMlyYM3AmJ5lPNqyy-CH8156lygKsPf3-T-xdQs8tIC6LycxduL9UzQ7ffDOgtV5eShiHuxvGlkojltX_osf1J-7sO70PmPGPMkzjrbEbLnVjApDYJ4BQ/w320/04-crack-inspection.jpg"
    ),
    LearnArticle(
        topic = "Concrete Curing",
        title = "Concrete Curing on Site: Right Method and Common Mistakes",
        shortTitle = "Concrete Curing",
        keywords = "curing water ponding gunny bag days opc ppc slab column",
        url = "https://insiterapp.blogspot.com/2026/12/concrete-curing-correct-method.html",
        imageUrl = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEhiOTCI_hI3P0dth7TMXX3WWNxbpWKTrtnbFq9b0vAG9pmgVxi1nM66v9V6zLLJPgo_fT7qqBMBroYdhHHp6cMLSFcf5e4RnRx6K5byH-2pHUfQz6e2QSu_lrWwN43HQvKCMF4yh8Wv51nL5lCHJIGiOhZZWW5i6wRYJIzMPUCe3qbYm6L4NtbnC4pyh2g/w320/05-concrete-curing.jpg"
    ),
    LearnArticle(
        topic = "InSitEr App",
        title = "InSitEr App: The Complete Site Test Record in One Place, " +
            "Features and How It Is Different",
        shortTitle = "InSitEr App Features",
        keywords = "insiter app features site record report health score",
        url = "https://insiterapp.blogspot.com/2026/12/insiter-app-features-site-test-recor.html",
        imageUrl = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEjUyVD5bOS7Awz69kMPB3gaiA5yJHdZsppEbud0lPujGdprKvNNYKRf17oelwMLTXj2JXMqUeffgCSROjzR8rYAqWw8Kkpr2AdhM26WxuH-TDvphb2SDLodE7CHb3hDlwxwBdIIoBHDhzE3FZGhhw9ivGx4YjEEsjEYNgZx7ggV6HYgAbJ5yhvXSojBT-k/w320/06-insiter-features.jpg"
    )
)
