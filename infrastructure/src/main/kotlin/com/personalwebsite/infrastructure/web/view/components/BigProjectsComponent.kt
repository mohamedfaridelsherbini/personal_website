@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalProject
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Featured projects: every project placed as "Master" in the admin (`featured`) gets a large card.
 */
object BigProjectsComponent {
    fun append(
        builder: StringBuilder,
        projects: List<PersonalProject>,
        text: SiteText,
    ) {
        builder.appendLine(
            "        <section class=\"page-section big-projects\" id=\"big-projects\" data-scroll-target=\"big-projects\">",
        )
        builder.appendLine("            <div class=\"ds-container\">")
        builder.appendLine("                <div class=\"ds-heading-row\">")
        builder.appendLine("                    <h2 class=\"ds-h2 ds-h2--xl\">${text.featuredTitle.escapeHtml()}</h2>")
        builder.appendLine("                    <p class=\"ds-muted\">${text.featuredSubtitle.escapeHtml()}</p>")
        builder.appendLine("                </div>")
        builder.appendLine("                <div class=\"big-project-grid\">")
        projects.filter { it.featured }.forEachIndexed { index, project ->
            val tone = if (index == 0) "big-project--featured" else "big-project--light"
            val action = if (project.sections.isNotEmpty()) text.readCaseStudy else text.explore(project.name)
            val lang = text.langAttribute(project.textLocale)
            // A card with outside links cannot itself be a link, so the actions sit side by side inside it.
            builder.appendLine("                    <article class=\"big-project $tone\">")
            builder.appendLine("                        <div>")
            builder.appendLine(
                "                            <p class=\"big-project-status\"${text.langAttribute(
                    project.categoryLocale,
                )}>${project.category.escapeHtml()}</p>",
            )
            builder.appendLine("                            <h3$lang>${project.name.escapeHtml()}</h3>")
            builder.appendLine("                            <p class=\"big-project-desc\"$lang>${project.description.escapeHtml()}</p>")
            builder.appendLine("                        </div>")
            builder.appendLine("                        <div class=\"big-project-links\">")
            builder.appendLine(
                "                            <a class=\"big-project-action\" href=\"${text.projectPath(
                    project.slug,
                ).escapeHtml()}\">${action.escapeHtml()} →</a>",
            )
            project.links.forEach { link ->
                builder.appendLine(
                    "                            <a href=\"${link.url.escapeHtml()}\" target=\"_blank\" rel=\"noopener\">${link.label.escapeHtml()} ↗</a>",
                )
            }
            builder.appendLine("                        </div>")
            builder.appendLine("                    </article>")
        }
        builder.appendLine("                </div>")
        builder.appendLine("            </div>")
        builder.appendLine("        </section>")
    }
}
