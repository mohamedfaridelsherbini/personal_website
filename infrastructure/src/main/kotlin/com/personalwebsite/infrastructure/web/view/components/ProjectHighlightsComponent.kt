@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components
import com.personalwebsite.domain.entities.PersonalProject
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Highlights list for a project detail page.
 */
object ProjectHighlightsComponent {
    fun append(
        builder: StringBuilder,
        project: PersonalProject,
        text: SiteText,
    ) {
        if (project.highlights.isEmpty()) return
        builder.appendLine("        <section class=\"project-section\">")
        builder.appendLine("            <h2>${text.highlightsTitle.escapeHtml()}</h2>")
        builder.appendLine("            <ul class=\"project-highlights\"${text.langAttribute(project.textLocale)}>")
        project.highlights.forEach { highlight ->
            builder.appendLine("                <li>$highlight</li>")
        }
        builder.appendLine("            </ul>")
        builder.appendLine("        </section>")
    }
}
