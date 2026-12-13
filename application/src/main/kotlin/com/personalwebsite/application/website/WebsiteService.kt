package com.personalwebsite.application.website

import com.personalwebsite.application.website.model.PageMetadata
import com.personalwebsite.application.website.model.PageModel
import com.personalwebsite.application.website.model.WebsiteViewModel
import com.personalwebsite.application.website.ports.RenderCache
import com.personalwebsite.application.website.ports.WebsiteView
import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.PersonalInfo
import com.personalwebsite.domain.entities.PersonalProject
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.usecases.GetEducationUseCase
import com.personalwebsite.domain.usecases.GetLanguagesUseCase
import com.personalwebsite.domain.usecases.GetLegalPageUseCase
import com.personalwebsite.domain.usecases.GetPersonalInfoUseCase
import com.personalwebsite.domain.usecases.GetPersonalProjectsUseCase
import com.personalwebsite.domain.usecases.GetSkillsUseCase
import com.personalwebsite.domain.usecases.GetWorkExperienceUseCase
import mu.KotlinLogging

/**
 * Application service coordinating the website use cases.
 */
class WebsiteService(
    private val getPersonalInfoUseCase: GetPersonalInfoUseCase,
    private val getSkillsUseCase: GetSkillsUseCase,
    private val getWorkExperienceUseCase: GetWorkExperienceUseCase,
    private val getPersonalProjectsUseCase: GetPersonalProjectsUseCase,
    private val getLanguagesUseCase: GetLanguagesUseCase,
    private val getEducationUseCase: GetEducationUseCase,
    private val getLegalPageUseCase: GetLegalPageUseCase,
    private val websiteView: WebsiteView,
    private val renderCache: RenderCache,
) : WebsiteQueries {
    private val logger = KotlinLogging.logger {}
    private val baseUrl = "https://www.mohamedfaridelsherbini.com"
    private val modifiedTime = "${ContentDates.LAST_UPDATED}T00:00:00+01:00"

    override suspend fun renderHome(locale: SiteLocale): String {
        val cacheKey = "GET:${locale.pathPrefix}/"
        renderCache.peek(cacheKey)?.let {
            logger.debug { "Serving cached home page" }
            return it
        }

        logger.info { "Cache miss for home page, generating HTML" }

        return try {
            renderCache.getOrPut(cacheKey) {
                val personalInfo = getPersonalInfoUseCase(locale)
                val skills = getSkillsUseCase(locale)
                val workExperience = getWorkExperienceUseCase(locale)
                val personalProjects = getPersonalProjectsUseCase(locale)
                val languages = getLanguagesUseCase(locale)
                val education = getEducationUseCase(locale)

                logger.debug {
                    "Loaded ${skills.size} skill categories, ${workExperience.size} work experiences, ${personalProjects.size} projects"
                }

                val viewModel =
                    WebsiteViewModel(
                        personalInfo = personalInfo,
                        skills = skills,
                        workExperience = workExperience,
                        personalProjects = personalProjects,
                        languages = languages,
                        education = education,
                        locale = locale,
                    )

                val metadata = buildHomeMetadata(personalInfo, locale)
                websiteView.render(PageModel.Home(metadata = metadata, site = viewModel))
            }
        } catch (e: Exception) {
            logger.error(e) { "Failed to load website data - ${e.message}" }
            websiteView.renderError("Failed to load website data: ${e.message}", locale)
        }
    }

    override suspend fun renderProject(
        slug: String,
        locale: SiteLocale,
    ): String {
        val cacheKey = "GET:${locale.pathPrefix}/projects/$slug"
        renderCache.peek(cacheKey)?.let {
            logger.debug { "Serving cached project page for $slug" }
            return it
        }

        logger.info { "Cache miss for project detail $slug, generating HTML" }

        val personalInfo = getPersonalInfoUseCase(locale)

        return try {
            renderCache.getOrPut(cacheKey) {
                val skills = getSkillsUseCase(locale)
                val workExperience = getWorkExperienceUseCase(locale)
                val personalProjects = getPersonalProjectsUseCase(locale)
                val languages = getLanguagesUseCase(locale)
                val education = getEducationUseCase(locale)

                val project =
                    personalProjects.find { it.slug == slug }
                        ?: throw NoSuchElementException("Project not found: $slug")

                val viewModel =
                    WebsiteViewModel(
                        personalInfo = personalInfo,
                        skills = skills,
                        workExperience = workExperience,
                        personalProjects = personalProjects,
                        languages = languages,
                        education = education,
                        locale = locale,
                    )

                val metadata = buildProjectMetadata(personalInfo.name, project, locale)
                websiteView.render(
                    PageModel.Project(
                        project = project,
                        metadata = metadata,
                        site = viewModel,
                    ),
                )
            }
        } catch (e: NoSuchElementException) {
            renderCache.invalidate(cacheKey)
            throw e
        }
    }

    override suspend fun renderLegal(
        document: LegalDocument,
        locale: SiteLocale,
    ): String =
        renderCache.getOrPut("GET:${document.path(locale)}") {
            val personalInfo = getPersonalInfoUseCase(locale)
            val page = getLegalPageUseCase(document, locale)
            val viewModel =
                WebsiteViewModel(
                    personalInfo = personalInfo,
                    skills = emptyList(),
                    workExperience = emptyList(),
                    personalProjects = emptyList(),
                    languages = emptyList(),
                    education = emptyList(),
                    locale = locale,
                )
            val metadata =
                PageMetadata(
                    title = "${page.title} – ${personalInfo.name}",
                    description = page.description,
                    canonicalUrl = "$baseUrl${document.path(locale)}",
                    socialImageUrl = "$baseUrl/static/images/profile-social.jpg",
                    modifiedTime = modifiedTime,
                    alternates =
                        SiteLocale.entries.map { it.code to "$baseUrl${document.path(it)}" } +
                            ("x-default" to "$baseUrl${document.path(SiteLocale.EN)}"),
                    ogLocale = ogLocale(locale),
                )
            websiteView.render(PageModel.Legal(document, page, metadata, viewModel))
        }

    override fun renderError(
        message: String,
        locale: SiteLocale,
    ) = websiteView.renderError(message, locale)

    private fun buildHomeMetadata(
        personalInfo: PersonalInfo,
        locale: SiteLocale,
    ): PageMetadata {
        val metaDescription =
            when (locale) {
                SiteLocale.EN ->
                    "Senior Software Engineer in Augsburg with 10+ years in Kotlin. Android and Kotlin Multiplatform apps " +
                        "and Kotlin backend services, from prototype to production."
                SiteLocale.DE ->
                    "Senior Software Engineer in Augsburg mit über 10 Jahren Kotlin-Erfahrung. Android- und " +
                        "Kotlin-Multiplatform-Apps und Kotlin-Backend-Services, vom Prototyp bis zum Produktivbetrieb."
            }
        val socialImageUrl = "$baseUrl/static/images/profile-social.jpg"
        val canonical = pageUrl(locale, "/")

        return PageMetadata(
            title = "${personalInfo.name} · ${personalInfo.title} (Kotlin, Android, KMP)",
            description = metaDescription,
            canonicalUrl = canonical,
            socialImageUrl = socialImageUrl,
            ogType = "website",
            publishedTime = "2025-11-02T00:00:00+01:00",
            modifiedTime = modifiedTime,
            structuredDataJsonLd = createPersonSchema(personalInfo, baseUrl, socialImageUrl, metaDescription),
            alternates = alternates("/"),
            ogLocale = ogLocale(locale),
        )
    }

    private fun buildProjectMetadata(
        authorName: String,
        project: PersonalProject,
        locale: SiteLocale,
    ): PageMetadata {
        val path = "/projects/${project.slug}"
        val canonical = pageUrl(locale, path)
        return PageMetadata(
            title = "${project.name} – $authorName",
            description = project.summary,
            canonicalUrl = canonical,
            socialImageUrl = "$baseUrl/static/images/profile-social.jpg",
            ogType = "article",
            modifiedTime = modifiedTime,
            structuredDataJsonLd = createProjectSchema(project, canonical, authorName),
            alternates = alternates(path),
            ogLocale = ogLocale(locale),
        )
    }

    private fun pageUrl(
        locale: SiteLocale,
        path: String,
    ): String = "$baseUrl${locale.pathPrefix}$path"

    private fun alternates(path: String): List<Pair<String, String>> =
        SiteLocale.entries.map { it.code to pageUrl(it, path) } + ("x-default" to pageUrl(SiteLocale.EN, path))

    private fun ogLocale(locale: SiteLocale): String = if (locale == SiteLocale.DE) "de_DE" else "en_US"

    private fun createPersonSchema(
        personalInfo: PersonalInfo,
        baseUrl: String,
        socialImageUrl: String,
        description: String,
    ): String {
        return """
            {
              "@context": "https://schema.org",
              "@type": "Person",
              "name": ${personalInfo.name.toJsonString()},
              "jobTitle": ${personalInfo.title.toJsonString()},
              "description": ${description.toJsonString()},
              "email": ${"mailto:${personalInfo.email}".toJsonString()},
              "telephone": ${personalInfo.phone.toJsonString()},
              "url": ${baseUrl.toJsonString()},
              "image": ${socialImageUrl.toJsonString()},
              "sameAs": [
                ${personalInfo.linkedin.toJsonString()},
                ${personalInfo.github.toJsonString()}
              ],
              "address": {
                "@type": "PostalAddress",
                "addressLocality": ${personalInfo.location.toJsonString()}
              }
            }
            """.trimIndent()
    }

    private fun createProjectSchema(
        project: PersonalProject,
        canonicalUrl: String,
        authorName: String,
    ): String {
        return """
            {
              "@context": "https://schema.org",
              "@type": "CreativeWork",
              "name": ${project.name.toJsonString()},
              "description": ${project.summary.toJsonString()},
              "url": ${canonicalUrl.toJsonString()},
              "author": {
                "@type": "Person",
                "name": ${authorName.toJsonString()}
              },
              "genre": ${project.category.toJsonString()},
              "headline": ${project.name.toJsonString()},
              "dateModified": ${ContentDates.LAST_UPDATED.toJsonString()}
            }
            """.trimIndent()
    }

    /** A quoted JSON string. `<` is escaped so content cannot close the surrounding script element. */
    private fun String.toJsonString(): String =
        buildString {
            append('"')
            for (char in this@toJsonString) {
                when {
                    char == '"' -> append("\\\"")
                    char == '\\' -> append("\\\\")
                    char == '<' || char < ' ' -> append("\\u%04x".format(char.code))
                    else -> append(char)
                }
            }
            append('"')
        }
}
