package com.personalwebsite.infrastructure.content

import com.personalwebsite.domain.entities.Education
import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.repositories.EducationRepository
import mu.KotlinLogging

class EducationRepositoryImpl(
    private val contentLoader: ContentLoader,
) : EducationRepository {
    private val logger = KotlinLogging.logger {}

    override suspend fun getEducation(locale: SiteLocale): List<Education> {
        logger.info { "Loading education from content store" }
        val education: List<Education> = contentLoader.loadLocalized("education.json", locale)
        logger.debug { "Loaded ${education.size} education entries" }
        return education
    }
}
