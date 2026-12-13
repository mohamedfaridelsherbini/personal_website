@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.PersonalInfo
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Shared site footer.
 */
object FooterComponent {
    fun append(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        text: SiteText,
    ) {
        builder.appendLine("    <footer class=\"site-footer\">")
        builder.appendLine(
            "        <p>© 2026 ${personalInfo.name} · ${text.builtWith.escapeHtml()} · <a href=\"${SiteText.CV_EN_PATH}\" target=\"_blank\" rel=\"noopener\">CV (EN)</a> · <a href=\"${SiteText.CV_DE_PATH}\" target=\"_blank\" rel=\"noopener\">Lebenslauf (DE)</a></p>",
        )
        builder.appendLine("    </footer>")
    }
}
