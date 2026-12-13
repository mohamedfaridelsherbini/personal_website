package com.personalwebsite.infrastructure.web.routing

import com.personalwebsite.infrastructure.admin.AdminContentService
import com.personalwebsite.infrastructure.web.view.i18n.SiteText
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.call
import io.ktor.server.http.content.resolveResource
import io.ktor.server.response.respond
import io.ktor.server.response.respondFile
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import java.nio.file.Files

/** The English CV is the admin's upload when there is one, otherwise the copy bundled with the app. */
internal fun Route.cvRoutes(adminContentService: AdminContentService) {
    get(SiteText.CV_EN_PATH) {
        val uploaded = adminContentService.resumeTargetPath()
        if (Files.exists(uploaded)) {
            call.respondFile(uploaded.toFile())
        } else {
            val bundled = call.resolveResource(SiteText.CV_EN_PATH.removePrefix("/"))
            if (bundled != null) call.respond(bundled) else call.respond(HttpStatusCode.NotFound)
        }
    }
}
