package com.personalwebsite.infrastructure.content

import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.entities.WorkExperience
import com.personalwebsite.domain.repositories.WorkExperienceRepository

/**
 * Work experience repository backed by structured content files.
 */
class WorkExperienceRepositoryImpl(
    private val contentLoader: ContentLoader,
) : WorkExperienceRepository {
    override suspend fun getWorkExperience(locale: SiteLocale): List<WorkExperience> =
        contentLoader.loadLocalized("work-experience.json", locale)
}
