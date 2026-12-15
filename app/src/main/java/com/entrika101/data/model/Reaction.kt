package com.entrika101.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Reaction(val message: String, val mediaId: String)
