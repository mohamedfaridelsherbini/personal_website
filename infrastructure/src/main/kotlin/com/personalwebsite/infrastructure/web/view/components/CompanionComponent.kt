@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalInfo
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Contact companion: a small docked avatar that opens an Email / LinkedIn / GitHub menu.
 * On the home page it also carries a welcome layer that the script shows once per tab session.
 * It is a contact menu only: no chat, microphone or online status.
 */
object CompanionComponent {
    fun append(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        withWelcome: Boolean,
        text: SiteText,
    ) {
        builder.appendLine("    <div class=\"companion\" data-companion data-welcome=\"$withWelcome\">")
        if (withWelcome) {
            builder.appendLine("        <div class=\"companion-welcome\" data-companion-welcome hidden aria-live=\"polite\">")
            builder.appendLine("            <div class=\"companion-welcome-inner\">")
            builder.appendLine(
                "                <span class=\"companion-avatar companion-avatar--large\" data-expression=\"greeting\" data-welcome-avatar aria-hidden=\"true\"></span>",
            )
            builder.appendLine("                <h2 class=\"companion-welcome-title\">${text.welcomeTitle.escapeHtml()}</h2>")
            builder.appendLine("                <p class=\"companion-welcome-role\">${personalInfo.title.escapeHtml()}</p>")
            builder.appendLine("                <p class=\"companion-welcome-copy\">${text.welcomeCopy.escapeHtml()}</p>")
            builder.appendLine(
                "                <a class=\"ds-button ds-button--primary\" href=\"#big-projects\">${text.welcomeAction.escapeHtml()}</a>",
            )
            builder.appendLine("            </div>")
            builder.appendLine("        </div>")
        }
        builder.appendLine("        <div class=\"companion-popover\" data-companion-popover id=\"companion-menu\" hidden>")
        builder.appendLine("            <p class=\"companion-popover-title\">${text.contactOptions.escapeHtml()}</p>")
        builder.appendLine("            <a href=\"mailto:${personalInfo.email.escapeHtml()}\">Email</a>")
        builder.appendLine("            <a href=\"${personalInfo.linkedin.escapeHtml()}\" target=\"_blank\" rel=\"noopener\">LinkedIn</a>")
        builder.appendLine("            <a href=\"${personalInfo.github.escapeHtml()}\" target=\"_blank\" rel=\"noopener\">GitHub</a>")
        builder.appendLine("            <p class=\"companion-popover-note\">${text.companionNote.escapeHtml()}</p>")
        builder.appendLine("        </div>")
        builder.appendLine(
            "        <button class=\"companion-button\" type=\"button\" aria-label=\"${text.contactOptions.escapeHtml()}\" aria-expanded=\"false\" aria-controls=\"companion-menu\" data-companion-button>",
        )
        builder.appendLine(
            "            <span class=\"companion-avatar\" data-expression=\"neutral\" data-companion-avatar aria-hidden=\"true\"></span>",
        )
        builder.appendLine("        </button>")
        builder.appendLine("    </div>")
    }
}
