package com.personalwebsite.domain.repositories

import com.personalwebsite.domain.entities.SiteLocale
import com.personalwebsite.domain.entities.Skill

/**
 * Repository interface for skills
 */
interface SkillRepository {
    suspend fun getSkills(locale: SiteLocale = SiteLocale.EN): List<Skill>
}
