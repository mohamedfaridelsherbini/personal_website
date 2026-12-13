package com.personalwebsite.domain.repositories

import com.personalwebsite.domain.entities.Language
import com.personalwebsite.domain.entities.SiteLocale

/**
 * Repository interface for languages
 */
interface LanguageRepository {
    suspend fun getLanguages(locale: SiteLocale = SiteLocale.EN): List<Language>
}
