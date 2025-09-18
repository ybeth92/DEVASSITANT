package com.ybeth9.devassistant.domain.model

/**
 * Data class representing a Story with basic properties
 */
data class Story(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val estado: String
)

