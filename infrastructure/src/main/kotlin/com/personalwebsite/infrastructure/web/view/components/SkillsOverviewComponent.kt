@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * "What I build with" band shown under the proof strip.
 */
object SkillsOverviewComponent {
    fun append(
        builder: StringBuilder,
        text: SiteText,
    ) {
        builder.appendLine("        <section class=\"skills-overview\" aria-labelledby=\"skills-overview-title\">")
        builder.appendLine("            <div class=\"ds-container\">")
        builder.appendLine("                <h2 class=\"ds-h2\" id=\"skills-overview-title\">${text.stackTitle.escapeHtml()}</h2>")
        builder.appendLine("                <div class=\"skills-overview-grid\">")
        text.stackColumns.forEach { (title, items) ->
            builder.appendLine("                    <div class=\"skills-overview-col\">")
            builder.appendLine("                        <h3>${title.escapeHtml()}</h3>")
            builder.appendLine("                        <ul>")
            items.forEach { builder.appendLine("                            <li>${it.escapeHtml()}</li>") }
            builder.appendLine("                        </ul>")
            builder.appendLine("                    </div>")
        }
        builder.appendLine("                </div>")
        builder.appendLine("            </div>")
        builder.appendLine("        </section>")
    }
}
