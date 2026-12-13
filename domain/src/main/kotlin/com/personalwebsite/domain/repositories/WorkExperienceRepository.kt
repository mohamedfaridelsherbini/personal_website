package com.personalwebsite.domain.repositories

import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.entities.WorkExperience

/**
 * Repository interface for work experience
 */
interface WorkExperienceRepository {
    suspend fun getWorkExperience(locale: SiteLocale = SiteLocale.EN): List<WorkExperience>
}
