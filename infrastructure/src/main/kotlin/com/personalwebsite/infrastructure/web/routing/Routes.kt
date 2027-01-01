package com.personalwebsite.infrastructure.web.routing

import com.personalwebsite.application.website.WebsiteQueries
import com.personalwebsite.domain.usecases.GetPersonalProjectsUseCase
import com.personalwebsite.infrastructure.admin.AdminContentService
import com.personalwebsite.infrastructure.admin.AdminProjectService
import com.personalwebsite.infrastructure.web.auth.AdminAuth
import com.personalwebsite.infrastructure.web.auth.adminAuthRoutes
import com.personalwebsite.infrastructure.web.view.i18n.SiteText
import io.ktor.http.ContentType
import io.ktor.http.withCharset
import io.ktor.server.application.Application
import io.ktor.server.application.call
import io.ktor.server.http.content.staticFiles
import io.ktor.server.http.content.staticResources
import io.ktor.server.response.respondRedirect
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import java.nio.charset.StandardCharsets

internal val HtmlUtf8: ContentType = ContentType.Text.Html.withCharset(StandardCharsets.UTF_8)

fun Application.registerRoutes(
    websiteQueries: WebsiteQueries,
    adminContentService: AdminContentService,
    adminAuth: AdminAuth?,
    getPersonalProjectsUseCase: GetPersonalProjectsUseCase,
    siteBaseUrl: String,
) {
    routing {
        staticFiles("/static/files", adminContentService.resumeDirectory().toFile())
        // The old single-CV link is already out in the world.
        get("/static/files/Mohamed_ElSherbini_Resume.pdf") { call.respondRedirect(SiteText.CV_EN_PATH) }
        cvRoutes(adminContentService)
        staticResources("/static", "static")
        homeRoutes(websiteQueries)
        projectRoutes(websiteQueries)
        legalRoutes(websiteQueries)
        sitemapRoutes(
            getPersonalProjectsUseCase = getPersonalProjectsUseCase,
            siteBaseUrl = siteBaseUrl,
        )
        if (adminAuth != null) {
            adminAuthRoutes(adminAuth)
            adminRoutes(adminContentService, AdminProjectService(adminContentService))
        }
    }
}
