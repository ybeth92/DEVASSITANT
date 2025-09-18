package com.ybeth9.devassistant.domain.model

/**
 * Data class representing a ChecklistItem with basic properties
 */
data class ChecklistItem(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val completado: Boolean,
    val prioridad: String
)
