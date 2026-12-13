package com.personalwebsite.infrastructure.web.routing

import com.personalwebsite.application.website.WebsiteQueries
import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.SiteLocale
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.server.routing.routing
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertEquals

class RemovedProjectRoutesTest {
    private val queries =
        object : WebsiteQueries {
            override suspend fun renderHome(locale: SiteLocale) = "home"

            override suspend fun renderProject(
                slug: String,
                locale: SiteLocale,
            ) = "project"

            override suspend fun renderLegal(
                document: LegalDocument,
                locale: SiteLocale,
            ) = "${document.key}-${locale.code}"

            override fun renderError(message: String) = message
        }

    @Test
    fun removedProjectsRedirectPermanentlyToTheHomePage() =
        testApplication {
            application { routing { projectRoutes(queries) } }
            val client = createClient { followRedirects = false }
            mapOf(
                "/projects/little" to "/",
                "/projects/eleven" to "/",
                "/de/projects/little" to "/de/",
                "/de/projects/eleven" to "/de/",
            ).forEach { (from, to) ->
                val response = client.get(from)
                assertEquals(HttpStatusCode.MovedPermanently, response.status, from)
                assertEquals(to, response.headers[HttpHeaders.Location], from)
            }
        }

    @Test
    fun legalPagesAnswerOnTheirOwnAddresses() =
        testApplication {
            application { routing { legalRoutes(queries) } }
            mapOf(
                "/imprint" to "imprint-en",
                "/privacy" to "privacy-en",
                "/impressum" to "imprint-de",
                "/datenschutz" to "privacy-de",
            ).forEach { (path, body) ->
                assertEquals(body, client.get(path).bodyAsText(), path)
            }
        }
}
