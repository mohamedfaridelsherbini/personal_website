package com.personalwebsite.domain.entities

/**
 * Personal project data class
 */
data class PersonalProject(
    val name: String,
    val slug: String,
    val description: String,
    val techStack: String,
    val category: String,
    val summary: String = description,
    val role: String? = null,
    val timeline: String? = null,
    val highlights: List<String> = emptyList(),
    val metrics: List<String> = emptyList(),
    val links: List<ProjectLink> = emptyList(),
    val featured: Boolean = false,
    val sections: List<CaseSection> = emptyList(),
    val diagram: String? = null,
    /** Language the text fields are written in; stays English when there is no translation. */
    val textLocale: SiteLocale = SiteLocale.EN,
    /** Language of [category], which can be translated while the text is still English. */
    val categoryLocale: SiteLocale = textLocale,
    /** Language of [role], for the same reason. */
    val roleLocale: SiteLocale = textLocale,
)

data class ProjectLink(
    val label: String,
    val url: String,
)

data class CaseSection(
    val heading: String,
    val body: String,
)
