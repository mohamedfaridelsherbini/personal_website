package com.personalwebsite.application.website

import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.SiteLocale

/**
 * Inbound port describing the website pages that can be rendered.
 * Infrastructure adapters (e.g., Ktor routes) depend on this abstraction.
 */
interface WebsiteQueries {
    suspend fun renderHome(locale: SiteLocale = SiteLocale.EN): String

    suspend fun renderProject(
        slug: String,
        locale: SiteLocale = SiteLocale.EN,
    ): String

    suspend fun renderLegal(
        document: LegalDocument,
        locale: SiteLocale = SiteLocale.EN,
    ): String

    fun renderError(
        message: String,
        locale: SiteLocale = SiteLocale.EN,
    ): String
}
