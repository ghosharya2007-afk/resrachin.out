package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Link
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AccentTerracotta
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.OutlineVariant
import com.example.ui.theme.PrimaryTerracotta
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfacePaper
import com.example.ui.theme.TextInk

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemSheet(
    sheetState: SheetState,
    onDismiss: () -> Unit,
    onSaveItem: (input: String, notes: String, topic: String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var inputUrlOrTitle by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var selectedTopic by remember { mutableStateOf<String?>(null) }

    val topicOptions = listOf(
        null to "Auto-Cluster (AI)",
        "UX & Cognitive Load" to "UX & Cognitive",
        "Attention Restoration" to "Attention Theory",
        "HCI & Typography" to "Typography",
        "Cognitive Cartography" to "Knowledge Graphs"
    )

    val quickExamples = listOf(
        "doi.org/10.1145/3544548.3581561" to "ACM Paper",
        "https://arxiv.org/abs/2402.01234" to "arXiv Preprint",
        "https://nature.com/articles/s41586-024-001" to "Nature Bio",
        "https://github.com/academic/research-tools" to "GitHub Repo"
    )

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
        modifier = modifier.testTag("add_item_sheet")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 40.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.BookmarkAdd,
                    contentDescription = null,
                    tint = PrimaryTerracotta,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Save to ResearchInbox",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = TextInk
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Accepts shared URLs, paper DOIs, PDFs, tweets, and repository links.",
                fontFamily = FontFamily.SansSerif,
                fontSize = 13.sp,
                color = OnSurfaceVariant
            )

            Spacer(modifier = Modifier.height(18.dp))

            // URL / Title input
            Text(
                text = "URL OR DOI",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                color = OnSurfaceVariant
            )

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = inputUrlOrTitle,
                onValueChange = { inputUrlOrTitle = it },
                placeholder = {
                    Text(
                        text = "e.g. doi.org/10.1016/... or https://arxiv.org/...",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 14.sp,
                        color = TextInk.copy(alpha = 0.4f)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Link,
                        contentDescription = "Link",
                        tint = PrimaryTerracotta
                    )
                },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceCanvas,
                    unfocusedContainerColor = SurfaceCanvas,
                    focusedBorderColor = PrimaryTerracotta,
                    unfocusedBorderColor = OutlineVariant.copy(alpha = 0.5f),
                    focusedTextColor = TextInk,
                    unfocusedTextColor = TextInk
                ),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("add_item_url_input")
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Quick Example Chips
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(quickExamples) { (url, label) ->
                    Surface(
                        shape = CircleShape,
                        color = SurfaceCanvas,
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { inputUrlOrTitle = url }
                    ) {
                        Text(
                            text = "+ $label",
                            fontFamily = FontFamily.SansSerif,
                            fontSize = 11.sp,
                            color = PrimaryTerracotta,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Topic Assignment
            Text(
                text = "TOPIC CLUSTERING",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                color = OnSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(topicOptions) { (topicKey, label) ->
                    val isSelected = selectedTopic == topicKey
                    Surface(
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { selectedTopic = topicKey },
                        shape = CircleShape,
                        color = if (isSelected) AccentTerracotta else SurfaceCanvas,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) AccentTerracotta else OutlineVariant.copy(alpha = 0.5f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (topicKey == null) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    tint = if (isSelected) Color.White else PrimaryTerracotta,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                            }
                            Text(
                                text = label,
                                fontFamily = FontFamily.SansSerif,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                fontSize = 12.sp,
                                color = if (isSelected) Color.White else TextInk
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Optional Personal Notes
            Text(
                text = "INITIAL NOTES (OPTIONAL)",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                color = OnSurfaceVariant
            )

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                placeholder = {
                    Text(
                        text = "Why are you saving this? Key questions to answer...",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 13.sp,
                        color = TextInk.copy(alpha = 0.4f)
                    )
                },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceCanvas,
                    unfocusedContainerColor = SurfaceCanvas,
                    focusedBorderColor = PrimaryTerracotta,
                    unfocusedBorderColor = OutlineVariant.copy(alpha = 0.5f),
                    focusedTextColor = TextInk,
                    unfocusedTextColor = TextInk
                ),
                minLines = 2,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("add_item_notes_input")
            )

            Spacer(modifier = Modifier.height(26.dp))

            Button(
                onClick = {
                    if (inputUrlOrTitle.isNotBlank()) {
                        onSaveItem(inputUrlOrTitle, notes, selectedTopic)
                    }
                },
                enabled = inputUrlOrTitle.isNotBlank(),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryTerracotta,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("save_and_cluster_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Save & Auto-Cluster",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}
