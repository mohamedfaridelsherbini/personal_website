package com.personalwebsite.infrastructure.web.routing

import com.personalwebsite.application.website.WebsiteQueries
import com.personalwebsite.domain.entities.SiteLocale
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.call
import io.ktor.server.response.respondRedirect
import io.ktor.server.response.respondText
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import mu.KotlinLogging

private val logger = KotlinLogging.logger {}

/** Projects that were taken down; their old addresses go to the home page. */
private val removedProjects = listOf("little", "eleven")

fun Routing.projectRoutes(websiteQueries: WebsiteQueries) {
    SiteLocale.entries.forEach { locale -> projectRoute(websiteQueries, locale) }
}

private fun Routing.projectRoute(
    websiteQueries: WebsiteQueries,
    locale: SiteLocale,
) {
    get("${locale.pathPrefix}/projects/{slug}") {
        val slug = call.parameters["slug"]

        if (slug.isNullOrBlank()) {
            call.respondText(websiteQueries.renderError("Missing project slug", locale), HtmlUtf8, HttpStatusCode.BadRequest)
            return@get
        }

        try {
            val html = websiteQueries.renderProject(slug, locale)
            call.respondText(html, HtmlUtf8)
        } catch (missing: NoSuchElementException) {
            if (slug in removedProjects) {
                call.respondRedirect("${locale.pathPrefix}/", permanent = true)
            } else {
                val errorHtml = websiteQueries.renderError("Project not found", locale)
                call.respondText(errorHtml, HtmlUtf8, HttpStatusCode.NotFound)
            }
        } catch (exception: Exception) {
            logger.error(exception) { "Failed to render project detail for $slug" }
            val errorHtml = websiteQueries.renderError("Failed to load project: ${exception.message}", locale)
            call.respondText(errorHtml, HtmlUtf8, HttpStatusCode.InternalServerError)
        }
    }
}
