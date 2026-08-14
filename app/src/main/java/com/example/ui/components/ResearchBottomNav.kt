package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.AppScreen
import com.example.ui.theme.AccentTerracotta
import com.example.ui.theme.OnPrimary
import com.example.ui.theme.SurfaceContainer
import com.example.ui.theme.TextInk

@Composable
fun ResearchBottomNav(
    currentScreen: AppScreen,
    onNavigate: (AppScreen) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(SurfaceContainer)
            .navigationBarsPadding()
            .height(64.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tab 1: Dashboard
            BottomNavItem(
                icon = Icons.Default.GridView,
                contentDescription = "Dashboard",
                isSelected = currentScreen == AppScreen.DASHBOARD,
                testTag = "nav_dashboard",
                onClick = { onNavigate(AppScreen.DASHBOARD) }
            )

            // Tab 2: Search
            BottomNavItem(
                icon = Icons.Default.Search,
                contentDescription = "Search",
                isSelected = currentScreen == AppScreen.SEARCH,
                testTag = "nav_search",
                onClick = { onNavigate(AppScreen.SEARCH) }
            )

            // Tab 3: Topic Map
            BottomNavItem(
                icon = Icons.Default.Hub,
                contentDescription = "Topic Map",
                isSelected = currentScreen == AppScreen.TOPIC_MAP,
                testTag = "nav_topic_map",
                onClick = { onNavigate(AppScreen.TOPIC_MAP) }
            )

            // Tab 4: Add
            BottomNavItem(
                icon = Icons.Default.AddCircleOutline,
                contentDescription = "Add Research Item",
                isSelected = false,
                testTag = "nav_add_item",
                onClick = onAddClick
            )
        }
    }
}

@Composable
private fun BottomNavItem(
    icon: ImageVector,
    contentDescription: String,
    isSelected: Boolean,
    testTag: String,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = Modifier
            .size(52.dp)
            .testTag(testTag)
            .clip(CircleShape)
            .background(if (isSelected) AccentTerracotta else Color.Transparent)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(bounded = true, radius = 26.dp),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (isSelected) OnPrimary else TextInk.copy(alpha = 0.85f),
            modifier = Modifier.size(24.dp)
        )
    }
}
