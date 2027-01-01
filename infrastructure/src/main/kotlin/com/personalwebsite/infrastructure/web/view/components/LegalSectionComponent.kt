package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.LegalPage

/** Title, optional draft notice and headed text blocks. A blank line starts a new paragraph. */
object LegalSectionComponent {
    fun append(
        builder: StringBuilder,
        page: LegalPage,
    ) {
        builder.appendLine("        <section class=\"project-section legal-section\">")
        builder.appendLine("            <h1 class=\"ds-h2 ds-h2--xl\">${page.title.escapeHtml()}</h1>")
        page.notice?.let { builder.appendLine("            <p class=\"legal-notice\">${it.escapeHtml()}</p>") }
        page.sections.forEach { section ->
            builder.appendLine("            <h2>${section.heading.escapeHtml()}</h2>")
            section.body.split("\n\n").forEach { paragraph ->
                builder.appendLine("            <p>${paragraph.escapeHtml().replace("\n", "<br>")}</p>")
            }
        }
        builder.appendLine("        </section>")
    }
}
