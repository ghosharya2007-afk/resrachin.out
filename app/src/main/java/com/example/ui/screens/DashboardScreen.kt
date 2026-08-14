package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ResearchItem
import com.example.data.TopicCluster
import com.example.data.WeeklyDigestStats
import com.example.ui.AppScreen
import com.example.ui.components.ScholarlyTopBar
import com.example.ui.theme.AccentTerracotta
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.OutlineVariant
import com.example.ui.theme.PrimaryTerracotta
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfaceContainerLow
import com.example.ui.theme.SurfacePaper
import com.example.ui.theme.TextInk

@Composable
fun DashboardScreen(
    onNavigate: (AppScreen) -> Unit,
    onOpenSearch: (String) -> Unit,
    onMenuClick: () -> Unit,
    onAvatarClick: () -> Unit,
    onItemClick: (ResearchItem) -> Unit,
    savedItems: List<ResearchItem>,
    topicClusters: List<TopicCluster>,
    digestStats: WeeklyDigestStats,
    modifier: Modifier = Modifier
) {
    var isVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        isVisible = true
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
            .testTag("dashboard_screen")
    ) {
        // Top Bar
        ScholarlyTopBar(
            onMenuClick = onMenuClick,
            onSearchClick = { onNavigate(AppScreen.SEARCH) },
            onAvatarClick = onAvatarClick,
            showSearchIcon = false
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            AnimatedVisibility(
                visible = isVisible,
                enter = fadeIn() + slideInVertically { -20 }
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Academic Sanctuary",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 28.sp,
                        color = TextInk,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Distraction-free synthesis for research papers & ideas",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 14.sp,
                        color = OnSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Central Pill Search Bar (matching screenshot Image 5)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .shadow(elevation = 2.dp, shape = CircleShape, ambientColor = TextInk.copy(alpha = 0.08f))
                    .clip(CircleShape)
                    .border(1.dp, OutlineVariant.copy(alpha = 0.5f), CircleShape)
                    .clickable { onNavigate(AppScreen.SEARCH) }
                    .testTag("center_search_bar"),
                color = SurfacePaper,
                shape = CircleShape
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search icon",
                        tint = TextInk.copy(alpha = 0.6f),
                        modifier = Modifier.size(22.dp)
                    )

                    Spacer(modifier = Modifier.width(14.dp))

                    Text(
                        text = "Search your inbox or the web..",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 15.sp,
                        color = TextInk.copy(alpha = 0.55f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Quick Topic Shortcuts
            Text(
                text = "EXPLORE TOPIC CLUSTERS",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 1.2.sp,
                color = OnSurfaceVariant.copy(alpha = 0.8f),
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(end = 12.dp)
            ) {
                items(topicClusters) { cluster ->
                    TopicChip(
                        cluster = cluster,
                        onClick = {
                            onOpenSearch(cluster.name)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Knowledge Digest Summary Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { onMenuClick() }
                    .testTag("dashboard_digest_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfacePaper),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = "Digest icon",
                                tint = AccentTerracotta,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Weekly Knowledge Digest",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                                color = TextInk
                            )
                        }

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "View digest",
                            tint = OnSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StatMetric(
                            value = "${digestStats.totalSaved}",
                            label = "Curated",
                            icon = Icons.Default.Bookmark
                        )
                        StatMetric(
                            value = "${digestStats.unreadCount}",
                            label = "To Read",
                            icon = Icons.Default.MenuBook
                        )
                        StatMetric(
                            value = "${topicClusters.size}",
                            label = "Clusters",
                            icon = Icons.Default.AutoGraph
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Recent Curated Paper Snippet
            if (savedItems.isNotEmpty()) {
                val latest = savedItems.first()
                Text(
                    text = "LATEST IN INBOX",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    letterSpacing = 1.2.sp,
                    color = OnSurfaceVariant.copy(alpha = 0.8f),
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onItemClick(latest) }
                        .testTag("dashboard_latest_paper_card"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfacePaper),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = latest.title,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = TextInk,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = latest.sourceUrlDisplay,
                            fontFamily = FontFamily.SansSerif,
                            fontSize = 12.sp,
                            color = PrimaryTerracotta
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun TopicChip(
    cluster: TopicCluster,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = SurfacePaper,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(cluster.colorHex).copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(Color(cluster.colorHex))
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = cluster.name,
                fontFamily = FontFamily.SansSerif,
                fontSize = 13.sp,
                color = TextInk
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "(${cluster.count})",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.sp,
                color = OnSurfaceVariant
            )
        }
    }
}

@Composable
private fun StatMetric(
    value: String,
    label: String,
    icon: ImageVector
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = PrimaryTerracotta
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            color = OnSurfaceVariant
        )
    }
}
