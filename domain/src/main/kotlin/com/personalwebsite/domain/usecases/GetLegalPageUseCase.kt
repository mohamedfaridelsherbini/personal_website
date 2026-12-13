package com.personalwebsite.domain.usecases

import com.personalwebsite.domain.entities.LegalDocument
import com.personalwebsite.domain.entities.LegalPage
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.repositories.LegalPageRepository

class GetLegalPageUseCase(private val legalPageRepository: LegalPageRepository) {
    suspend operator fun invoke(
        document: LegalDocument,
        locale: SiteLocale = SiteLocale.EN,
    ): LegalPage {
        return legalPageRepository.getLegalPage(document, locale)
    }
}
