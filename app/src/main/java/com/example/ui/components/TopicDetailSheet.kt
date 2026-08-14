package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ResearchItem
import com.example.data.TopicCluster
import com.example.ui.screens.ScholarlyPaperCard
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.OutlineVariant
import com.example.ui.theme.PrimaryTerracotta
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfacePaper
import com.example.ui.theme.TextInk

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicDetailSheet(
    topic: TopicCluster,
    items: List<ResearchItem>,
    sheetState: SheetState,
    onDismiss: () -> Unit,
    onItemClick: (ResearchItem) -> Unit,
    onToggleBookmark: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val topicItems = items.filter { it.topic.equals(topic.name, ignoreCase = true) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = SurfacePaper,
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(vertical = 12.dp)
                    .width(36.dp)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(OutlineVariant)
            )
        },
        modifier = modifier.testTag("topic_detail_sheet")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 36.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(Color(topic.colorHex))
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = topic.name,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = TextInk
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = Color(topic.colorHex).copy(alpha = 0.15f)
                ) {
                    Text(
                        text = "${topicItems.size} papers",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        color = Color(topic.colorHex),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = topic.description,
                fontFamily = FontFamily.SansSerif,
                fontSize = 13.5.sp,
                lineHeight = 20.sp,
                color = OnSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "PAPERS IN THIS CLUSTER",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 1.2.sp,
                color = OnSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (topicItems.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No saved papers in this topic yet",
                        fontFamily = FontFamily.Serif,
                        fontSize = 14.sp,
                        color = OnSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(topicItems, key = { it.id }) { item ->
                        ScholarlyPaperCard(
                            item = item,
                            onClick = {
                                onDismiss()
                                onItemClick(item)
                            },
                            onToggleBookmark = { onToggleBookmark(item.id) }
                        )
                    }
                }
            }
        }
    }
}
