package com.personalwebsite.infrastructure.web.routing

import com.google.gson.Gson
import com.personalwebsite.infrastructure.admin.AdminContentService
import com.personalwebsite.infrastructure.cache.InMemoryRenderCache
import com.personalwebsite.infrastructure.content.ContentLoader
import com.personalwebsite.infrastructure.web.view.i18n.SiteText
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.server.routing.routing
import io.ktor.server.testing.testApplication
import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals

class CvRoutesTest {
    @Test
    fun uploadedResumeReplacesTheEnglishCvDownload() =
        testApplication {
            val resumeDir = Files.createTempDirectory("resume")
            // A leftover from the single-CV days must not take over the new download.
            Files.writeString(resumeDir.resolve("Mohamed_ElSherbini_Resume.pdf"), "old")
            val gson = Gson()
            val contentDir = Files.createTempDirectory("content")
            val content = AdminContentService(gson, ContentLoader(gson), InMemoryRenderCache(), contentDir, resumeDir)
            application { routing { cvRoutes(content) } }

            content.replaceResume("new.pdf", "uploaded".toByteArray())

            assertEquals("uploaded", client.get(SiteText.CV_EN_PATH).bodyAsText())
        }
}
