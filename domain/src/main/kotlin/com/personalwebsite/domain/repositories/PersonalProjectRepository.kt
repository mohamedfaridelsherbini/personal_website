package com.personalwebsite.domain.repositories

import com.personalwebsite.domain.entities.PersonalProject
import com.personalwebsite.domain.entities.SiteLocale

/**
 * Repository interface for personal projects
 */
interface PersonalProjectRepository {
    suspend fun getPersonalProjects(locale: SiteLocale = SiteLocale.EN): List<PersonalProject>
}
