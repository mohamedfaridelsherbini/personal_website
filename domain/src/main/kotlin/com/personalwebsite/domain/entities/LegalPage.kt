package com.personalwebsite.domain.entities

/** The two legal pages. Each language has its own address, without the language prefix. */
enum class LegalDocument(
    val key: String,
    private val englishPath: String,
    private val germanPath: String,
) {
    IMPRINT("imprint", "/imprint", "/impressum"),
    PRIVACY("privacy", "/privacy", "/datenschutz"),
    ;

    fun path(locale: SiteLocale): String = if (locale == SiteLocale.DE) germanPath else englishPath
}

data class LegalPage(
    val title: String,
    val description: String,
    val notice: String? = null,
    val sections: List<CaseSection>,
)
