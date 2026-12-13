package com.personalwebsite.infrastructure.web.routing

import com.personalwebsite.application.website.WebsiteQueries
import com.personalwebsite.domain.entities.SiteLocale
import io.ktor.http.HttpHeaders
import io.ktor.server.application.call
import io.ktor.server.request.header
import io.ktor.server.response.respondRedirect
import io.ktor.server.response.respondText
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get

/**
 * Where a first visit to "/" should be sent based on the browser's `Accept-Language`, or null to stay on
 * the English page. Currently never redirects: visitors choose with the EN | DE switcher.
 *
 * TODO(you): decide whether German browsers should land on "/de/". See the trade-offs before changing it:
 * someone who clicks "EN" on the German page must still be able to stay on "/".
 */
internal fun languageRedirect(acceptLanguage: String?): String? = null

fun Routing.homeRoutes(websiteQueries: WebsiteQueries) {
    get("/") {
        val redirect = languageRedirect(call.request.header(HttpHeaders.AcceptLanguage))
        if (redirect != null) {
            call.respondRedirect(redirect)
        } else {
            call.respondText(websiteQueries.renderHome(), HtmlUtf8)
        }
    }
    listOf("/de", "/de/").forEach { path ->
        get(path) {
            call.respondText(websiteQueries.renderHome(SiteLocale.DE), HtmlUtf8)
        }
    }
}
