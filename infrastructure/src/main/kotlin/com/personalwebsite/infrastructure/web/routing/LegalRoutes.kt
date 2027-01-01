package com.personalwebsite.infrastructure.web.routing

import com.personalwebsite.application.website.WebsiteQueries
import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.SiteLocale
import io.ktor.server.application.call
import io.ktor.server.response.respondText
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get

fun Routing.legalRoutes(websiteQueries: WebsiteQueries) {
    SiteLocale.entries.forEach { locale ->
        LegalDocument.entries.forEach { document ->
            get(document.path(locale)) {
                call.respondText(websiteQueries.renderLegal(document, locale), HtmlUtf8)
            }
        }
    }
}
