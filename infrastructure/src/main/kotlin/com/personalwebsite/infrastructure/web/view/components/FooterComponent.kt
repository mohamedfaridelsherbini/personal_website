@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.LegalDocument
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
            "        <p>© 2026 ${personalInfo.name} · ${text.builtWith.escapeHtml()} · <a href=\"${text.cvPath}\" target=\"_blank\" rel=\"noopener\">${text.cvShortLabel.escapeHtml()}</a> · <a href=\"${text.otherCvPath}\" target=\"_blank\" rel=\"noopener\"${text.otherCvAttributes}>${text.otherCvLabel.escapeHtml()}</a> · <a href=\"${LegalDocument.IMPRINT.path(
                text.locale,
            )}\">${text.imprintLabel.escapeHtml()}</a> · <a href=\"${LegalDocument.PRIVACY.path(
                text.locale,
            )}\">${text.privacyLabel.escapeHtml()}</a></p>",
        )
        builder.appendLine("    </footer>")
    }
}
