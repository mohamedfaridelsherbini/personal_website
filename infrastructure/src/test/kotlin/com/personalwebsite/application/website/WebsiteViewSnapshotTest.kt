package com.personalwebsite.application.website

import com.google.gson.Gson
import com.google.gson.JsonObject
import com.personalwebsite.application.website.ports.RenderCache
import com.personalwebsite.application.website.ports.WebsiteView
import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.usecases.GetEducationUseCase
import com.personalwebsite.domain.usecases.GetLanguagesUseCase
import com.personalwebsite.domain.usecases.GetLegalPageUseCase
import com.personalwebsite.domain.usecases.GetPersonalInfoUseCase
import com.personalwebsite.domain.usecases.GetPersonalProjectsUseCase
import com.personalwebsite.domain.usecases.GetSkillsUseCase
import com.personalwebsite.domain.usecases.GetWorkExperienceUseCase
import com.personalwebsite.infrastructure.cache.InMemoryRenderCache
import com.personalwebsite.infrastructure.content.ContentLoader
import com.personalwebsite.infrastructure.content.EducationRepositoryImpl
import com.personalwebsite.infrastructure.content.LanguageRepositoryImpl
import com.personalwebsite.infrastructure.content.LegalPageRepositoryImpl
import com.personalwebsite.infrastructure.content.PersonalInfoRepositoryImpl
import com.personalwebsite.infrastructure.content.PersonalProjectRepositoryImpl
import com.personalwebsite.infrastructure.content.SkillRepositoryImpl
import com.personalwebsite.infrastructure.content.WorkExperienceRepositoryImpl
import com.personalwebsite.infrastructure.web.view.HtmlWebsiteView
import com.personalwebsite.infrastructure.web.view.i18n.SiteText
import kotlinx.coroutines.runBlocking
import java.nio.file.Path
import kotlin.io.path.createDirectories
import kotlin.io.path.exists
import kotlin.io.path.readText
import kotlin.io.path.writeText
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class WebsiteViewSnapshotTest {
    private lateinit var websiteView: WebsiteView
    private lateinit var renderCache: RenderCache
    private lateinit var websiteQueries: WebsiteQueries

    @BeforeTest
    fun setUp() {
        val gson = Gson()
        val loader = ContentLoader(gson)

        val personalInfoRepository = PersonalInfoRepositoryImpl(loader)
        val skillRepository = SkillRepositoryImpl(loader)
        val workRepository = WorkExperienceRepositoryImpl(loader)
        val projectRepository = PersonalProjectRepositoryImpl(loader)
        val languageRepository = LanguageRepositoryImpl(loader)
        val educationRepository = EducationRepositoryImpl(loader)

        val getPersonalInfo = GetPersonalInfoUseCase(personalInfoRepository)
        val getSkills = GetSkillsUseCase(skillRepository)
        val getWork = GetWorkExperienceUseCase(workRepository)
        val getProjects = GetPersonalProjectsUseCase(projectRepository)
        val getLanguages = GetLanguagesUseCase(languageRepository)
        val getEducation = GetEducationUseCase(educationRepository)

        websiteView = HtmlWebsiteView()
        renderCache = InMemoryRenderCache()
        websiteQueries =
            WebsiteService(
                getPersonalInfoUseCase = getPersonalInfo,
                getSkillsUseCase = getSkills,
                getWorkExperienceUseCase = getWork,
                getPersonalProjectsUseCase = getProjects,
                getLanguagesUseCase = getLanguages,
                getEducationUseCase = getEducation,
                getLegalPageUseCase = GetLegalPageUseCase(LegalPageRepositoryImpl(loader)),
                websiteView = websiteView,
                renderCache = renderCache,
            )
    }

    @Test
    fun homePageMatchesSnapshot() =
        runBlocking {
            renderCache.clear()
            val html = websiteQueries.renderHome()
            assertMatchesSnapshot("home", html)
        }

    @Test
    fun projectPageMatchesSnapshot() =
        runBlocking {
            renderCache.clear()
            val html = websiteQueries.renderProject("spl-fantasy")
            assertMatchesSnapshot("project-spl-fantasy", html)
        }

    @Test
    fun homePageShowsBigProjectsAndProfileLinks() =
        runBlocking {
            val html = websiteQueries.renderHome()
            listOf("AlaBal", "Eldaem", "What I build with", "github.com", "linkedin.com").forEach {
                assertTrue(html.contains(it), "$it should appear on the home page")
            }
            listOf("craftmind-agentic-ai", "familyhub").forEach {
                assertTrue(!html.contains("href=\"/projects/$it\""), "$it should not be linked from the home page")
            }
            assertTrue(html.contains("href=\"/projects/spl-fantasy\""))
            val order = listOf("id=\"big-projects\"", "id=\"personal-projects\"", "id=\"about\"", "id=\"skills\"", "id=\"contact\"")
            assertEquals(order, order.sortedBy { html.indexOf(it) }, "home sections should keep design order")
        }

    @Test
    fun germanHomeIsTranslatedAndLinksBothLanguages() =
        runBlocking {
            val html = websiteQueries.renderHome(SiteLocale.DE)
            listOf(
                "<html lang=\"de\">",
                "Berufserfahrung",
                "09/2022 – 08/2026",
                "href=\"/de/projects/check24-module-extraction\"",
                "hreflang=\"en\" href=\"https://www.mohamedfaridelsherbini.com/\"",
                "hreflang=\"de\" href=\"https://www.mohamedfaridelsherbini.com/de/\"",
            ).forEach { assertTrue(html.contains(it), "$it should appear on the German home page") }
        }

    @Test
    fun eachLanguageListsItsOwnCvFirstAndLinksBoth() =
        runBlocking {
            val english = websiteQueries.renderHome(SiteLocale.EN)
            val german = websiteQueries.renderHome(SiteLocale.DE)
            assertTrue(english.indexOf(SiteText.CV_EN_PATH) in 0 until english.indexOf(SiteText.CV_DE_PATH), "English home")
            assertTrue(german.indexOf(SiteText.CV_DE_PATH) in 0 until german.indexOf(SiteText.CV_EN_PATH), "German home")
        }

    @Test
    fun everyPageLinksTheLegalPagesOfItsLanguage() =
        runBlocking {
            SiteLocale.entries.forEach { locale ->
                val pages =
                    listOf(websiteQueries.renderHome(locale), websiteQueries.renderProject("alabal", locale)) +
                        LegalDocument.entries.map { websiteQueries.renderLegal(it, locale) }
                pages.forEach { html ->
                    LegalDocument.entries.forEach {
                        assertTrue(html.contains("href=\"${it.path(locale)}\""), "footer should link ${it.path(locale)}")
                    }
                }
            }
        }

    @Test
    fun germanCaseStudyIsTranslated() =
        runBlocking {
            val html = websiteQueries.renderProject("check24-module-extraction", SiteLocale.DE)
            listOf("Ausgangslage", "Abwägungen", "Ergebnis", "case-diagram", "Verdrahtung").forEach {
                assertTrue(html.contains(it), "$it should appear on the German case study")
            }
        }

    @Test
    fun untranslatedProjectsAreMarkedAsEnglishOnGermanPages() =
        runBlocking {
            val untranslated = websiteQueries.renderProject("greenhub", SiteLocale.DE)
            assertTrue(untranslated.contains("<h1 class=\"project-title\" lang=\"en\">"), "English title should be marked")
            val translated = websiteQueries.renderProject("alabal", SiteLocale.DE)
            assertTrue(translated.contains("<h1 class=\"project-title\">"), "German title should inherit the page language")
        }

    @Test
    fun structuredDataIsValidJson() =
        runBlocking {
            SiteLocale.entries.forEach { locale ->
                listOf(
                    websiteQueries.renderHome(locale) to "Person",
                    websiteQueries.renderProject("check24-module-extraction", locale) to "CreativeWork",
                ).forEach { (html, type) ->
                    val json = html.substringAfter("<script type=\"application/ld+json\">").substringBefore("</script>")
                    // getAdapter().fromJson is strict enough to reject stray backslashes, unlike JsonParser.
                    val data = Gson().getAdapter(JsonObject::class.java).fromJson(json)
                    assertEquals("https://schema.org", data["@context"].asString)
                    assertEquals(type, data["@type"].asString)
                }
            }
        }

    @Test
    fun errorPageLinksTheLegalPagesOfTheRequestLanguage() {
        val english = websiteQueries.renderError("Project not found", SiteLocale.EN)
        val german = websiteQueries.renderError("Project not found", SiteLocale.DE)
        assertTrue("href=\"/imprint\"" in english && "href=\"/privacy\"" in english)
        assertTrue("href=\"/impressum\"" in german && "href=\"/datenschutz\"" in german)
    }

    @Test
    fun noPageCarriesAPhoneNumber() =
        runBlocking {
            SiteLocale.entries.forEach { locale ->
                val html = websiteQueries.renderHome(locale)
                assertTrue("telephone" !in html && "tel:" !in html)
            }
        }

    @Test
    fun bothCvFilesAreBundled() {
        listOf(SiteText.CV_EN_PATH, SiteText.CV_DE_PATH).forEach { path ->
            // The test runs in `infrastructure/`; the files ship with the `bootstrap` resources.
            assertTrue(Path.of("../bootstrap/src/main/resources$path").exists(), "$path should exist")
        }
    }

    private fun assertMatchesSnapshot(
        name: String,
        content: String,
    ) {
        val snapshotDir = Path.of("src/test/resources/snapshots")
        snapshotDir.createDirectories()
        val snapshotFile = snapshotDir.resolve("$name.html")

        val updateSnapshots = System.getenv("UPDATE_SNAPSHOTS")?.toBoolean() == true

        if (!snapshotFile.exists() || updateSnapshots) {
            snapshotFile.writeText(content)
            if (updateSnapshots) {
                return
            }
            error("Snapshot for '$name' did not exist. Created it, please verify and re-run the tests.")
        }

        val expected = snapshotFile.readText()
        assertEquals(expected.trimEnd(), content.trimEnd(), "Snapshot mismatch for $name")
    }
}
