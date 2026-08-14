package com.example.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

data class TopicCluster(
    val id: String,
    val name: String,
    val count: Int,
    val colorHex: Long,
    val connectedTopicIds: List<String>,
    val relativeX: Float, // 0.0 to 1.0 on canvas
    val relativeY: Float, // 0.0 to 1.0 on canvas
    val description: String
)

data class WeeklyDigestStats(
    val totalSaved: Int,
    val readCount: Int,
    val unreadCount: Int,
    val topTopic: String,
    val readPercentage: Int
)

class ResearchRepository(private val dao: ResearchItemDao) {

    val savedItemsFlow: Flow<List<ResearchItem>> = dao.getSavedItemsFlow()
    val allItemsFlow: Flow<List<ResearchItem>> = dao.getAllFlow()

    fun searchSaved(query: String): Flow<List<ResearchItem>> {
        return if (query.isBlank()) {
            dao.getSavedItemsFlow()
        } else {
            dao.searchSavedFlow(query)
        }
    }

    fun searchWeb(query: String): Flow<List<ResearchItem>> {
        return if (query.isBlank()) {
            dao.getWebItemsFlow()
        } else {
            dao.searchWebFlow(query)
        }
    }

    fun getItemsByTopic(topic: String): Flow<List<ResearchItem>> {
        return dao.getByTopicFlow(topic)
    }

    suspend fun getById(id: Long): ResearchItem? = withContext(Dispatchers.IO) {
        dao.getById(id)
    }

    suspend fun saveItem(item: ResearchItem): Long = withContext(Dispatchers.IO) {
        dao.insert(item)
    }

    suspend fun toggleBookmark(id: Long) = withContext(Dispatchers.IO) {
        dao.toggleBookmark(id)
    }

    suspend fun toggleRead(id: Long) = withContext(Dispatchers.IO) {
        dao.toggleRead(id)
    }

    suspend fun markAsSaved(id: Long) = withContext(Dispatchers.IO) {
        dao.markAsSaved(id)
    }

    suspend fun deleteItem(id: Long) = withContext(Dispatchers.IO) {
        dao.deleteById(id)
    }

    suspend fun updateItem(item: ResearchItem) = withContext(Dispatchers.IO) {
        dao.update(item)
    }

    /**
     * Smart Auto-detection & clustering for new incoming URLs or research snippets
     */
    suspend fun autoIngestItem(
        urlOrTitle: String,
        customNotes: String = "",
        customTopic: String? = null
    ): Long = withContext(Dispatchers.IO) {
        val cleanInput = urlOrTitle.trim()
        val isUrl = cleanInput.startsWith("http://") || cleanInput.startsWith("https://") || cleanInput.startsWith("doi.org")

        val detectedType = when {
            cleanInput.contains("github.com", ignoreCase = true) -> "REPO"
            cleanInput.contains("youtube.com", ignoreCase = true) || cleanInput.contains("youtu.be", ignoreCase = true) -> "VIDEO"
            cleanInput.contains(".pdf", ignoreCase = true) || cleanInput.contains("arxiv.org", ignoreCase = true) -> "PDF"
            cleanInput.contains("doi.org", ignoreCase = true) || cleanInput.contains("nature.com", ignoreCase = true) || cleanInput.contains("acm.org", ignoreCase = true) -> "PAPER"
            cleanInput.contains("medium.com", ignoreCase = true) || cleanInput.contains("substack.com", ignoreCase = true) -> "ARTICLE"
            else -> "PAPER"
        }

        // Auto-assign Topic and Tags based on content
        val (assignedTopic, assignedTags) = when {
            customTopic != null && customTopic.isNotBlank() -> Pair(customTopic, "CUSTOM, INBOX")
            cleanInput.contains("design", true) || cleanInput.contains("ui", true) || cleanInput.contains("ux", true) || cleanInput.contains("interface", true) ->
                Pair("UX & Cognitive Load", "UX DESIGN, COGNITIVE PSYCH")
            cleanInput.contains("attention", true) || cleanInput.contains("focus", true) || cleanInput.contains("restoration", true) || cleanInput.contains("nature", true) ->
                Pair("Attention Restoration", "ATTENTION, ENVIRONMENTAL PSYCH")
            cleanInput.contains("type", true) || cleanInput.contains("font", true) || cleanInput.contains("reading", true) || cleanInput.contains("hci", true) ->
                Pair("HCI & Typography", "TYPOGRAPHY, READING SPEED")
            cleanInput.contains("graph", true) || cleanInput.contains("spatial", true) || cleanInput.contains("vector", true) || cleanInput.contains("latent", true) || cleanInput.contains("cluster", true) ->
                Pair("Cognitive Cartography", "KNOWLEDGE GRAPH, MACHINE LEARNING")
            else -> Pair("UX & Cognitive Load", "RESEARCH, SCHOLARLY")
        }

        val displayUrl = if (isUrl) {
            cleanInput.removePrefix("https://").removePrefix("http://").take(40)
        } else {
            "doi.org/10.1016/inbox.${System.currentTimeMillis() % 10000}"
        }

        val fullUrl = if (isUrl) cleanInput else "https://$displayUrl"

        val generatedTitle = if (isUrl) {
            "Curated Research: ${cleanInput.substringAfterLast("/").take(50).replace("-", " ").capitalize()}"
        } else {
            cleanInput
        }

        val summary = "Auto-extracted scholarly summary for '$generatedTitle'. Analyzed topic context '$assignedTopic' with key thematic focus on $assignedTags."

        val newItem = ResearchItem(
            title = generatedTitle,
            sourceUrl = fullUrl,
            sourceUrlDisplay = displayUrl,
            summary = summary,
            itemType = detectedType,
            topic = assignedTopic,
            tagsCsv = assignedTags,
            isSaved = true,
            isRead = false,
            isBookmarked = true,
            authors = "Inbox Ingest",
            publishYear = "2024",
            citationsCount = (10..150).random(),
            notes = customNotes,
            createdAt = System.currentTimeMillis()
        )

        dao.insert(newItem)
    }

    /**
     * Topic clusters computed from saved items for the interactive Topic Map
     */
    fun computeTopicClusters(items: List<ResearchItem>): List<TopicCluster> {
        val topicsMap = items.groupBy { it.topic }
        
        val defaultTopics = listOf(
            Triple("UX & Cognitive Load", 0xFFBD5B39, Pair(0.30f, 0.42f)), // Terracotta
            Triple("Attention Restoration", 0xFF8DAA91, Pair(0.68f, 0.65f)), // Sage
            Triple("HCI & Typography", 0xFFD4A373, Pair(0.72f, 0.32f)), // Gold
            Triple("Cognitive Cartography", 0xFF7DA0B1, Pair(0.38f, 0.72f)) // Blue
        )

        return defaultTopics.mapIndexed { index, (topicName, colorHex, coords) ->
            val count = topicsMap[topicName]?.size ?: 0
            // Connections to create the ResearchRabbit graph network
            val connections = when (index) {
                0 -> listOf("HCI & Typography", "Cognitive Cartography")
                1 -> listOf("UX & Cognitive Load", "Cognitive Cartography")
                2 -> listOf("UX & Cognitive Load")
                3 -> listOf("UX & Cognitive Load", "Attention Restoration")
                else -> emptyList()
            }
            TopicCluster(
                id = topicName,
                name = topicName,
                count = if (count > 0) count else 1,
                colorHex = colorHex,
                connectedTopicIds = connections,
                relativeX = coords.first,
                relativeY = coords.second,
                description = when (topicName) {
                    "UX & Cognitive Load" -> "Cognitive friction, minimalist UI layout, visual hierarchies, and learning retention."
                    "Attention Restoration" -> "Environmental psychology, soft fascination, focus recovery, and micro-rest intervals."
                    "HCI & Typography" -> "Font legibility, serif vs sans-serif readability, optical tracking on modern displays."
                    "Cognitive Cartography" -> "Spatial information synthesis, associative semantic graphs, and memory palaces."
                    else -> "Curated research collection."
                }
            )
        }
    }

    fun calculateDigestStats(items: List<ResearchItem>): WeeklyDigestStats {
        val total = items.size
        val read = items.count { it.isRead }
        val unread = total - read
        val topTopic = items.groupBy { it.topic }.maxByOrNull { it.value.size }?.key ?: "General"
        val pct = if (total > 0) (read * 100) / total else 0
        return WeeklyDigestStats(
            totalSaved = total,
            readCount = read,
            unreadCount = unread,
            topTopic = topTopic,
            readPercentage = pct
        )
    }
}
