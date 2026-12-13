package com.personalwebsite.infrastructure.web.view.templates

import com.personalwebsite.application.website.model.PageModel
import com.personalwebsite.infrastructure.web.view.components.CaseStudyComponent
import com.personalwebsite.infrastructure.web.view.components.CompanionComponent
import com.personalwebsite.infrastructure.web.view.components.FooterComponent
import com.personalwebsite.infrastructure.web.view.components.HeaderComponent
import com.personalwebsite.infrastructure.web.view.components.PageHeadComponent
import com.personalwebsite.infrastructure.web.view.components.ProjectHeroComponent
import com.personalwebsite.infrastructure.web.view.components.ProjectHighlightsComponent
import com.personalwebsite.infrastructure.web.view.components.QuoteSectionComponent
import com.personalwebsite.infrastructure.web.view.components.RelatedProjectsComponent
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Project detail renderer.
 */
class ProjectPageRenderer(
    private val headComponent: PageHeadComponent = PageHeadComponent(),
) {
    fun render(page: PageModel.Project): String {
        val personalInfo = page.site.personalInfo
        val text = SiteText.of(page.site.locale)
        val relatedProjects = page.site.personalProjects.filter { it.slug != page.project.slug }

        return buildString {
            appendLine("<!DOCTYPE html>")
            appendLine("<html lang=\"${text.locale.code}\">")
            headComponent.appendProjectHead(this, page.metadata, personalInfo)
            appendLine("<body>")
            appendLine("    <a class=\"skip-link\" href=\"#main\">${text.skipToContent}</a>")
            HeaderComponent.appendProjectHeader(this, personalInfo, text, page.project.slug)
            appendLine("    <main id=\"main\" class=\"project-detail\">")
            ProjectHeroComponent.append(this, page.project, text)
            ProjectHighlightsComponent.append(this, page.project, text)
            CaseStudyComponent.append(this, page.project, text)
            RelatedProjectsComponent.append(this, relatedProjects, text)
            QuoteSectionComponent.append(this, personalInfo, text)
            appendLine("    </main>")
            FooterComponent.append(this, personalInfo, text)
            CompanionComponent.append(this, personalInfo, withWelcome = false, text = text)
            appendLine("</body>")
            appendLine("</html>")
        }
    }
}
