package com.entrika101.data.model

import kotlinx.serialization.Serializable

@Serializable
data class GameConfig(
    val title: String,
    val subtitle: String,
    val factPoints: Int,
    val varWrongBonus: Int,
    val achievementBonus: Int,
    val adminBonus: Int,
    val playerName: String,
    val adminName: String,
    val soundEnabledByDefault: Boolean,
    val rewardAlways: Boolean,
    val rewardMessage: String,
    val finalNote: String,
    val credits: String,
    val narrator: Map<String, String> = emptyMap(),
    val producerNote: String = "",
    val creditLines: List<String> = emptyList()
)
