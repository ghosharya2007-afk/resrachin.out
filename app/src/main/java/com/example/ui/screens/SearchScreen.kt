package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ResearchItem
import com.example.ui.SearchTab
import com.example.ui.theme.AccentTerracotta
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.OutlineVariant
import com.example.ui.theme.PrimaryTerracotta
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfaceContainer
import com.example.ui.theme.SurfaceContainerHigh
import com.example.ui.theme.SurfacePaper
import com.example.ui.theme.TextInk

@Composable
fun SearchScreen(
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    searchTab: SearchTab,
    onTabSelect: (SearchTab) -> Unit,
    selectedTopicFilter: String?,
    onTopicFilterSelect: (String?) -> Unit,
    items: List<ResearchItem>,
    onItemClick: (ResearchItem) -> Unit,
    onToggleBookmark: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current

    val topics = listOf(
        null to "All",
        "UX & Cognitive Load" to "UX & Cognitive",
        "Attention Restoration" to "Attention",
        "HCI & Typography" to "Typography",
        "Cognitive Cartography" to "Knowledge Graph"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
            .statusBarsPadding()
            .testTag("search_screen")
    ) {
        // Top Tabs: SAVED / WEB
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TabHeaderItem(
                title = "SAVED",
                isSelected = searchTab == SearchTab.SAVED,
                testTag = "tab_saved",
                onClick = { onTabSelect(SearchTab.SAVED) }
            )

            Spacer(modifier = Modifier.width(36.dp))

            TabHeaderItem(
                title = "WEB",
                isSelected = searchTab == SearchTab.WEB,
                testTag = "tab_web",
                onClick = { onTabSelect(SearchTab.WEB) }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Search Input Bar (matching Image 7)
        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onQueryChange,
                placeholder = {
                    Text(
                        text = if (searchTab == SearchTab.SAVED) "Search your curated inbox..." else "Search open academic papers...",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 15.sp,
                        color = TextInk.copy(alpha = 0.5f)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = TextInk.copy(alpha = 0.65f),
                        modifier = Modifier.size(20.dp)
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { onQueryChange("") },
                            modifier = Modifier.size(20.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "Clear",
                                tint = OnSurfaceVariant
                            )
                        }
                    }
                },
                singleLine = true,
                shape = CircleShape,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfacePaper,
                    unfocusedContainerColor = SurfacePaper,
                    focusedBorderColor = PrimaryTerracotta,
                    unfocusedBorderColor = OutlineVariant.copy(alpha = 0.6f),
                    focusedTextColor = TextInk,
                    unfocusedTextColor = TextInk
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("search_text_input")
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Subtitle line
        Text(
            text = if (searchTab == SearchTab.SAVED) "Showing results from your saved collections" else "Showing results from open academic repositories",
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            color = OnSurfaceVariant,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Topic Filter Chips
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(topics) { (topicKey, label) ->
                val isSelected = selectedTopicFilter == topicKey
                Surface(
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onTopicFilterSelect(topicKey) }
                        .testTag("filter_chip_${label.replace(" ", "_")}"),
                    shape = CircleShape,
                    color = if (isSelected) AccentTerracotta else SurfacePaper,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) AccentTerracotta else OutlineVariant.copy(alpha = 0.5f)
                    )
                ) {
                    Text(
                        text = label,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        fontSize = 12.sp,
                        color = if (isSelected) Color.White else TextInk,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Papers List
        if (items.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (searchQuery.isBlank()) "No items saved yet" else "No research papers found matching '$searchQuery'",
                    fontFamily = FontFamily.Serif,
                    fontSize = 16.sp,
                    color = OnSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(items, key = { it.id }) { item ->
                    ScholarlyPaperCard(
                        item = item,
                        onClick = { onItemClick(item) },
                        onToggleBookmark = { onToggleBookmark(item.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TabHeaderItem(
    title: String,
    isSelected: Boolean,
    testTag: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = onClick)
            .testTag(testTag)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = title,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            letterSpacing = 1.2.sp,
            color = if (isSelected) PrimaryTerracotta else TextInk.copy(alpha = 0.5f)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Box(
            modifier = Modifier
                .width(44.dp)
                .height(2.dp)
                .background(if (isSelected) PrimaryTerracotta else Color.Transparent)
        )
    }
}

@Composable
fun ScholarlyPaperCard(
    item: ResearchItem,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag("paper_card_${item.id}"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = SurfacePaper),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Header: Title & Bookmark button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = item.title,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    color = TextInk,
                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier
                        .size(28.dp)
                        .testTag("bookmark_btn_${item.id}")
                ) {
                    Icon(
                        imageVector = if (item.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark",
                        tint = if (item.isBookmarked) PrimaryTerracotta else OnSurfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // DOI / URL Link row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Link,
                    contentDescription = "DOI Link",
                    tint = PrimaryTerracotta,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = item.sourceUrlDisplay,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 12.sp,
                    color = PrimaryTerracotta
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Abstract summary
            Text(
                text = item.summary,
                fontFamily = FontFamily.SansSerif,
                fontSize = 13.5.sp,
                lineHeight = 20.sp,
                color = OnSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tags row (matching Image 7: UX DESIGN, COGNITIVE PSYCH)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item.getTags().forEach { tag ->
                    PaperTagChip(tag = tag)
                }

                if (item.isRead) {
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "READ",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        letterSpacing = 1.sp,
                        color = Color(0xFF00676A)
                    )
                }
            }
        }
    }
}

@Composable
fun PaperTagChip(tag: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = SurfaceContainerHigh,
        modifier = Modifier.clip(RoundedCornerShape(8.dp))
    ) {
        Text(
            text = tag.uppercase(),
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 10.5.sp,
            letterSpacing = 0.6.sp,
            color = PrimaryTerracotta,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
