package com.entrika101.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class TrollEventType {
    TWITTER, VAR, BREAKING_NEWS, AD_BREAK, FAMILY_COUNCIL, CALLBACK,
    ACHIEVEMENT, BONUS, ADMIN_BONUS, PERSONAL_CALLBACK, SCRIPT_OVERRIDE
}

data class Scene(
    val type: TrollEventType,
    val title: String,
    val message: String,
    val context: String = "",
    val posts: List<String> = emptyList(),
    val bonus: Int = 0,
    val skipLabel: String = "Geç"
)
