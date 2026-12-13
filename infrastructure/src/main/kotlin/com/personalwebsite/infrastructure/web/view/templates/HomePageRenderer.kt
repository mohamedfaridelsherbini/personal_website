package com.personalwebsite.infrastructure.web.view.templates

import com.personalwebsite.application.website.model.PageModel
import com.personalwebsite.infrastructure.web.view.components.AboutSectionComponent
import com.personalwebsite.infrastructure.web.view.components.BigProjectsComponent
import com.personalwebsite.infrastructure.web.view.components.CompanionComponent
import com.personalwebsite.infrastructure.web.view.components.ContactSectionComponent
import com.personalwebsite.infrastructure.web.view.components.EducationSectionComponent
import com.personalwebsite.infrastructure.web.view.components.FooterComponent
import com.personalwebsite.infrastructure.web.view.components.HeaderComponent
import com.personalwebsite.infrastructure.web.view.components.HeroSectionComponent
import com.personalwebsite.infrastructure.web.view.components.PageHeadComponent
import com.personalwebsite.infrastructure.web.view.components.ProjectsSectionComponent
import com.personalwebsite.infrastructure.web.view.components.QuoteSectionComponent
import com.personalwebsite.infrastructure.web.view.components.SkillsOverviewComponent
import com.personalwebsite.infrastructure.web.view.components.SkillsSectionComponent
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Renders the home page using reusable components.
 */
class HomePageRenderer(
    private val headComponent: PageHeadComponent = PageHeadComponent(),
) {
    fun render(page: PageModel.Home): String {
        val site = page.site
        val personalInfo = site.personalInfo
        val text = SiteText.of(site.locale)

        return buildString {
            appendLine("<!DOCTYPE html>")
            appendLine("<html lang=\"${text.locale.code}\">")
            headComponent.appendHomeHead(this, page.metadata, personalInfo)
            appendLine("<body>")
            appendLine("    <a class=\"skip-link\" href=\"#main\">${text.skipToContent}</a>")
            HeaderComponent.appendHomeHeader(this, personalInfo, text)
            appendLine("    <main id=\"main\">")
            HeroSectionComponent.append(this, personalInfo, text)
            SkillsOverviewComponent.append(this, text)
            BigProjectsComponent.append(this, site.personalProjects, text)
            ProjectsSectionComponent.append(this, site.personalProjects, text)
            AboutSectionComponent.append(this, personalInfo, site.workExperience, text)
            SkillsSectionComponent.append(this, site.skills, text)
            EducationSectionComponent.append(this, site.education, site.languages, text)
            ContactSectionComponent.append(this, personalInfo, text)
            QuoteSectionComponent.append(this, personalInfo, text)
            appendLine("    </main>")
            FooterComponent.append(this, personalInfo, text)
            CompanionComponent.append(this, personalInfo, withWelcome = true, text = text)
            appendLine("</body>")
            appendLine("</html>")
        }
    }
}
