package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.ResearchItem
import com.example.data.ResearchRepository
import com.example.data.TopicCluster
import com.example.data.WeeklyDigestStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppScreen {
    SPLASH,
    DASHBOARD,
    SEARCH,
    TOPIC_MAP
}

enum class SearchTab {
    SAVED,
    WEB
}

class ResearchViewModel(private val repository: ResearchRepository) : ViewModel() {

    private val _currentScreen = MutableStateFlow(AppScreen.SPLASH)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchTab = MutableStateFlow(SearchTab.SAVED)
    val searchTab: StateFlow<SearchTab> = _searchTab.asStateFlow()

    private val _selectedTopicFilter = MutableStateFlow<String?>(null)
    val selectedTopicFilter: StateFlow<String?> = _selectedTopicFilter.asStateFlow()

    private val _selectedItemForDetail = MutableStateFlow<ResearchItem?>(null)
    val selectedItemForDetail: StateFlow<ResearchItem?> = _selectedItemForDetail.asStateFlow()

    private val _selectedTopicForDetail = MutableStateFlow<TopicCluster?>(null)
    val selectedTopicForDetail: StateFlow<TopicCluster?> = _selectedTopicForDetail.asStateFlow()

    private val _isAddSheetOpen = MutableStateFlow(false)
    val isAddSheetOpen: StateFlow<Boolean> = _isAddSheetOpen.asStateFlow()

    private val _isDigestDrawerOpen = MutableStateFlow(false)
    val isDigestDrawerOpen: StateFlow<Boolean> = _isDigestDrawerOpen.asStateFlow()

    // Base flows
    val allSavedItems: StateFlow<List<ResearchItem>> = repository.savedItemsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val topicClusters: StateFlow<List<TopicCluster>> = allSavedItems
        .combine(_selectedTopicFilter) { items, _ ->
            repository.computeTopicClusters(items)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val digestStats: StateFlow<WeeklyDigestStats> = allSavedItems
        .combine(_searchQuery) { items, _ ->
            repository.calculateDigestStats(items)
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            WeeklyDigestStats(0, 0, 0, "General", 0)
        )

    // Filtered items for Search tab
    val filteredSavedItems: StateFlow<List<ResearchItem>> = combine(
        allSavedItems,
        _searchQuery,
        _selectedTopicFilter
    ) { items, query, filter ->
        items.filter { item ->
            val matchesQuery = query.isBlank() ||
                item.title.contains(query, ignoreCase = true) ||
                item.summary.contains(query, ignoreCase = true) ||
                item.topic.contains(query, ignoreCase = true) ||
                item.tagsCsv.contains(query, ignoreCase = true)

            val matchesFilter = filter == null || item.topic.equals(filter, ignoreCase = true)
            matchesQuery && matchesFilter
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val webSearchResults: StateFlow<List<ResearchItem>> = repository.searchWeb("")
        .combine(_searchQuery) { webItems, query ->
            if (query.isBlank()) webItems
            else webItems.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.summary.contains(query, ignoreCase = true) ||
                it.tagsCsv.contains(query, ignoreCase = true)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSearchTab(tab: SearchTab) {
        _searchTab.value = tab
    }

    fun setTopicFilter(topic: String?) {
        _selectedTopicFilter.value = topic
    }

    fun selectItem(item: ResearchItem?) {
        _selectedItemForDetail.value = item
    }

    fun selectTopic(topic: TopicCluster?) {
        _selectedTopicForDetail.value = topic
    }

    fun setAddSheetOpen(isOpen: Boolean) {
        _isAddSheetOpen.value = isOpen
    }

    fun setDigestDrawerOpen(isOpen: Boolean) {
        _isDigestDrawerOpen.value = isOpen
    }

    fun toggleBookmark(id: Long) {
        viewModelScope.launch {
            repository.toggleBookmark(id)
            // update currently selected item if open
            _selectedItemForDetail.value?.let { current ->
                if (current.id == id) {
                    _selectedItemForDetail.value = current.copy(isBookmarked = !current.isBookmarked)
                }
            }
        }
    }

    fun toggleRead(id: Long) {
        viewModelScope.launch {
            repository.toggleRead(id)
            _selectedItemForDetail.value?.let { current ->
                if (current.id == id) {
                    _selectedItemForDetail.value = current.copy(isRead = !current.isRead)
                }
            }
        }
    }

    fun saveWebItemToInbox(item: ResearchItem) {
        viewModelScope.launch {
            repository.markAsSaved(item.id)
            _selectedItemForDetail.value = item.copy(isSaved = true)
        }
    }

    fun deleteItem(id: Long) {
        viewModelScope.launch {
            repository.deleteItem(id)
            if (_selectedItemForDetail.value?.id == id) {
                _selectedItemForDetail.value = null
            }
        }
    }

    fun addNewItem(input: String, notes: String, topic: String?) {
        viewModelScope.launch {
            repository.autoIngestItem(input, notes, topic)
            _isAddSheetOpen.value = false
        }
    }

    fun updateNotes(id: Long, newNotes: String) {
        viewModelScope.launch {
            val item = repository.getById(id)
            if (item != null) {
                val updated = item.copy(notes = newNotes)
                repository.updateItem(updated)
                _selectedItemForDetail.value = updated
            }
        }
    }
}

class ResearchViewModelFactory(private val repository: ResearchRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ResearchViewModel::class.java)) {
            return ResearchViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
