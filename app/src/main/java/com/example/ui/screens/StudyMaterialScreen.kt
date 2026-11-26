package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.StudyMaterial
import com.example.model.StudySubject
import com.example.ui.SchoolUiState
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.CrispWhiteCard
import com.example.ui.components.EmptySearchState
import com.example.ui.components.SchoolLogoHeaderBar
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SoftBlueOutline
import com.example.ui.theme.UrgentRose
import com.example.ui.theme.UrgentRoseBg

@Composable
fun StudyMaterialScreen(
    uiState: SchoolUiState,
    onSelectSubject: (StudySubject) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleBookmarksOnly: () -> Unit,
    onToggleMaterialBookmark: (String) -> Unit,
    onOpenPdf: (StudyMaterial) -> Unit,
    onOpenSchoolInfo: () -> Unit,
    onOpenProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        SchoolLogoHeaderBar(
            onSchoolInfoClick = onOpenSchoolInfo,
            onProfileClick = onOpenProfile
        )

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 840.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Study Material & Notes",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = RoyalBlue,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Subject-wise PDFs for revision & practice",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            FilterChip(
                                selected = uiState.showBookmarkedNotesOnly,
                                onClick = onToggleBookmarksOnly,
                                label = { Text("Saved") },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Bookmark,
                                        contentDescription = "Filter saved PDFs",
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryBlue,
                                    selectedLabelColor = PureWhite,
                                    selectedLeadingIconColor = PureWhite
                                ),
                                modifier = Modifier.testTag("notes_saved_filter_chip")
                            )
                        }

                        OutlinedTextField(
                            value = uiState.notesSearchQuery,
                            onValueChange = onSearchChange,
                            placeholder = { Text("Search chapter, topic, or subject...") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = "Search study materials",
                                    tint = PrimaryBlue
                                )
                            },
                            trailingIcon = {
                                if (uiState.notesSearchQuery.isNotEmpty()) {
                                    IconButton(
                                        onClick = { onSearchChange("") },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Clear,
                                            contentDescription = "Clear search"
                                        )
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = PureWhite,
                                unfocusedContainerColor = PureWhite,
                                focusedBorderColor = PrimaryBlue,
                                unfocusedBorderColor = SoftBlueOutline
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("notes_search_input")
                        )

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(StudySubject.entries) { subject ->
                                val selected = subject == uiState.selectedSubject
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectSubject(subject) },
                                    label = { Text(subject.label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PrimaryBlue,
                                        selectedLabelColor = PureWhite
                                    ),
                                    modifier = Modifier.testTag("notes_subject_${subject.name.lowercase()}")
                                )
                            }
                        }
                    }
                }

                if (uiState.filteredMaterials.isEmpty()) {
                    item {
                        EmptySearchState(
                            title = "No study PDFs found",
                            subtitle = "Try switching subjects or turning off the Saved filter.",
                            icon = Icons.AutoMirrored.Rounded.MenuBook
                        )
                    }
                } else {
                    items(uiState.filteredMaterials, key = { it.id }) { material ->
                        val isSaved = material.id in uiState.bookmarkedMaterialIds
                        StudyMaterialCard(
                            material = material,
                            isSaved = isSaved,
                            onToggleBookmark = { onToggleMaterialBookmark(material.id) },
                            onOpenPdf = { onOpenPdf(material) }
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun StudyMaterialCard(
    material: StudyMaterial,
    isSaved: Boolean,
    onToggleBookmark: () -> Unit,
    onOpenPdf: () -> Unit
) {
    CrispWhiteCard(
        onClick = onOpenPdf,
        borderColor = SoftBlueOutline,
        modifier = Modifier.testTag("study_material_card_${material.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = UrgentRoseBg,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.size(46.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.PictureAsPdf,
                            contentDescription = "PDF Document",
                            tint = UrgentRose,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = SkyContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = material.subject.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = RoyalBlue,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = material.classRange,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = material.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                BookmarkIconButton(
                    isBookmarked = isSaved,
                    onClick = onToggleBookmark,
                    contentDescription = "Save study PDF",
                    testTag = "bookmark_pdf_${material.id}"
                )
            }

            Text(
                text = material.overview,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${material.chapterLabel} • ${material.fileSizeLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = PrimaryBlue
                )
                Button(
                    onClick = onOpenPdf,
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("open_pdf_button_${material.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Visibility,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "View PDF",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}
