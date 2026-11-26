package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.LibraryBooks
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.DigitalLibraryItem
import com.example.model.LibraryResourceType
import com.example.model.StudySubject
import com.example.ui.SchoolUiState
import com.example.ui.components.BlueGradientCard
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.CrispWhiteCard
import com.example.ui.components.EmptySearchState
import com.example.ui.theme.IceBlueContainer
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SoftBlueOutline
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.SuccessEmeraldBg

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DigitalLibraryScreen(
    uiState: SchoolUiState,
    onSelectSubject: (StudySubject) -> Unit,
    onSelectType: (LibraryResourceType) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleSavedOnly: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenAsPdf: (DigitalLibraryItem) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    var selectedBook by remember { mutableStateOf<DigitalLibraryItem?>(null) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                modifier = Modifier.statusBarsPadding(),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PureWhite,
                    titleContentColor = RoyalBlue,
                    navigationIconContentColor = RoyalBlue
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("library_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "Digital Library",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Subject E-Books & Reference Guides",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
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
                    val ebookCount = uiState.libraryItems.count { it.type == LibraryResourceType.EBOOK }
                    val refCount = uiState.libraryItems.count { it.type == LibraryResourceType.REFERENCE }
                    BlueGradientCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "SAGES E-Library Collection",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = PureWhite,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$ebookCount E-Books • $refCount Reference Handbooks • ${uiState.bookmarkedLibraryIds.size} Saved",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFDBEAFE)
                                )
                            }
                            Surface(
                                color = PureWhite.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.size(50.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.LibraryBooks,
                                        contentDescription = null,
                                        tint = PureWhite,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = uiState.librarySearchQuery,
                            onValueChange = onSearchChange,
                            placeholder = { Text("Search E-books, authors, chapters, or topics...") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = "Search library",
                                    tint = PrimaryBlue
                                )
                            },
                            trailingIcon = {
                                if (uiState.librarySearchQuery.isNotEmpty()) {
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
                                .testTag("library_search_input")
                        )

                        // Resource Type + Saved Filter Row
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(LibraryResourceType.entries) { type ->
                                val selected = type == uiState.libraryTypeFilter
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectType(type) },
                                    label = { Text(type.label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = RoyalBlue,
                                        selectedLabelColor = PureWhite
                                    ),
                                    modifier = Modifier.testTag("library_type_${type.name.lowercase()}")
                                )
                            }
                            item {
                                FilterChip(
                                    selected = uiState.showSavedLibraryOnly,
                                    onClick = onToggleSavedOnly,
                                    label = { Text("Saved") },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Rounded.Bookmark,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PrimaryBlue,
                                        selectedLabelColor = PureWhite,
                                        selectedLeadingIconColor = PureWhite
                                    ),
                                    modifier = Modifier.testTag("library_saved_filter_chip")
                                )
                            }
                        }

                        // Subject Filter Row
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(StudySubject.entries) { subject ->
                                val selected = subject == uiState.librarySubjectFilter
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectSubject(subject) },
                                    label = { Text(subject.label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PrimaryBlue,
                                        selectedLabelColor = PureWhite
                                    ),
                                    modifier = Modifier.testTag("library_subject_${subject.name.lowercase()}")
                                )
                            }
                        }
                    }
                }

                if (uiState.filteredLibraryItems.isEmpty()) {
                    item {
                        EmptySearchState(
                            title = "No library titles found",
                            subtitle = "Try another keyword, subject filter, or turn off Saved only.",
                            icon = Icons.AutoMirrored.Rounded.LibraryBooks
                        )
                    }
                } else {
                    items(uiState.filteredLibraryItems, key = { it.id }) { item ->
                        val isSaved = item.id in uiState.bookmarkedLibraryIds
                        LibraryResourceCard(
                            item = item,
                            isSaved = isSaved,
                            onToggleBookmark = { onToggleBookmark(item.id) },
                            onClick = { selectedBook = item }
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }

    selectedBook?.let { book ->
        LibraryBookReaderSheet(
            item = book,
            isSaved = book.id in uiState.bookmarkedLibraryIds,
            onToggleBookmark = { onToggleBookmark(book.id) },
            onOpenAsPdf = {
                selectedBook = null
                onOpenAsPdf(book)
            },
            onDismiss = { selectedBook = null }
        )
    }
}

@Composable
private fun LibraryResourceCard(
    item: DigitalLibraryItem,
    isSaved: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit
) {
    val isEbook = item.type == LibraryResourceType.EBOOK
    CrispWhiteCard(
        onClick = onClick,
        borderColor = SoftBlueOutline,
        modifier = Modifier.testTag("library_item_card_${item.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Surface(
                    color = if (isEbook) SkyContainer else SuccessEmeraldBg,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.size(50.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (isEbook) Icons.Rounded.AutoStories else Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = item.type.label,
                            tint = if (isEbook) RoyalBlue else SuccessEmerald,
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
                                text = item.subject.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = RoyalBlue,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            color = if (isEbook) IceBlueContainer else SuccessEmeraldBg,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (isEbook) "E-Book" else "Reference",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isEbook) PrimaryBlue else SuccessEmerald,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${item.authorOrPublisher} • ${item.classRange}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                BookmarkIconButton(
                    isBookmarked = isSaved,
                    onClick = onToggleBookmark,
                    contentDescription = "Save library resource",
                    testTag = "bookmark_library_${item.id}"
                )
            }

            Text(
                text = item.summary,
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
                    text = item.lengthLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = PrimaryBlue
                )
                Button(
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("read_library_button_${item.id}")
                ) {
                    Text(
                        text = "Read",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LibraryBookReaderSheet(
    item: DigitalLibraryItem,
    isSaved: Boolean,
    onToggleBookmark: () -> Unit,
    onOpenAsPdf: () -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = PureWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(color = SkyContainer, shape = RoundedCornerShape(50)) {
                    Text(
                        text = "${item.subject.label} • ${item.type.label}",
                        style = MaterialTheme.typography.labelMedium,
                        color = RoyalBlue,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                BookmarkIconButton(
                    isBookmarked = isSaved,
                    onClick = onToggleBookmark,
                    contentDescription = "Save to reading list",
                    testTag = "sheet_bookmark_library_${item.id}"
                )
            }

            Text(
                text = item.title,
                style = MaterialTheme.typography.headlineSmall,
                color = RoyalBlue,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${item.authorOrPublisher} • ${item.editionLabel} • ${item.classRange}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = item.summary,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Chapters & Reference Topics",
                style = MaterialTheme.typography.titleMedium,
                color = RoyalBlue,
                fontWeight = FontWeight.Bold
            )
            Surface(
                color = IceBlueContainer,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, SoftBlueOutline)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item.chapters.forEach { chapter ->
                        Text(
                            text = "•  $chapter",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Text(
                text = "Featured Excerpt",
                style = MaterialTheme.typography.titleMedium,
                color = RoyalBlue,
                fontWeight = FontWeight.Bold
            )
            Surface(
                color = SkyContainer,
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = item.sampleExcerpt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = RoyalBlue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                )
            }

            Button(
                onClick = onOpenAsPdf,
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("open_library_pdf_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.PictureAsPdf,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Open Full PDF Edition")
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
