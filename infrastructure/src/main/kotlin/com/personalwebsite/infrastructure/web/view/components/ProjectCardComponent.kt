@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalProject
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Compact white card used for "More projects" on the home page and "Other projects" on project pages.
 */
object ProjectCardComponent {
    fun append(
        builder: StringBuilder,
        project: PersonalProject,
        text: SiteText,
        indent: String = "                    ",
    ) {
        val meta = listOfNotNull(project.role, project.timeline).filter { it.isNotBlank() }.joinToString(" · ")
        val lang = text.langAttribute(project.textLocale)
        builder.appendLine(
            "$indent<a class=\"more-project-card\" href=\"${text.projectPath(
                project.slug,
            ).escapeHtml()}\" data-category=\"${project.category.escapeHtml()}\">",
        )
        builder.appendLine(
            "$indent    <span class=\"more-project-category\"${text.langAttribute(
                project.categoryLocale,
            )}>${project.category.escapeHtml()}</span>",
        )
        builder.appendLine("$indent    <h3$lang>${project.name.escapeHtml()}</h3>")
        if (meta.isNotEmpty()) {
            builder.appendLine(
                "$indent    <p class=\"more-project-meta\"${text.langAttribute(project.roleLocale)}>${meta.escapeHtml()}</p>",
            )
        }
        builder.appendLine("$indent    <p class=\"more-project-desc\"$lang>${project.description.escapeHtml()}</p>")
        builder.appendLine("$indent    <ul class=\"more-project-tags\">")
        project.techStack.split(" • ").filter { it.isNotBlank() }.forEach { tech ->
            builder.appendLine("$indent        <li>${tech.escapeHtml()}</li>")
        }
        builder.appendLine("$indent    </ul>")
        builder.appendLine(
            "$indent    <span class=\"more-project-action\"><span>${text.exploreProject.escapeHtml()}</span><span aria-hidden=\"true\">↗</span></span>",
        )
        builder.appendLine("$indent</a>")
    }
}
