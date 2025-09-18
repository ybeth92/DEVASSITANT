package com.ybeth9.devassistant.domain.repository

import com.ybeth9.devassistant.domain.model.Story

/**
 * Repository interface for Story CRUD operations
 */
interface StoryRepository {
    
    /**
     * Get all stories
     * @return List of all stories
     */
    suspend fun getAllStories(): List<Story>
    
    /**
     * Get a story by its ID
     * @param id The story ID
     * @return The story if found, null otherwise
     */
    suspend fun getStoryById(id: String): Story?
    
    /**
     * Create a new story
     * @param story The story to create
     * @return The created story with generated ID
     */
    suspend fun createStory(story: Story): Story
    
    /**
     * Update an existing story
     * @param story The story to update
     * @return The updated story
     */
    suspend fun updateStory(story: Story): Story
    
    /**
     * Delete a story by its ID
     * @param id The story ID to delete
     * @return true if deleted successfully, false otherwise
     */
    suspend fun deleteStory(id: String): Boolean
    
    /**
     * Get stories by status
     * @param estado The status to filter by
     * @return List of stories with the specified status
     */
    suspend fun getStoriesByStatus(estado: String): List<Story>
}
