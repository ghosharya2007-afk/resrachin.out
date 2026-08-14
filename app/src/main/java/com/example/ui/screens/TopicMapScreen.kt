package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ResearchItem
import com.example.data.TopicCluster
import com.example.ui.AppScreen
import com.example.ui.components.ScholarlyTopBar
import com.example.ui.theme.AccentTerracotta
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.PrimaryTerracotta
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfacePaper
import com.example.ui.theme.TextInk

@Composable
fun TopicMapScreen(
    topicClusters: List<TopicCluster>,
    allSavedItems: List<ResearchItem>,
    onSelectTopic: (TopicCluster) -> Unit,
    onOpenSearch: () -> Unit,
    onMenuClick: () -> Unit,
    onAvatarClick: () -> Unit,
    onItemClick: (ResearchItem) -> Unit,
    modifier: Modifier = Modifier
) {
    var isListView by remember { mutableStateOf(false) }

    // Dynamic drag offsets for nodes
    val nodeDragOffsets = remember { mutableStateMapOf<String, Offset>() }

    val infiniteTransition = rememberInfiniteTransition(label = "graphPulse")
    val pulseAnim by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
            .testTag("topic_map_screen")
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Bar
            ScholarlyTopBar(
                onMenuClick = onMenuClick,
                onSearchClick = onOpenSearch,
                onAvatarClick = onAvatarClick,
                title = "ResearchInbox"
            )

            if (isListView) {
                // Topic Matrix / Collections List View
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    contentPadding = PaddingValues(top = 12.dp, bottom = 84.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Text(
                            text = "TOPIC COLLECTIONS",
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            letterSpacing = 1.2.sp,
                            color = OnSurfaceVariant
                        )
                    }

                    items(topicClusters) { cluster ->
                        val clusterItems = allSavedItems.filter { it.topic.equals(cluster.name, ignoreCase = true) }
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onSelectTopic(cluster) }
                                .testTag("topic_matrix_card_${cluster.id.replace(" ", "_")}"),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = SurfacePaper),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Column(modifier = Modifier.padding(18.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(12.dp)
                                                .clip(CircleShape)
                                                .background(Color(cluster.colorHex))
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = cluster.name,
                                            fontFamily = FontFamily.Serif,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 17.sp,
                                            color = TextInk
                                        )
                                    }

                                    Surface(
                                        shape = CircleShape,
                                        color = Color(cluster.colorHex).copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = "${clusterItems.size} papers",
                                            fontFamily = FontFamily.SansSerif,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color(cluster.colorHex),
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = cluster.description,
                                    fontFamily = FontFamily.SansSerif,
                                    fontSize = 13.sp,
                                    color = OnSurfaceVariant
                                )
                            }
                        }
                    }
                }
            } else {
                // Interactive Research Network Graph Canvas (matching Image 9)
                BoxWithConstraints(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    val density = LocalDensity.current
                    val containerWidth = maxWidth
                    val containerHeight = maxHeight

                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(topicClusters) {
                                detectTapGestures { tapOffset ->
                                    val w = size.width
                                    val h = size.height

                                    // Find tapped node
                                    for (cluster in topicClusters) {
                                        val drag = nodeDragOffsets[cluster.id] ?: Offset.Zero
                                        val nodeX = cluster.relativeX * w + drag.x
                                        val nodeY = cluster.relativeY * h + drag.y
                                        val nodeRadius = 32f + cluster.count * 6f

                                        val dist = (tapOffset - Offset(nodeX, nodeY)).getDistance()
                                        if (dist <= nodeRadius + 24f) {
                                            onSelectTopic(cluster)
                                            break
                                        }
                                    }
                                }
                            }
                    ) {
                        val w = size.width
                        val h = size.height

                        // Calculate absolute coordinates
                        val nodePositions = topicClusters.associate { cluster ->
                            val drag = nodeDragOffsets[cluster.id] ?: Offset.Zero
                            val nx = cluster.relativeX * w + drag.x
                            val ny = cluster.relativeY * h + drag.y
                            cluster.id to Offset(nx, ny)
                        }

                        // Draw subtle connection lines between related topic clusters
                        val linePaintColor = TextInk.copy(alpha = 0.15f)

                        for (cluster in topicClusters) {
                            val p1 = nodePositions[cluster.id] ?: continue
                            for (targetId in cluster.connectedTopicIds) {
                                val p2 = nodePositions[targetId] ?: continue
                                drawLine(
                                    color = linePaintColor,
                                    start = p1,
                                    end = p2,
                                    strokeWidth = 1.8f,
                                    cap = StrokeCap.Round
                                )
                            }
                        }

                        // Draw organic node halo rings and circles
                        for (cluster in topicClusters) {
                            val pos = nodePositions[cluster.id] ?: continue
                            val baseRadius = (28f + (cluster.count.coerceAtLeast(1) * 7f)) * pulseAnim
                            val nodeColor = Color(cluster.colorHex)

                            // Outer ambient halo
                            drawCircle(
                                color = nodeColor.copy(alpha = 0.12f),
                                radius = baseRadius + 18f,
                                center = pos
                            )

                            // Inner halo
                            drawCircle(
                                color = nodeColor.copy(alpha = 0.25f),
                                radius = baseRadius + 8f,
                                center = pos
                            )

                            // Main node circle
                            drawCircle(
                                color = nodeColor,
                                radius = baseRadius,
                                center = pos
                            )

                            // Inner glow dot
                            drawCircle(
                                color = Color.White.copy(alpha = 0.85f),
                                radius = 4f,
                                center = Offset(pos.x - baseRadius * 0.3f, pos.y - baseRadius * 0.3f)
                            )
                        }
                    }

                    // Node Title Overlays (Floating typography around nodes)
                    topicClusters.forEach { cluster ->
                        val drag = nodeDragOffsets[cluster.id] ?: Offset.Zero
                        val dragXDp = with(density) { drag.x.toDp() }
                        val dragYDp = with(density) { drag.y.toDp() }

                        val leftDp = containerWidth * cluster.relativeX + dragXDp
                        val topDp = containerHeight * cluster.relativeY + dragYDp

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .padding(
                                    start = (leftDp - 60.dp).coerceAtLeast(8.dp),
                                    top = (topDp + 26.dp).coerceAtLeast(8.dp)
                                )
                                .clickable { onSelectTopic(cluster) }
                                .testTag("node_label_${cluster.id.replace(" ", "_")}")
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = SurfacePaper.copy(alpha = 0.92f),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    Color(cluster.colorHex).copy(alpha = 0.35f)
                                ),
                                shadowElevation = 2.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = cluster.name,
                                        fontFamily = FontFamily.Serif,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 12.sp,
                                        color = TextInk
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "(${cluster.count})",
                                        fontFamily = FontFamily.SansSerif,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(cluster.colorHex)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Floating Action / View Switch Button (bottom-right matching Image 9)
        FloatingActionButton(
            onClick = { isListView = !isListView },
            containerColor = SurfacePaper,
            contentColor = PrimaryTerracotta,
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 80.dp)
                .size(56.dp)
                .testTag("topic_view_toggle_fab")
        ) {
            Icon(
                imageVector = if (isListView) Icons.Default.Hub else Icons.Default.GridView,
                contentDescription = "Toggle Network / Matrix View",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
