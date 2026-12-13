package com.personalwebsite.infrastructure.content

import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.LegalPage
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.repositories.LegalPageRepository

/** Legal page text from `content/legal.json` and `content/de/legal.json`. */
class LegalPageRepositoryImpl(
    private val contentLoader: ContentLoader,
) : LegalPageRepository {
    override suspend fun getLegalPage(
        document: LegalDocument,
        locale: SiteLocale,
    ): LegalPage {
        val pages: Map<String, LegalPage> = contentLoader.loadLocalized("legal.json", locale)
        return requireNotNull(pages[document.key]) { "No legal page '${document.key}' for ${locale.code}" }
    }
}
