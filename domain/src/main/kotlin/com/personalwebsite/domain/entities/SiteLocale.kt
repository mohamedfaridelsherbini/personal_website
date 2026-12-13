package com.personalwebsite.domain.entities

/**
 * Languages the site is published in. [pathPrefix] is prepended to page URLs.
 */
enum class SiteLocale(
    val code: String,
    val pathPrefix: String,
) {
    EN("en", ""),
    DE("de", "/de"),
}
