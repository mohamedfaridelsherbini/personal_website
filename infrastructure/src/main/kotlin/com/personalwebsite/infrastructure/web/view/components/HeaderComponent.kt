@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.components

import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.PersonalInfo
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.infrastructure.web.view.i18n.SiteText

/**
 * Shared header/nav structure for the site, including the EN | DE switcher.
 */
object HeaderComponent {
    fun appendHomeHeader(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        text: SiteText,
    ) {
        val links = listOf(text.navWork to "#big-projects", text.navAbout to "#about", text.navContact to "#contact")
        append(builder, personalInfo, text, links, navClass = "nav-panel") { SiteText.of(it).homePath }
    }

    fun appendProjectHeader(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        text: SiteText,
        slug: String,
    ) {
        append(builder, personalInfo, text, homeLinks(text), navClass = "nav-panel is-static") { SiteText.of(it).projectPath(slug) }
    }

    fun appendLegalHeader(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        text: SiteText,
        document: LegalDocument,
    ) {
        append(builder, personalInfo, text, homeLinks(text), navClass = "nav-panel is-static") { document.path(it) }
    }

    private fun homeLinks(text: SiteText): List<Pair<String, String>> {
        val home = text.homePath
        return listOf(
            text.navHome to home,
            text.navWork to "$home#big-projects",
            text.navAbout to "$home#about",
            text.navContact to "$home#contact",
        )
    }

    private fun append(
        builder: StringBuilder,
        personalInfo: PersonalInfo,
        text: SiteText,
        links: List<Pair<String, String>>,
        navClass: String,
        samePageIn: (SiteLocale) -> String,
    ) {
        builder.appendLine("    <header>")
        builder.appendLine("        <div class=\"header-left\">")
        builder.appendLine(
            "            <img src=\"/static/images/profile-avatar.jpg\" alt=\"Portrait of ${personalInfo.name}\" class=\"logo-badge\" width=\"40\" height=\"40\" loading=\"lazy\" decoding=\"async\">",
        )
        builder.appendLine("            <h2 class=\"header-title\">${personalInfo.name}</h2>")
        builder.appendLine("        </div>")
        builder.appendLine(
            "        <button class=\"nav-toggle\" type=\"button\" aria-label=\"${text.toggleNavigation}\" aria-expanded=\"false\" data-nav-toggle>",
        )
        repeat(3) { builder.appendLine("            <span class=\"nav-toggle-bar\"></span>") }
        builder.appendLine("        </button>")
        builder.appendLine("        <nav class=\"$navClass\" data-nav-panel>")
        builder.appendLine("            <div class=\"nav-links\">")
        links.forEach { (label, href) -> builder.appendLine("                <a class=\"nav-link\" href=\"$href\">$label</a>") }
        builder.appendLine("                <span class=\"lang-switch\">")
        SiteLocale.entries.forEach { locale ->
            val current = if (locale == text.locale) " aria-current=\"true\"" else ""
            builder.appendLine(
                "                    <a href=\"${samePageIn(
                    locale,
                )}\" lang=\"${locale.code}\" hreflang=\"${locale.code}\"$current>${locale.name}</a>",
            )
        }
        builder.appendLine("                </span>")
        builder.appendLine("            </div>")
        builder.appendLine("        </nav>")
        builder.appendLine("    </header>")
    }
}
