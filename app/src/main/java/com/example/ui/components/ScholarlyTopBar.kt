package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AccentTerracotta
import com.example.ui.theme.PrimaryTerracotta
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfacePaper
import com.example.ui.theme.TextInk

@Composable
fun ScholarlyTopBar(
    onMenuClick: () -> Unit,
    onSearchClick: () -> Unit,
    onAvatarClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "ResearchInbox",
    showSearchIcon: Boolean = true
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onMenuClick,
            modifier = Modifier.testTag("menu_button")
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Open Topic Drawer",
                tint = PrimaryTerracotta
            )
        }

        Spacer(modifier = Modifier.width(4.dp))

        Text(
            text = title,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = PrimaryTerracotta,
            modifier = Modifier.weight(1f)
        )

        if (showSearchIcon) {
            IconButton(
                onClick = onSearchClick,
                modifier = Modifier.testTag("top_search_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = TextInk.copy(alpha = 0.75f)
                )
            }
        }

        Spacer(modifier = Modifier.width(4.dp))

        // Scholar Avatar
        ScholarAvatar(
            onClick = onAvatarClick,
            modifier = Modifier.testTag("profile_avatar_button")
        )
    }
}

@Composable
fun ScholarAvatar(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    sizeDp: Int = 36
) {
    Box(
        modifier = modifier
            .size(sizeDp.dp)
            .clip(CircleShape)
            .background(SurfacePaper)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(sizeDp.dp)) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h / 2f

            // Avatar background ring
            drawCircle(
                color = Color(0xFFE8E0D5),
                radius = w * 0.48f,
                center = Offset(cx, cy)
            )

            // Scholar illustration in avatar
            // Hair / head
            drawCircle(
                color = Color(0xFF2D2A26),
                radius = w * 0.28f,
                center = Offset(cx, cy - h * 0.08f)
            )
            // Face
            drawCircle(
                color = Color(0xFFF1DFD9),
                radius = w * 0.22f,
                center = Offset(cx, cy - h * 0.05f)
            )
            // Glasses
            drawCircle(
                color = Color(0xFF9A4121),
                radius = w * 0.07f,
                center = Offset(cx - w * 0.09f, cy - h * 0.06f)
            )
            drawCircle(
                color = Color(0xFF9A4121),
                radius = w * 0.07f,
                center = Offset(cx + w * 0.09f, cy - h * 0.06f)
            )
            drawLine(
                color = Color(0xFF9A4121),
                start = Offset(cx - w * 0.02f, cy - h * 0.06f),
                end = Offset(cx + w * 0.02f, cy - h * 0.06f),
                strokeWidth = 2f
            )

            // Collar / shoulders
            drawCircle(
                color = AccentTerracotta,
                radius = w * 0.35f,
                center = Offset(cx, cy + h * 0.46f)
            )
        }
    }
}
