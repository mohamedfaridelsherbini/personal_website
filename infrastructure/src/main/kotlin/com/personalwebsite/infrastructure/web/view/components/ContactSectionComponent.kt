@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalInfo
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Contact line plus email, profile cards and both CV buttons.
 */
object ContactSectionComponent {
    fun append(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        text: SiteText,
    ) {
        builder.appendLine("        <section class=\"page-section contact-section\" id=\"contact\" data-scroll-target=\"contact\">")
        builder.appendLine("            <div class=\"ds-container\">")
        builder.appendLine("                <h2 class=\"ds-h2 ds-h2--xl\">${text.contactTitle.escapeHtml()}</h2>")
        builder.appendLine("                <p class=\"contact-lead\">${text.contactLead.escapeHtml()}</p>")
        builder.appendLine("                <div class=\"link-card-grid\">")
        card(builder, text.emailLabel, "mailto:${personalInfo.email}", text.emailDescription, personalInfo.email)
        card(builder, "LinkedIn", personalInfo.linkedin, text.linkedinDescription, personalInfo.linkedin.removePrefix("https://"))
        card(builder, "GitHub", personalInfo.github, text.githubDescription, personalInfo.github.removePrefix("https://"))
        builder.appendLine("                </div>")
        builder.appendLine("                <div class=\"hero-intro-actions contact-cvs\">")
        builder.appendLine(
            "                    <a href=\"${text.cvPath}\" class=\"ds-button ds-button--outline\" target=\"_blank\" rel=\"noopener\">${text.cvLabel.escapeHtml()}</a>",
        )
        builder.appendLine(
            "                    <a href=\"${text.otherCvPath}\" class=\"ds-button ds-button--outline\" target=\"_blank\" rel=\"noopener\"${text.otherCvAttributes}>${text.otherCvLabel.escapeHtml()}</a>",
        )
        builder.appendLine("                </div>")
        builder.appendLine("            </div>")
        builder.appendLine("        </section>")
    }

    private fun card(
        builder: StringBuilder,
        title: String,
        href: String,
        description: String,
        label: String,
    ) {
        val external = if (href.startsWith("http")) " target=\"_blank\" rel=\"noopener\"" else ""
        builder.appendLine("                    <a class=\"link-card\" href=\"${href.escapeHtml()}\"$external>")
        builder.appendLine("                        <h3>$title ↗</h3>")
        builder.appendLine("                        <p>${description.escapeHtml()}</p>")
        builder.appendLine("                        <span class=\"link-card-url\">${label.escapeHtml()}</span>")
        builder.appendLine("                    </a>")
    }
}
