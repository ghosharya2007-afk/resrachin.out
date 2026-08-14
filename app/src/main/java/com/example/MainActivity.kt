package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.AppDatabase
import com.example.data.ResearchRepository
import com.example.ui.AppScreen
import com.example.ui.ResearchViewModel
import com.example.ui.ResearchViewModelFactory
import com.example.ui.SearchTab
import com.example.ui.components.AddItemSheet
import com.example.ui.components.DigestDrawer
import com.example.ui.components.ItemDetailSheet
import com.example.ui.components.ResearchBottomNav
import com.example.ui.components.TopicDetailSheet
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.TopicMapScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.SurfaceCanvas
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext, kotlinx.coroutines.GlobalScope)
        val repository = ResearchRepository(database.researchItemDao())
        val viewModel: ResearchViewModel by viewModels {
            ResearchViewModelFactory(repository)
        }

        setContent {
            MyApplicationTheme {
                ResearchInboxApp(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResearchInboxApp(viewModel: ResearchViewModel) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchTab by viewModel.searchTab.collectAsStateWithLifecycle()
    val selectedTopicFilter by viewModel.selectedTopicFilter.collectAsStateWithLifecycle()
    val selectedItemForDetail by viewModel.selectedItemForDetail.collectAsStateWithLifecycle()
    val selectedTopicForDetail by viewModel.selectedTopicForDetail.collectAsStateWithLifecycle()
    val isAddSheetOpen by viewModel.isAddSheetOpen.collectAsStateWithLifecycle()
    val isDigestDrawerOpen by viewModel.isDigestDrawerOpen.collectAsStateWithLifecycle()

    val allSavedItems by viewModel.allSavedItems.collectAsStateWithLifecycle()
    val filteredSavedItems by viewModel.filteredSavedItems.collectAsStateWithLifecycle()
    val webSearchResults by viewModel.webSearchResults.collectAsStateWithLifecycle()
    val topicClusters by viewModel.topicClusters.collectAsStateWithLifecycle()
    val digestStats by viewModel.digestStats.collectAsStateWithLifecycle()

    val detailSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val topicSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val addSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val digestSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = SurfaceCanvas,
        bottomBar = {
            if (currentScreen != AppScreen.SPLASH) {
                ResearchBottomNav(
                    currentScreen = currentScreen,
                    onNavigate = { screen -> viewModel.navigateTo(screen) },
                    onAddClick = { viewModel.setAddSheetOpen(true) }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = if (currentScreen != AppScreen.SPLASH) innerPadding.calculateBottomPadding() else androidx.compose.ui.unit.Dp.Unspecified)
        ) {
            Crossfade(targetState = currentScreen, label = "screenTransition") { screen ->
                when (screen) {
                    AppScreen.SPLASH -> {
                        SplashScreen(
                            onContinue = {
                                viewModel.navigateTo(AppScreen.DASHBOARD)
                            }
                        )
                    }

                    AppScreen.DASHBOARD -> {
                        DashboardScreen(
                            onNavigate = { target -> viewModel.navigateTo(target) },
                            onOpenSearch = { query ->
                                viewModel.setSearchQuery(query)
                                viewModel.navigateTo(AppScreen.SEARCH)
                            },
                            onMenuClick = { viewModel.setDigestDrawerOpen(true) },
                            onAvatarClick = {
                                Toast.makeText(
                                    context,
                                    "Scholar Profile: ResearchInbox Active\n${allSavedItems.size} papers indexed",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                            onItemClick = { item -> viewModel.selectItem(item) },
                            savedItems = allSavedItems,
                            topicClusters = topicClusters,
                            digestStats = digestStats
                        )
                    }

                    AppScreen.SEARCH -> {
                        SearchScreen(
                            searchQuery = searchQuery,
                            onQueryChange = { q -> viewModel.setSearchQuery(q) },
                            searchTab = searchTab,
                            onTabSelect = { tab -> viewModel.setSearchTab(tab) },
                            selectedTopicFilter = selectedTopicFilter,
                            onTopicFilterSelect = { filter -> viewModel.setTopicFilter(filter) },
                            items = if (searchTab == SearchTab.SAVED) filteredSavedItems else webSearchResults,
                            onItemClick = { item -> viewModel.selectItem(item) },
                            onToggleBookmark = { id -> viewModel.toggleBookmark(id) }
                        )
                    }

                    AppScreen.TOPIC_MAP -> {
                        TopicMapScreen(
                            topicClusters = topicClusters,
                            allSavedItems = allSavedItems,
                            onSelectTopic = { topic -> viewModel.selectTopic(topic) },
                            onOpenSearch = { viewModel.navigateTo(AppScreen.SEARCH) },
                            onMenuClick = { viewModel.setDigestDrawerOpen(true) },
                            onAvatarClick = {
                                Toast.makeText(
                                    context,
                                    "Knowledge Network: ${topicClusters.size} active topic clusters",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                            onItemClick = { item -> viewModel.selectItem(item) }
                        )
                    }
                }
            }
        }

        // Paper Detail Sheet
        selectedItemForDetail?.let { item ->
            ItemDetailSheet(
                item = item,
                sheetState = detailSheetState,
                onDismiss = { viewModel.selectItem(null) },
                onToggleBookmark = { viewModel.toggleBookmark(item.id) },
                onToggleRead = { viewModel.toggleRead(item.id) },
                onDelete = {
                    viewModel.deleteItem(item.id)
                    Toast.makeText(context, "Item removed from inbox", Toast.LENGTH_SHORT).show()
                },
                onSaveNotes = { newNotes -> viewModel.updateNotes(item.id, newNotes) },
                onSaveToInbox = if (!item.isSaved) {
                    {
                        viewModel.saveWebItemToInbox(item)
                        Toast.makeText(context, "Saved to inbox!", Toast.LENGTH_SHORT).show()
                    }
                } else null
            )
        }

        // Topic Detail Sheet (when tapping a node on Topic Map)
        selectedTopicForDetail?.let { topic ->
            TopicDetailSheet(
                topic = topic,
                items = allSavedItems,
                sheetState = topicSheetState,
                onDismiss = { viewModel.selectTopic(null) },
                onItemClick = { item -> viewModel.selectItem(item) },
                onToggleBookmark = { id -> viewModel.toggleBookmark(id) }
            )
        }

        // Add Item Sheet
        if (isAddSheetOpen) {
            AddItemSheet(
                sheetState = addSheetState,
                onDismiss = { viewModel.setAddSheetOpen(false) },
                onSaveItem = { input, notes, topic ->
                    viewModel.addNewItem(input, notes, topic)
                    Toast.makeText(context, "Item clustered and added to inbox", Toast.LENGTH_SHORT).show()
                }
            )
        }

        // Weekly Digest Drawer
        if (isDigestDrawerOpen) {
            DigestDrawer(
                digestStats = digestStats,
                savedItems = allSavedItems,
                topicClusters = topicClusters,
                sheetState = digestSheetState,
                onDismiss = { viewModel.setDigestDrawerOpen(false) },
                onItemClick = { item -> viewModel.selectItem(item) },
                onToggleRead = { id -> viewModel.toggleRead(id) }
            )
        }
    }
}

