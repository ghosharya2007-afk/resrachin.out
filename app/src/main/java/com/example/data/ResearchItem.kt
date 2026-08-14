package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "research_items")
data class ResearchItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val sourceUrl: String,
    val sourceUrlDisplay: String,
    val summary: String,
    val itemType: String = "PAPER", // PAPER, ARTICLE, REPO, VIDEO, PDF
    val topic: String,
    val tagsCsv: String,
    val isSaved: Boolean = true,
    val isRead: Boolean = false,
    val isBookmarked: Boolean = true,
    val authors: String = "Academic Consortium",
    val publishYear: String = "2023",
    val citationsCount: Int = 42,
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    fun getTags(): List<String> {
        return if (tagsCsv.isBlank()) emptyList() else tagsCsv.split(",").map { it.trim() }
    }
}
