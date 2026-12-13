package com.personalwebsite.domain.repositories

import com.personalwebsite.domain.entities.Education
import com.personalwebsite.domain.entities.SiteLocale

interface EducationRepository {
    suspend fun getEducation(locale: SiteLocale = SiteLocale.EN): List<Education>
}
