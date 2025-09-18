package com.ybeth9.devassistant.domain.usecase

import com.ybeth9.devassistant.domain.model.Story
import com.ybeth9.devassistant.domain.repository.StoryRepository
import java.util.UUID

/**
 * Use case for creating a new story
 */
class CreateStoryUseCase(
    private val storyRepository: StoryRepository
) {
    
    /**
     * Creates a new story with the provided data
     * @param titulo The story title
     * @param descripcion The story description
     * @param estado The story status
     * @return The created story
     */
    suspend operator fun invoke(
        titulo: String,
        descripcion: String,
        estado: String = "pendiente"
    ): Result<Story> {
        return try {
            // Validate input parameters
            if (titulo.isBlank()) {
                return Result.failure(IllegalArgumentException("El título no puede estar vacío"))
            }
            
            if (descripcion.isBlank()) {
                return Result.failure(IllegalArgumentException("La descripción no puede estar vacía"))
            }
            
            // Generate unique ID
            val id = UUID.randomUUID().toString()
            
            // Create story object
            val story = Story(
                id = id,
                titulo = titulo.trim(),
                descripcion = descripcion.trim(),
                estado = estado.trim()
            )
            
            // Save to repository
            val createdStory = storyRepository.createStory(story)
            Result.success(createdStory)
            
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Creates a new story from a Story object
     * @param story The story to create (ID will be generated)
     * @return The created story
     */
    suspend operator fun invoke(story: Story): Result<Story> {
        return invoke(
            titulo = story.titulo,
            descripcion = story.descripcion,
            estado = story.estado
        )
    }
}
