package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.NoticeCategory
import com.example.model.NoticeItem
import com.example.model.UserRole
import com.example.ui.SchoolUiState
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.CrispWhiteCard
import com.example.ui.components.EmptySearchState
import com.example.ui.components.NoticeCategoryBadge
import com.example.ui.components.SchoolLogoHeaderBar
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SoftBlueOutline

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoticeBoardScreen(
    uiState: SchoolUiState,
    onSelectCategory: (NoticeCategory) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onPublishNotice: (title: String, summary: String, body: String, category: NoticeCategory, audience: String) -> Unit,
    onOpenSchoolInfo: () -> Unit,
    onOpenProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedNotice by remember { mutableStateOf<NoticeItem?>(null) }
    var showCreateNoticeSheet by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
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
                                Column {
                                    Text(
                                        text = "Notice Board",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = RoyalBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Daily circulars, exam alerts & holiday updates",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Surface(
                                    color = SkyContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "${uiState.filteredNotices.size} Notices",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = RoyalBlue,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            OutlinedTextField(
                                value = uiState.noticeSearchQuery,
                                onValueChange = onSearchChange,
                                placeholder = { Text("Search announcements or holidays...") },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Search,
                                        contentDescription = "Search notices",
                                        tint = PrimaryBlue
                                    )
                                },
                                trailingIcon = {
                                    if (uiState.noticeSearchQuery.isNotEmpty()) {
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
                                    .testTag("notice_search_input")
                            )

                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(NoticeCategory.entries) { category ->
                                    val selected = category == uiState.noticeCategory
                                    FilterChip(
                                        selected = selected,
                                        onClick = { onSelectCategory(category) },
                                        label = { Text(category.label) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = PrimaryBlue,
                                            selectedLabelColor = PureWhite
                                        ),
                                        modifier = Modifier.testTag("notice_filter_${category.name.lowercase()}")
                                    )
                                }
                            }
                        }
                    }

                    if (uiState.filteredNotices.isEmpty()) {
                        item {
                            EmptySearchState(
                                title = "No matching notices",
                                subtitle = "Try clearing the search query or selecting All categories.",
                                icon = Icons.Rounded.Campaign
                            )
                        }
                    } else {
                        items(uiState.filteredNotices, key = { it.id }) { notice ->
                            val isBookmarked = notice.id in uiState.bookmarkedNoticeIds
                            NoticeCard(
                                notice = notice,
                                isBookmarked = isBookmarked,
                                onToggleBookmark = { onToggleBookmark(notice.id) },
                                onClick = { selectedNotice = notice }
                            )
                        }
                    }

                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }
        }

        if (uiState.selectedRole == UserRole.TEACHER) {
            FloatingActionButton(
                onClick = { showCreateNoticeSheet = true },
                containerColor = PrimaryBlue,
                contentColor = PureWhite,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .testTag("teacher_post_notice_fab")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Post New Announcement"
                )
            }
        }
    }

    selectedNotice?.let { notice ->
        ModalBottomSheet(
            onDismissRequest = { selectedNotice = null },
            containerColor = PureWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    NoticeCategoryBadge(category = notice.category)
                    Text(
                        text = notice.dateLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = notice.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = RoyalBlue,
                    fontWeight = FontWeight.Bold
                )
                Surface(
                    color = SkyContainer,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "For: ${notice.targetAudience}",
                            style = MaterialTheme.typography.labelMedium,
                            color = RoyalBlue
                        )
                        Text(
                            text = "By: ${notice.postedBy}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(
                    text = notice.body,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (showCreateNoticeSheet) {
        PostNoticeModalSheet(
            onDismiss = { showCreateNoticeSheet = false },
            onPublish = { title, body, category, audience ->
                onPublishNotice(title, body.take(110), body, category, audience)
                showCreateNoticeSheet = false
            }
        )
    }
}

@Composable
private fun NoticeCard(
    notice: NoticeItem,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit
) {
    CrispWhiteCard(
        onClick = onClick,
        borderColor = if (notice.isPinned) PrimaryBlue.copy(alpha = 0.45f) else SoftBlueOutline,
        modifier = Modifier.testTag("notice_card_${notice.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    NoticeCategoryBadge(category = notice.category)
                    if (notice.isPinned) {
                        Icon(
                            imageVector = Icons.Rounded.PushPin,
                            contentDescription = "Pinned Notice",
                            tint = PrimaryBlue,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                BookmarkIconButton(
                    isBookmarked = isBookmarked,
                    onClick = onToggleBookmark,
                    contentDescription = "Bookmark notice",
                    testTag = "bookmark_notice_${notice.id}"
                )
            }

            Text(
                text = notice.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = notice.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${notice.targetAudience} • ${notice.postedBy}",
                    style = MaterialTheme.typography.labelSmall,
                    color = PrimaryBlue
                )
                Text(
                    text = notice.dateLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PostNoticeModalSheet(
    onDismiss: () -> Unit,
    onPublish: (title: String, body: String, category: NoticeCategory, audience: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var audience by remember { mutableStateOf("All Classes") }
    var category by remember { mutableStateOf(NoticeCategory.ANNOUNCEMENT) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = PureWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Publish School Notice",
                style = MaterialTheme.typography.titleLarge,
                color = RoyalBlue,
                fontWeight = FontWeight.Bold
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val options = listOf(
                    NoticeCategory.ANNOUNCEMENT,
                    NoticeCategory.HOLIDAY,
                    NoticeCategory.EXAM,
                    NoticeCategory.EVENT
                )
                items(options) { item ->
                    FilterChip(
                        selected = category == item,
                        onClick = { category = item },
                        label = { Text(item.label) }
                    )
                }
            }

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Notice Headline") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("post_notice_title_input")
            )

            OutlinedTextField(
                value = audience,
                onValueChange = { audience = it },
                label = { Text("Target Classes (e.g., Classes 9 – 10)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = body,
                onValueChange = { body = it },
                label = { Text("Circular Details") },
                minLines = 3,
                maxLines = 5,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("post_notice_body_input")
            )

            Button(
                onClick = { onPublish(title, body, category, audience) },
                enabled = title.trim().isNotEmpty() && body.trim().isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("submit_post_notice_button")
            ) {
                Text("Publish to Notice Board")
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
