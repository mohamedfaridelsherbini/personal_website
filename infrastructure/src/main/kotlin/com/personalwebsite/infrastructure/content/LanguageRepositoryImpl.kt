package com.personalwebsite.infrastructure.content

import com.personalwebsite.domain.entities.Language
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.repositories.LanguageRepository

/**
 * Loads languages from structured content.
 */
class LanguageRepositoryImpl(
    private val contentLoader: ContentLoader,
) : LanguageRepository {
    override suspend fun getLanguages(locale: SiteLocale): List<Language> = contentLoader.loadLocalized("languages.json", locale)
}
