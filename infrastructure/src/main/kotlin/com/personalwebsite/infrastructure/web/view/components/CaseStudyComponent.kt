@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalProject
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Headed case-study sections; the optional diagram follows the section it illustrates (the decision, third).
 */
object CaseStudyComponent {
    private const val DIAGRAM_AFTER = 2

    fun append(
        builder: StringBuilder,
        project: PersonalProject,
        text: SiteText,
    ) {
        project.sections.forEachIndexed { index, section ->
            builder.appendLine("        <section class=\"project-section case-section\">")
            builder.appendLine("            <h2>${section.heading.escapeHtml()}</h2>")
            builder.appendLine("            <p>${section.body.escapeHtml()}</p>")
            val diagram = project.diagram
            if (index == DIAGRAM_AFTER && diagram != null) {
                builder.appendLine(
                    "            <pre class=\"case-diagram\" role=\"img\" aria-label=\"${text.diagramLabel.escapeHtml()}\">${diagram.escapeHtml()}</pre>",
                )
            }
            builder.appendLine("        </section>")
        }
    }
}
