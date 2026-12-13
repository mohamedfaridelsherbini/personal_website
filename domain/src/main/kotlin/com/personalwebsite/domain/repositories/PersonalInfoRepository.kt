package com.personalwebsite.domain.repositories

import com.personalwebsite.domain.entities.PersonalInfo
import com.personalwebsite.domain.entities.SiteLocale

/**
 * Repository interface for personal information
 */
interface PersonalInfoRepository {
    suspend fun getPersonalInfo(locale: SiteLocale = SiteLocale.EN): PersonalInfo
}
