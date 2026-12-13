package com.personalwebsite.domain.repositories

import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.LegalPage
import com.personalwebsite.domain.entities.SiteLocale

interface LegalPageRepository {
    suspend fun getLegalPage(
        document: LegalDocument,
        locale: SiteLocale = SiteLocale.EN,
    ): LegalPage
}
