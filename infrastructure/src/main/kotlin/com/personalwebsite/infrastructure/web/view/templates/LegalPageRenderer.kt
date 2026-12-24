package com.personalwebsite.infrastructure.web.view.templates

import com.personalwebsite.application.website.model.PageModel
import com.personalwebsite.infrastructure.web.view.components.FooterComponent
import com.personalwebsite.infrastructure.web.view.components.HeaderComponent
import com.personalwebsite.infrastructure.web.view.components.LegalSectionComponent
import com.personalwebsite.infrastructure.web.view.components.PageHeadComponent
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Imprint and privacy pages.
 */
class LegalPageRenderer(
    private val headComponent: PageHeadComponent = PageHeadComponent(),
) {
    fun render(page: PageModel.Legal): String {
        val personalInfo = page.site.personalInfo
        val text = SiteText.of(page.site.locale)

        return buildString {
            appendLine("<!DOCTYPE html>")
            appendLine("<html lang=\"${text.locale.code}\">")
            headComponent.appendLegalHead(this, page.metadata)
            appendLine("<body>")
            appendLine("    <a class=\"skip-link\" href=\"#main\">${text.skipToContent}</a>")
            HeaderComponent.appendLegalHeader(this, personalInfo, text, page.document)
            appendLine("    <main id=\"main\" class=\"project-detail\">")
            LegalSectionComponent.append(this, page.page)
            appendLine("    </main>")
            FooterComponent.append(this, personalInfo, text)
            appendLine("</body>")
            appendLine("</html>")
        }
    }
}
