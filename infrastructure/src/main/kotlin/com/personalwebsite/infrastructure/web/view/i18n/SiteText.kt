@file:Suppress("ktlint:standard:max-line-length")

package com.personalwebsite.infrastructure.web.view.i18n

import com.personalwebsite.domain.entities.SiteLocale

/**
 * Fixed interface copy. No property has a default, so a language with a missing string does not compile.
 * Editable content (experience, skills, projects) lives in `content/` instead.
 */
data class SiteText(
    val locale: SiteLocale,
    val skipToContent: String,
    val navHome: String,
    val navWork: String,
    val navAbout: String,
    val navContact: String,
    val toggleNavigation: String,
    val heroTagline: String,
    val heroLead: String,
    val heroOpenTo: String,
    val cvLabel: String,
    val cvShortLabel: String,
    /** Link to the other language's CV, written in that language. */
    val otherCvLabel: String,
    val emailLabel: String,
    val imprintLabel: String,
    val privacyLabel: String,
    val emailMe: String,
    val proofLabel: String,
    val proof: List<Pair<String, String>>,
    val stackTitle: String,
    val stackColumns: List<Pair<String, List<String>>>,
    val featuredTitle: String,
    val featuredSubtitle: String,
    val explore: (String) -> String,
    val readCaseStudy: String,
    val earlierTitle: String,
    val earlierHint: String,
    val exploreProject: String,
    val aboutTitle: String,
    val experienceTitle: String,
    val skillsTitle: String,
    val educationTitle: String,
    val languagesTitle: String,
    val contactTitle: String,
    val contactLead: String,
    val linkedinDescription: String,
    val githubDescription: String,
    val emailDescription: String,
    val cvDescription: String,
    val highlightsTitle: String,
    val stackLabel: String,
    val metricsLabel: String,
    val linksLabel: String,
    val diagramLabel: String,
    val otherProjects: String,
    val welcomeTitle: String,
    val welcomeAction: String,
    val contactOptions: String,
    val companionNote: String,
    val builtWith: String,
) {
    /** Path of the home page in this language. */
    val homePath: String get() = if (locale == SiteLocale.EN) "/" else "${locale.pathPrefix}/"

    /** The CV in this language, listed first. */
    val cvPath: String get() = if (locale == SiteLocale.EN) CV_EN_PATH else CV_DE_PATH

    private val otherLocale: SiteLocale get() = if (locale == SiteLocale.EN) SiteLocale.DE else SiteLocale.EN

    val otherCvPath: String get() = if (locale == SiteLocale.EN) CV_DE_PATH else CV_EN_PATH

    /** ` hreflang="…" lang="…"` for the link to the other language's CV. */
    val otherCvAttributes: String get() = " hreflang=\"${otherLocale.code}\" lang=\"${otherLocale.code}\""

    fun projectPath(slug: String): String = "${locale.pathPrefix}/projects/$slug"

    /** ` lang="…"` for a block whose text is not in the page's language, otherwise nothing. */
    fun langAttribute(contentLocale: SiteLocale): String = if (contentLocale == locale) "" else " lang=\"${contentLocale.code}\""

    companion object {
        const val CV_EN_PATH = "/static/cv/Mohamed_ElSherbini_CV_EN.pdf"
        const val CV_DE_PATH = "/static/cv/Mohamed_ElSherbini_CV_DE.pdf"

        fun of(locale: SiteLocale): SiteText =
            when (locale) {
                SiteLocale.EN -> english
                SiteLocale.DE -> german
            }

        private val english =
            SiteText(
                locale = SiteLocale.EN,
                skipToContent = "Skip to content",
                navHome = "Home",
                navWork = "Work",
                navAbout = "About",
                navContact = "Contact",
                toggleNavigation = "Toggle navigation",
                heroTagline = "Kotlin · Mobile & Backend · Rapid Prototyping",
                heroLead = "I build Android and Kotlin Multiplatform apps and their backends, from the first prototype to the store release.",
                heroOpenTo = "Open to Senior Software / Android / Mobile roles · Augsburg, Munich or remote (Germany)",
                cvLabel = "Download CV",
                cvShortLabel = "CV",
                otherCvLabel = "Lebenslauf (DE)",
                emailLabel = "Email",
                imprintLabel = "Imprint",
                privacyLabel = "Privacy",
                emailMe = "Email me",
                proofLabel = "Key facts",
                proof =
                    listOf(
                        "10+ years" to "building in Kotlin & Java",
                        "−30% build time" to "at CHECK24 through module extraction",
                        "AlaBal" to "built alone, live on Google Play and the App Store",
                        "50,000+ installs" to "mRAK on Google Play",
                    ),
                stackTitle = "What I build with",
                stackColumns =
                    listOf(
                        "Mobile" to listOf("Android · Jetpack Compose", "Kotlin Multiplatform · SwiftUI", "MVVM · MVI · Clean Architecture"),
                        "Backend" to listOf("Ktor · Spring Boot", "REST APIs · PostgreSQL", "Firebase"),
                        "Web" to listOf("React · TypeScript", "Vite · Tailwind CSS", "Server-side HTML"),
                        "Delivery" to listOf("GitHub Actions · Jenkins", "Docker · Kubernetes · Cloud Run", "Automated testing"),
                    ),
                featuredTitle = "Featured projects",
                featuredSubtitle = "What I built and what I led",
                explore = { "Explore $it" },
                readCaseStudy = "Read case study",
                earlierTitle = "Earlier work",
                earlierHint = "Show apps, libraries and tools",
                exploreProject = "Explore project",
                aboutTitle = "About",
                experienceTitle = "Experience",
                skillsTitle = "Technical skills",
                educationTitle = "Education",
                languagesTitle = "Spoken languages",
                contactTitle = "Contact",
                contactLead = "I'm looking for Senior Software Engineer, Senior Android and Mobile Engineer roles in Augsburg, Munich or remote in Germany.",
                linkedinDescription = "Experience and roles",
                githubDescription = "Source code and projects",
                emailDescription = "The fastest way to reach me",
                cvDescription = "PDF",
                highlightsTitle = "Highlights",
                stackLabel = "Stack",
                metricsLabel = "Metrics",
                linksLabel = "Links",
                diagramLabel = "Module dependencies",
                otherProjects = "Other projects",
                welcomeTitle = "Hi, I’m Mohamed.",
                welcomeAction = "Explore my work",
                contactOptions = "Open contact options",
                companionNote = "No chat, microphone or online status.",
                builtWith = "Built with Kotlin & Ktor",
            )

        private val german =
            SiteText(
                locale = SiteLocale.DE,
                skipToContent = "Zum Inhalt springen",
                navHome = "Start",
                navWork = "Projekte",
                navAbout = "Über mich",
                navContact = "Kontakt",
                toggleNavigation = "Navigation ein- oder ausblenden",
                heroTagline = "Kotlin · Mobile & Backend · Rapid Prototyping",
                heroLead = "Ich entwickle Android- und Kotlin-Multiplatform-Apps samt Backends, vom ersten Prototyp bis zum Store-Release.",
                heroOpenTo = "Offen für Positionen als Senior Software / Android / Mobile Engineer · Augsburg, München oder remote (Deutschland)",
                cvLabel = "Lebenslauf herunterladen",
                cvShortLabel = "Lebenslauf",
                otherCvLabel = "CV (English)",
                emailLabel = "E-Mail",
                imprintLabel = "Impressum",
                privacyLabel = "Datenschutz",
                emailMe = "E-Mail schreiben",
                proofLabel = "Eckdaten",
                proof =
                    listOf(
                        "10+ Jahre" to "Entwicklung mit Kotlin & Java",
                        "−30 % Build-Zeit" to "bei CHECK24 durch Modul-Auslagerung",
                        "AlaBal" to "allein entwickelt, live bei Google Play und im App Store",
                        "50.000+ Installationen" to "mRAK bei Google Play",
                    ),
                stackTitle = "Womit ich entwickle",
                stackColumns =
                    listOf(
                        "Mobile" to listOf("Android · Jetpack Compose", "Kotlin Multiplatform · SwiftUI", "MVVM · MVI · Clean Architecture"),
                        "Backend" to listOf("Ktor · Spring Boot", "REST-APIs · PostgreSQL", "Firebase"),
                        "Web" to listOf("React · TypeScript", "Vite · Tailwind CSS", "Serverseitiges HTML"),
                        "Delivery" to listOf("GitHub Actions · Jenkins", "Docker · Kubernetes · Cloud Run", "Automatisierte Tests"),
                    ),
                featuredTitle = "Ausgewählte Projekte",
                featuredSubtitle = "Was ich gebaut und geleitet habe",
                explore = { "$it ansehen" },
                readCaseStudy = "Fallstudie lesen",
                earlierTitle = "Frühere Projekte",
                earlierHint = "Apps, Bibliotheken und Tools anzeigen",
                exploreProject = "Projekt ansehen",
                aboutTitle = "Über mich",
                experienceTitle = "Berufserfahrung",
                skillsTitle = "Technische Kenntnisse",
                educationTitle = "Ausbildung",
                languagesTitle = "Sprachen",
                contactTitle = "Kontakt",
                contactLead = "Ich bin offen für Positionen als Senior Software Engineer, Senior Android Engineer oder Mobile Engineer in Augsburg, München oder remote in Deutschland.",
                linkedinDescription = "Werdegang und Stationen",
                githubDescription = "Quellcode und Projekte",
                emailDescription = "Der schnellste Weg zu mir",
                cvDescription = "PDF",
                highlightsTitle = "Schwerpunkte",
                stackLabel = "Technologien",
                metricsLabel = "Kennzahlen",
                linksLabel = "Links",
                diagramLabel = "Modulabhängigkeiten",
                otherProjects = "Weitere Projekte",
                welcomeTitle = "Hallo, ich bin Mohamed.",
                welcomeAction = "Projekte ansehen",
                contactOptions = "Kontaktmöglichkeiten öffnen",
                companionNote = "Kein Chat, kein Mikrofon, kein Online-Status.",
                builtWith = "Entwickelt mit Kotlin & Ktor",
            )
    }
}
