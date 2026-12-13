@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalInfo
import com.personalwebsite.domain.entities.WorkExperience
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * About + experience sections on the home page.
 */
object AboutSectionComponent {
    fun append(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        experience: List<WorkExperience>,
        text: SiteText,
    ) {
        builder.appendLine("        <section class=\"page-section about-section\" id=\"about\" data-scroll-target=\"about\">")
        builder.appendLine("            <div class=\"ds-container\">")
        builder.appendLine("                <h2 class=\"ds-h2 ds-h2--xl\">${text.aboutTitle.escapeHtml()}</h2>")
        builder.appendLine("                <div class=\"about-columns\">")
        personalInfo.summary.split("\n").filter { it.isNotBlank() }.forEach { paragraph ->
            builder.appendLine("                    <p class=\"about-summary\">${paragraph.trim().escapeHtml()}</p>")
        }
        builder.appendLine("                </div>")
        builder.appendLine("            </div>")
        builder.appendLine("        </section>")
        builder.appendLine(
            "        <section class=\"page-section experience-section\" id=\"experience\" data-scroll-target=\"experience\">",
        )
        builder.appendLine("            <div class=\"ds-container\">")
        builder.appendLine("                <h2 class=\"ds-h2 ds-h2--xl\">${text.experienceTitle.escapeHtml()}</h2>")
        builder.appendLine("                <div class=\"role-list\">")
        ExperienceCardComponent.append(builder, experience)
        builder.appendLine("                </div>")
        builder.appendLine("            </div>")
        builder.appendLine("        </section>")
    }
}
