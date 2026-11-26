package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Assignment
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.NoticeItem
import com.example.model.SchoolClass
import com.example.model.UserRole
import com.example.ui.SchoolUiState
import com.example.ui.components.CrispWhiteCard
import com.example.ui.components.NoticeCategoryBadge
import com.example.ui.components.SchoolLogoHeaderBar
import com.example.ui.components.SectionHeaderRow
import com.example.ui.theme.IceBlueContainer
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SoftBlueOutline

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeDashboardScreen(
    uiState: SchoolUiState,
    onSelectRole: (UserRole) -> Unit,
    onSelectClass: (SchoolClass) -> Unit,
    onOpenNotices: () -> Unit,
    onOpenTimetable: () -> Unit,
    onOpenNotes: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenSchoolInfo: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAssignments: () -> Unit,
    onOpenDigitalLibrary: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showClassPicker by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        SchoolLogoHeaderBar(
            onSchoolInfoClick = onOpenSchoolInfo,
            onProfileClick = onOpenProfile,
            trailingContent = {
                Surface(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(50))
                        .clickable { showClassPicker = true }
                        .testTag("home_class_selector_chip"),
                    color = SkyContainer,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, SoftBlueOutline)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = uiState.selectedClass.shortName,
                            style = MaterialTheme.typography.labelMedium,
                            color = RoyalBlue,
                            fontWeight = FontWeight.Bold
                        )
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = "Choose Class",
                            tint = RoyalBlue,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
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
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                // Role Toggle + Welcome Campus Hero Card
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        val activeName = if (uiState.selectedRole == UserRole.TEACHER) {
                            uiState.userProfile.teacherName
                        } else {
                            uiState.userProfile.studentName
                        }
                        RoleSwitchRow(
                            selectedRole = uiState.selectedRole,
                            activeUserName = activeName,
                            onSelectRole = onSelectRole,
                            onOpenProfile = onOpenProfile
                        )

                        CampusHeroBannerCard(
                            uiState = uiState,
                            onOpenSchoolInfo = onOpenSchoolInfo
                        )
                    }
                }

                // Quick Explore: 5 Main Sections Grid
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SectionHeaderRow(
                            title = "School Portal",
                            subtitle = "All 5 academic & campus modules"
                        )
                        PortalQuickGrid(
                            noticeCount = uiState.notices.size,
                            classShortName = uiState.selectedClass.shortName,
                            notesCount = uiState.studyMaterials.size,
                            quizCount = uiState.quizTopics.size,
                            pendingHomeworkCount = uiState.pendingHomeworkCount,
                            libraryCount = uiState.libraryItems.size,
                            onOpenNotices = onOpenNotices,
                            onOpenTimetable = onOpenTimetable,
                            onOpenNotes = onOpenNotes,
                            onOpenQuiz = onOpenQuiz,
                            onOpenSchoolInfo = onOpenSchoolInfo,
                            onOpenAssignments = onOpenAssignments,
                            onOpenDigitalLibrary = onOpenDigitalLibrary
                        )
                    }
                }

                // Assignments & Homework Spotlight
                item {
                    val classTasks = uiState.assignments.filter {
                        it.classId == uiState.selectedClass.id || it.classId == "all"
                    }
                    val nextPending = classTasks.firstOrNull { !it.isSubmitted }
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SectionHeaderRow(
                            title = "Assignments & Homework",
                            subtitle = if (uiState.selectedRole == UserRole.TEACHER) {
                                "Post tasks with deadlines & review submissions"
                            } else {
                                "${uiState.pendingHomeworkCount} pending for ${uiState.selectedClass.shortName}"
                            },
                            actionLabel = if (uiState.selectedRole == UserRole.TEACHER) "Manage" else "View All",
                            onActionClick = onOpenAssignments,
                            actionTag = "home_open_assignments_button"
                        )
                        CrispWhiteCard(
                            onClick = onOpenAssignments,
                            borderColor = SoftBlueOutline,
                            modifier = Modifier.testTag("home_assignments_preview_card")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(SkyContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.Assignment,
                                        contentDescription = "Assignments",
                                        tint = PrimaryBlue,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = nextPending?.title ?: "All homework submitted!",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (nextPending != null) {
                                            "${nextPending.subject} • Due ${nextPending.dueDateLabel}"
                                        } else {
                                            "Tap to review submitted tasks or post new homework"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PrimaryBlue
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Open Assignments",
                                    tint = PrimaryBlue
                                )
                            }
                        }
                    }
                }

                // Latest Notice Spotlight
                item {
                    val pinnedNotice = uiState.notices.firstOrNull()
                    if (pinnedNotice != null) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            SectionHeaderRow(
                                title = "Latest Notice",
                                subtitle = "Daily announcements & holiday updates",
                                actionLabel = "View All",
                                onActionClick = onOpenNotices,
                                actionTag = "home_view_all_notices"
                            )
                            LatestNoticePreviewCard(
                                notice = pinnedNotice,
                                onClick = onOpenNotices
                            )
                        }
                    }
                }

                // Today's Class Schedule Snapshot
                item {
                    val upcomingPeriods = uiState.currentTimetable.filter { !it.isBreak }.take(3)
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SectionHeaderRow(
                            title = "${uiState.selectedClass.shortName} • ${uiState.selectedDay.fullLabel}",
                            subtitle = "Class Teacher: ${uiState.selectedClass.classTeacher}",
                            actionLabel = "Full Schedule",
                            onActionClick = onOpenTimetable,
                            actionTag = "home_full_timetable_button"
                        )
                        CrispWhiteCard(
                            onClick = onOpenTimetable,
                            modifier = Modifier.testTag("home_timetable_preview_card")
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                upcomingPeriods.forEach { period ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            color = SkyContainer,
                                            shape = RoundedCornerShape(10.dp)
                                        ) {
                                            Text(
                                                text = "P${period.periodNumber}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = RoyalBlue,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = period.subject,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Text(
                                                text = "${period.teacherName} • ${period.roomNumber}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Text(
                                            text = period.timeRange.substringBefore("–").trim(),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = PrimaryBlue
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // School Info & Contact Quick Card
                item {
                    SchoolContactTeaserCard(
                        address = uiState.schoolInfo.address,
                        phone = uiState.schoolInfo.phonePrimary,
                        principalName = uiState.schoolInfo.principalName,
                        onOpenSchoolInfo = onOpenSchoolInfo
                    )
                }

                item { Spacer(modifier = Modifier.height(12.dp)) }
            }
        }
    }

    if (showClassPicker) {
        ModalBottomSheet(
            onDismissRequest = { showClassPicker = false },
            containerColor = PureWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Select Class / Grade",
                    style = MaterialTheme.typography.titleLarge,
                    color = RoyalBlue,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Timetables and dashboard insights will update automatically.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                uiState.allClasses.forEach { schoolClass ->
                    val isSelected = schoolClass.id == uiState.selectedClass.id
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                onSelectClass(schoolClass)
                                showClassPicker = false
                            }
                            .testTag("class_option_${schoolClass.id}"),
                        color = if (isSelected) SkyContainer else IceBlueContainer,
                        border = BorderStroke(1.dp, if (isSelected) PrimaryBlue else SoftBlueOutline),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = schoolClass.displayName,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (isSelected) RoyalBlue else MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "${schoolClass.classTeacher} • ${schoolClass.room}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (isSelected) {
                                Surface(
                                    color = PrimaryBlue,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "Active",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PureWhite,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun RoleSwitchRow(
    selectedRole: UserRole,
    activeUserName: String,
    onSelectRole: (UserRole) -> Unit,
    onOpenProfile: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Surface(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onOpenProfile)
                .testTag("home_profile_greeting_button"),
            color = IceBlueContainer,
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AccountCircle,
                    contentDescription = "Open Profile",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(18.dp)
                )
                Column {
                    Text(
                        text = activeUserName,
                        style = MaterialTheme.typography.labelMedium,
                        color = RoyalBlue,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "View Profile",
                        style = MaterialTheme.typography.labelSmall,
                        color = PrimaryBlue
                    )
                }
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            UserRole.entries.forEach { role ->
                val selected = role == selectedRole
                FilterChip(
                    selected = selected,
                    onClick = { onSelectRole(role) },
                    label = {
                        Text(
                            text = role.label,
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = if (role == UserRole.TEACHER) Icons.Rounded.School else Icons.Rounded.Person,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryBlue,
                        selectedLabelColor = PureWhite,
                        selectedLeadingIconColor = PureWhite
                    ),
                    modifier = Modifier.testTag("role_chip_${role.name.lowercase()}")
                )
            }
        }
    }
}

@Composable
private fun CampusHeroBannerCard(
    uiState: SchoolUiState,
    onOpenSchoolInfo: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onOpenSchoolInfo)
            .testTag("home_campus_hero_card"),
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 4.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(196.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_campus_banner),
                contentDescription = "Swami Atmanand Excellence School Campus",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xCC0D47A1),
                                Color(0xAA0D47A1),
                                Color(0xEB0A2E6E)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = PureWhite.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "${uiState.selectedRole.label} View • ${uiState.selectedClass.shortName}",
                            style = MaterialTheme.typography.labelMedium,
                            color = PureWhite,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                    Surface(
                        color = PureWhite,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "SAGES",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = RoyalBlue,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Swami Atmanand Excellence School",
                        style = MaterialTheme.typography.headlineSmall,
                        color = PureWhite,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Knowledge, Character & Service • Tap for Campus Info & Principal's Desk",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFDBEAFE),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HeroStatPill(
                        label = "${uiState.notices.size} Notices",
                        modifier = Modifier.weight(1f)
                    )
                    HeroStatPill(
                        label = "${uiState.studyMaterials.size} PDF Notes",
                        modifier = Modifier.weight(1f)
                    )
                    HeroStatPill(
                        label = "${uiState.quizTopics.size} Quizzes",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroStatPill(
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = PureWhite.copy(alpha = 0.18f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.25f))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = PureWhite,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

private data class PortalModuleItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tag: String,
    val isHighlighted: Boolean = false,
    val onClick: () -> Unit
)

@Composable
private fun PortalQuickGrid(
    noticeCount: Int,
    classShortName: String,
    notesCount: Int,
    quizCount: Int,
    pendingHomeworkCount: Int,
    libraryCount: Int,
    onOpenNotices: () -> Unit,
    onOpenTimetable: () -> Unit,
    onOpenNotes: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenSchoolInfo: () -> Unit,
    onOpenAssignments: () -> Unit,
    onOpenDigitalLibrary: () -> Unit
) {
    val items = listOf(
        PortalModuleItem(
            title = "Notice Board",
            subtitle = "$noticeCount circulars & holidays",
            icon = Icons.Rounded.Campaign,
            tag = "quick_card_notices",
            isHighlighted = true,
            onClick = onOpenNotices
        ),
        PortalModuleItem(
            title = "Assignments",
            subtitle = "$pendingHomeworkCount pending tasks",
            icon = Icons.AutoMirrored.Rounded.Assignment,
            tag = "quick_card_assignments",
            onClick = onOpenAssignments
        ),
        PortalModuleItem(
            title = "Digital Library",
            subtitle = "$libraryCount E-books & guides",
            icon = Icons.Rounded.LocalLibrary,
            tag = "quick_card_library",
            onClick = onOpenDigitalLibrary
        ),
        PortalModuleItem(
            title = "Time Table",
            subtitle = "$classShortName Mon–Sat schedule",
            icon = Icons.Rounded.CalendarMonth,
            tag = "quick_card_timetable",
            onClick = onOpenTimetable
        ),
        PortalModuleItem(
            title = "Study Notes",
            subtitle = "$notesCount subject PDFs",
            icon = Icons.Rounded.PictureAsPdf,
            tag = "quick_card_notes",
            onClick = onOpenNotes
        ),
        PortalModuleItem(
            title = "Practice Quiz",
            subtitle = "$quizCount interactive tests",
            icon = Icons.Rounded.Quiz,
            tag = "quick_card_quiz",
            onClick = onOpenQuiz
        ),
        PortalModuleItem(
            title = "School Info",
            subtitle = "Address, phone & Principal",
            icon = Icons.Rounded.School,
            tag = "quick_card_school_info",
            onClick = onOpenSchoolInfo
        )
    )

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items, key = { it.tag }) { item ->
            Surface(
                modifier = Modifier
                    .width(154.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = item.onClick)
                    .testTag(item.tag),
                shape = RoundedCornerShape(18.dp),
                color = if (item.isHighlighted) PrimaryBlue else PureWhite,
                border = if (item.isHighlighted) null else BorderStroke(1.dp, SoftBlueOutline),
                shadowElevation = if (item.isHighlighted) 3.dp else 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (item.isHighlighted) PureWhite.copy(alpha = 0.2f) else SkyContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            tint = if (item.isHighlighted) PureWhite else PrimaryBlue,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = if (item.isHighlighted) PureWhite else MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = item.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (item.isHighlighted) Color(0xFFDBEAFE) else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LatestNoticePreviewCard(
    notice: NoticeItem,
    onClick: () -> Unit
) {
    CrispWhiteCard(
        onClick = onClick,
        borderColor = SoftBlueOutline,
        modifier = Modifier.testTag("home_latest_notice_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NoticeCategoryBadge(category = notice.category)
                Text(
                    text = notice.dateLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = notice.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = notice.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Read full circular",
                    style = MaterialTheme.typography.labelMedium,
                    color = PrimaryBlue
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun SchoolContactTeaserCard(
    address: String,
    phone: String,
    principalName: String,
    onOpenSchoolInfo: () -> Unit
) {
    CrispWhiteCard(
        onClick = onOpenSchoolInfo,
        borderColor = SoftBlueOutline,
        modifier = Modifier.testTag("home_school_info_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_principal_avatar),
                    contentDescription = "Principal $principalName",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "School Info & Principal's Desk",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlue
                    )
                    Text(
                        text = principalName,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open School Info",
                    tint = PrimaryBlue
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.LocationOn,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = address,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Call,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "$phone • Tap for contact & full message",
                    style = MaterialTheme.typography.labelMedium,
                    color = PrimaryBlue
                )
            }
        }
    }
}
