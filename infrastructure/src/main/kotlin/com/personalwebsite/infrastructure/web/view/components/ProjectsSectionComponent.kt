@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalProject
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * "Earlier work": older projects in a collapsed list of compact cards.
 */
object ProjectsSectionComponent {
    fun append(
        builder: StringBuilder,
        projects: List<PersonalProject>,
        text: SiteText,
    ) {
        val shown = projects.filterNot { it.featured }
        builder.appendLine(
            "        <section class=\"page-section projects-section\" id=\"personal-projects\" data-scroll-target=\"personal-projects\">",
        )
        builder.appendLine("            <div class=\"ds-container\">")
        builder.appendLine("                <details class=\"earlier-work\">")
        builder.appendLine("                    <summary>")
        builder.appendLine("                        <h2 class=\"ds-h2\">${text.earlierTitle.escapeHtml()}</h2>")
        builder.appendLine("                        <span class=\"ds-muted\">${text.earlierHint.escapeHtml()}</span>")
        builder.appendLine("                    </summary>")
        builder.appendLine("                    <div class=\"more-projects-grid\">")
        shown.forEach { ProjectCardComponent.append(builder, it, text) }
        builder.appendLine("                    </div>")
        builder.appendLine("                </details>")
        builder.appendLine("            </div>")
        builder.appendLine("        </section>")
    }
}
