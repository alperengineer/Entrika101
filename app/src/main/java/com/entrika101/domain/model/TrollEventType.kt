package com.entrika101.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class TrollEventType {
    TWITTER, VAR, BREAKING_NEWS, AD_BREAK, FAMILY_COUNCIL, CALLBACK,
    ACHIEVEMENT, BONUS, ADMIN_BONUS, PERSONAL_CALLBACK, SCRIPT_OVERRIDE
}

@Serializable
data class ChatLine(
    val sender: String? = null,
    val text: String,
    val time: String = "",
    val attachmentLabel: String = ""
) {
    val attachment get() = attachmentLabel.isNotEmpty()
}

data class Scene(
    val type: TrollEventType,
    val title: String,
    val message: String,
    val context: String = "",
    val posts: List<String> = emptyList(),
    val chatTitle: String = "",
    val chat: List<ChatLine> = emptyList(),
    val bonus: Int = 0,
    val skipLabel: String = "Geç"
)
