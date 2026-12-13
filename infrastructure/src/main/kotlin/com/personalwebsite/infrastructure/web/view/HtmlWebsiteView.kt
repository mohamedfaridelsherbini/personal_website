package com.personalwebsite.infrastructure.web.view

import com.personalwebsite.application.website.model.PageModel
import com.personalwebsite.application.website.ports.WebsiteView
import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.infrastructure.web.view.i18n.SiteText
import com.personalwebsite.infrastructure.web.view.templates.HomePageRenderer
import com.personalwebsite.infrastructure.web.view.templates.LegalPageRenderer
import com.personalwebsite.infrastructure.web.view.templates.ProjectPageRenderer

/**
 * HTML implementation of the website view built from modular renderers.
 */
class HtmlWebsiteView(
    private val homeRenderer: HomePageRenderer = HomePageRenderer(),
    private val projectRenderer: ProjectPageRenderer = ProjectPageRenderer(),
    private val legalRenderer: LegalPageRenderer = LegalPageRenderer(),
) : WebsiteView {
    override fun render(page: PageModel): String =
        when (page) {
            is PageModel.Home -> homeRenderer.render(page)
            is PageModel.Project -> projectRenderer.render(page)
            is PageModel.Legal -> legalRenderer.render(page)
        }

    override fun renderError(
        errorMessage: String,
        locale: SiteLocale,
    ): String =
        buildString {
            val text = SiteText.of(locale)
            appendLine("<!DOCTYPE html>")
            appendLine("<html>")
            appendLine("<head>")
            appendLine("    <title>Error - Personal Website</title>")
            appendLine("    <link rel=\"stylesheet\" href=\"/static/css/style.css\" type=\"text/css\">")
            appendLine("    <meta charset=\"UTF-8\">")
            appendLine("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">")
            appendLine("</head>")
            appendLine("<body>")
            appendLine("    <main>")
            appendLine("        <div class=\"page-content\">")
            appendLine("            <h1>Error</h1>")
            appendLine("            <p>$errorMessage</p>")
            appendLine("        </div>")
            appendLine("    </main>")
            appendLine("    <footer class=\"site-footer\">")
            appendLine(
                "        <p><a href=\"${LegalDocument.IMPRINT.path(locale)}\">${text.imprintLabel}</a> · " +
                    "<a href=\"${LegalDocument.PRIVACY.path(locale)}\">${text.privacyLabel}</a></p>",
            )
            appendLine("    </footer>")
            appendLine("</body>")
            appendLine("</html>")
        }
}
