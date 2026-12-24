package com.personalwebsite.infrastructure.content

import com.personalwebsite.domain.entities.CaseSection
import com.personalwebsite.domain.entities.PersonalProject
import com.personalwebsite.domain.entities.ProjectLink
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.repositories.PersonalProjectRepository

/**
 * Personal projects repository backed by structured content files.
 */
class PersonalProjectRepositoryImpl(
    private val contentLoader: ContentLoader,
) : PersonalProjectRepository {
    override suspend fun getPersonalProjects(locale: SiteLocale): List<PersonalProject> {
        val content: List<PersonalProjectContent> = contentLoader.load("content/personal-projects.json")
        val projects = content.map { it.toDomain() }
        val overlayPath = "content/${locale.code}/project-text.json"
        if (locale == SiteLocale.EN || !contentLoader.exists(overlayPath)) return projects

        // Translations overlay by slug, so a project added in the admin still shows up (in English).
        val overlay: Map<String, ProjectText> = contentLoader.load(overlayPath)
        return projects.map { project -> overlay[project.slug]?.applyTo(project, locale) ?: project }
    }

    private data class ProjectText(
        val name: String? = null,
        val description: String? = null,
        val category: String? = null,
        val role: String? = null,
        val highlights: List<String>? = null,
        val sections: List<CaseSection>? = null,
        val diagram: String? = null,
    ) {
        fun applyTo(
            project: PersonalProject,
            locale: SiteLocale,
        ): PersonalProject =
            project.copy(
                name = name ?: project.name,
                description = description ?: project.description,
                summary = description ?: project.summary,
                category = category ?: project.category,
                role = role ?: project.role,
                highlights = highlights ?: project.highlights,
                sections = sections ?: project.sections,
                diagram = diagram ?: project.diagram,
                textLocale = if (description != null) locale else project.textLocale,
                categoryLocale = if (category != null) locale else project.categoryLocale,
                roleLocale = if (role != null) locale else project.roleLocale,
            )
    }

    private data class PersonalProjectContent(
        val name: String,
        val slug: String,
        val description: String,
        val techStack: String,
        val category: String,
        val summary: String? = null,
        val role: String? = null,
        val timeline: String? = null,
        val highlights: List<String>? = null,
        val metrics: List<String>? = null,
        val links: List<ProjectLink>? = null,
        val featured: Boolean? = null,
        val sections: List<CaseSection>? = null,
        val diagram: String? = null,
    ) {
        fun toDomain(): PersonalProject =
            PersonalProject(
                name = name,
                slug = slug,
                description = description,
                techStack = techStack,
                category = category,
                summary = summary ?: description,
                role = role,
                timeline = timeline,
                highlights = highlights ?: emptyList(),
                metrics = metrics ?: emptyList(),
                links = links ?: emptyList(),
                featured = featured ?: false,
                sections = sections ?: emptyList(),
                diagram = diagram,
            )
    }
}
