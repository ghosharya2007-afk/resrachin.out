package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ResearchItemDao {
    @Query("SELECT * FROM research_items ORDER BY createdAt DESC")
    fun getAllFlow(): Flow<List<ResearchItem>>

    @Query("SELECT * FROM research_items WHERE isSaved = 1 ORDER BY createdAt DESC")
    fun getSavedItemsFlow(): Flow<List<ResearchItem>>

    @Query("SELECT * FROM research_items WHERE isSaved = 0 ORDER BY createdAt DESC")
    fun getWebItemsFlow(): Flow<List<ResearchItem>>

    @Query("SELECT * FROM research_items WHERE isSaved = 1 AND (title LIKE '%' || :query || '%' OR summary LIKE '%' || :query || '%' OR topic LIKE '%' || :query || '%' OR tagsCsv LIKE '%' || :query || '%') ORDER BY createdAt DESC")
    fun searchSavedFlow(query: String): Flow<List<ResearchItem>>

    @Query("SELECT * FROM research_items WHERE isSaved = 0 AND (title LIKE '%' || :query || '%' OR summary LIKE '%' || :query || '%' OR topic LIKE '%' || :query || '%' OR tagsCsv LIKE '%' || :query || '%') ORDER BY createdAt DESC")
    fun searchWebFlow(query: String): Flow<List<ResearchItem>>

    @Query("SELECT * FROM research_items WHERE topic = :topic ORDER BY createdAt DESC")
    fun getByTopicFlow(topic: String): Flow<List<ResearchItem>>

    @Query("SELECT * FROM research_items WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): ResearchItem?

    @Query("SELECT COUNT(*) FROM research_items")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: ResearchItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ResearchItem>)

    @Update
    suspend fun update(item: ResearchItem)

    @Query("DELETE FROM research_items WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("UPDATE research_items SET isBookmarked = NOT isBookmarked WHERE id = :id")
    suspend fun toggleBookmark(id: Long)

    @Query("UPDATE research_items SET isRead = NOT isRead WHERE id = :id")
    suspend fun toggleRead(id: Long)

    @Query("UPDATE research_items SET isSaved = 1 WHERE id = :id")
    suspend fun markAsSaved(id: Long)
}
