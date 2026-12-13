@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalInfo
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Home page hero (name, role, CV downloads, visible email) and the proof strip under it.
 */
object HeroSectionComponent {
    fun append(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        text: SiteText,
    ) {
        val email = personalInfo.email.escapeHtml()
        val cvs = listOf(SiteText.CV_EN_PATH to text.cvEn, SiteText.CV_DE_PATH to text.cvDe)
        val ordered = if (text.locale == SiteLocale.DE) cvs.reversed() else cvs

        builder.appendLine("        <section class=\"hero hero-intro\" id=\"home\" data-scroll-target=\"home\">")
        builder.appendLine("            <div class=\"hero-intro-inner\">")
        builder.appendLine("                <p class=\"hero-eyebrow\">${text.heroTagline.escapeHtml()}</p>")
        builder.appendLine("                <h1 class=\"hero-headline\">${personalInfo.name.escapeHtml()}</h1>")
        builder.appendLine("                <p class=\"hero-role\">${personalInfo.title.escapeHtml()}</p>")
        builder.appendLine("                <p class=\"hero-intro-lead\">${text.heroLead.escapeHtml()}</p>")
        builder.appendLine("                <div class=\"hero-intro-actions\">")
        ordered.forEachIndexed { index, (href, label) ->
            val style = if (index == 0) "primary" else "outline"
            builder.appendLine(
                "                    <a href=\"$href\" class=\"ds-button ds-button--$style\" target=\"_blank\" rel=\"noopener\">${label.escapeHtml()}</a>",
            )
        }
        builder.appendLine(
            "                    <a href=\"mailto:$email\" class=\"ds-button ds-button--outline\">${text.emailMe.escapeHtml()}</a>",
        )
        builder.appendLine("                </div>")
        builder.appendLine(
            "                <p class=\"hero-open-to\">${text.heroOpenTo.escapeHtml()} · <a href=\"mailto:$email\">$email</a></p>",
        )
        builder.appendLine("            </div>")
        builder.appendLine("        </section>")
        builder.appendLine("        <section class=\"proof-strip\" aria-label=\"${text.proofLabel.escapeHtml()}\">")
        builder.appendLine("            <ul class=\"ds-container proof-strip-grid\">")
        text.proof.forEach { (value, label) ->
            builder.appendLine("                <li><strong>${value.escapeHtml()}</strong> <span>${label.escapeHtml()}</span></li>")
        }
        builder.appendLine("            </ul>")
        builder.appendLine("        </section>")
    }
}
