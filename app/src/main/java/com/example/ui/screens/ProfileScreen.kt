package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Assignment
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.MeetingRoom
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.SchoolClass
import com.example.model.UserRole
import com.example.ui.SchoolUiState
import com.example.ui.components.BlueGradientCard
import com.example.ui.components.CrispWhiteCard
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
fun ProfileScreen(
    uiState: SchoolUiState,
    onSelectRole: (UserRole) -> Unit,
    onSelectClass: (SchoolClass) -> Unit,
    onUpdateProfile: (
        studentName: String,
        studentRoll: String,
        studentHouse: String,
        teacherName: String,
        teacherDepartment: String
    ) -> Unit,
    onOpenNotices: () -> Unit,
    onOpenTimetable: () -> Unit,
    onOpenNotes: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenAssignments: () -> Unit,
    onOpenDigitalLibrary: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    var showEditSheet by remember { mutableStateOf(false) }

    val isTeacher = uiState.selectedRole == UserRole.TEACHER
    val profile = uiState.userProfile
    val activeName = if (isTeacher) profile.teacherName else profile.studentName
    val classShortNumber = uiState.selectedClass.shortName.filter { it.isDigit() }.ifEmpty { "10" }
    val activeIdBadge = if (isTeacher) {
        profile.teacherEmployeeId
    } else {
        "SAGES-2026-${classShortNumber}${uiState.selectedClass.section}-${profile.studentRollNumber.padStart(3, '0')}"
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                modifier = Modifier.statusBarsPadding(),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PureWhite,
                    titleContentColor = RoyalBlue,
                    navigationIconContentColor = RoyalBlue,
                    actionIconContentColor = RoyalBlue
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("profile_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text(
                        text = "My School Profile",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(
                        onClick = { showEditSheet = true },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("profile_edit_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = "Edit Profile Details"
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
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Role Switcher Banner
                item {
                    CrispWhiteCard(borderColor = SoftBlueOutline) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Switch Account Role",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlue,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Personalizes your digital ID card, timetable context, and faculty tools.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                UserRole.entries.forEach { role ->
                                    val selected = role == uiState.selectedRole
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable { onSelectRole(role) }
                                            .testTag("profile_role_switch_${role.name.lowercase()}"),
                                        color = if (selected) PrimaryBlue else IceBlueContainer,
                                        border = BorderStroke(1.dp, if (selected) PrimaryBlue else SoftBlueOutline),
                                        shape = RoundedCornerShape(14.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 12.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Icon(
                                                imageVector = if (role == UserRole.TEACHER) Icons.Rounded.School else Icons.Rounded.Person,
                                                contentDescription = null,
                                                tint = if (selected) PureWhite else RoyalBlue,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = role.label,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (selected) PureWhite else RoyalBlue,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Digital School ID Card
                item {
                    BlueGradientCard(modifier = Modifier.testTag("profile_digital_id_card")) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(CircleShape)
                                        .background(PureWhite)
                                        .border(2.dp, SkyContainer, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.img_school_logo),
                                        contentDescription = "Swami Atmanand School Crest",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.size(60.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Surface(
                                        color = PureWhite.copy(alpha = 0.2f),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = if (isTeacher) "FACULTY ID CARD" else "STUDENT ID CARD",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = activeName,
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = PureWhite,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (isTeacher) {
                                            "${profile.teacherDepartment} • SAGES"
                                        } else {
                                            "${uiState.selectedClass.displayName} • Roll #${profile.studentRollNumber}"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFDBEAFE)
                                    )
                                }
                            }

                            Surface(
                                color = PureWhite.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.25f))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Badge,
                                            contentDescription = null,
                                            tint = PureWhite,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = activeIdBadge,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = PureWhite,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Text(
                                        text = "Session 2026–27",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFDBEAFE)
                                    )
                                }
                            }
                        }
                    }
                }

                // Class / Homeroom Selector
                item {
                    CrispWhiteCard(borderColor = SoftBlueOutline) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = if (isTeacher) "Assigned Homeroom / View Class" else "Enrolled Class & Section",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlue,
                                fontWeight = FontWeight.Bold
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(uiState.allClasses, key = { it.id }) { schoolClass ->
                                    val selected = schoolClass.id == uiState.selectedClass.id
                                    FilterChip(
                                        selected = selected,
                                        onClick = { onSelectClass(schoolClass) },
                                        label = { Text(schoolClass.shortName) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = PrimaryBlue,
                                            selectedLabelColor = PureWhite
                                        ),
                                        modifier = Modifier.testTag("profile_class_chip_${schoolClass.id}")
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Class Teacher: ${uiState.selectedClass.classTeacher}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = uiState.selectedClass.room,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PrimaryBlue
                                )
                            }
                        }
                    }
                }

                // Role-Specific Personalized Details
                if (isTeacher) {
                    item {
                        TeacherPersonalizedSection(
                            uiState = uiState,
                            onOpenNotices = onOpenNotices,
                            onOpenTimetable = onOpenTimetable,
                            onOpenQuiz = onOpenQuiz,
                            onOpenAssignments = onOpenAssignments
                        )
                    }
                } else {
                    item {
                        StudentPersonalizedSection(
                            uiState = uiState,
                            onOpenNotes = onOpenNotes,
                            onOpenQuiz = onOpenQuiz,
                            onOpenTimetable = onOpenTimetable,
                            onOpenAssignments = onOpenAssignments,
                            onOpenDigitalLibrary = onOpenDigitalLibrary
                        )
                    }
                }

                // Bookmarks & Saved Items Summary
                item {
                    CrispWhiteCard(borderColor = SoftBlueOutline) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Saved Activity",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlue,
                                fontWeight = FontWeight.Bold
                            )
                            ProfileShortcutRow(
                                icon = Icons.Rounded.Bookmark,
                                title = "Bookmarked Notices",
                                subtitle = "${uiState.bookmarkedNoticeIds.size} saved circulars",
                                onClick = onOpenNotices,
                                tag = "profile_saved_notices_row"
                            )
                            ProfileShortcutRow(
                                icon = Icons.Rounded.PictureAsPdf,
                                title = "Saved Study Material PDFs",
                                subtitle = "${uiState.bookmarkedMaterialIds.size} saved chapter PDFs",
                                onClick = onOpenNotes,
                                tag = "profile_saved_notes_row"
                            )
                        }
                    }
                }

                item {
                    OutlinedButton(
                        onClick = { showEditSheet = true },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("profile_edit_details_cta")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Edit Personal Details")
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }

    if (showEditSheet) {
        EditProfileModalSheet(
            uiState = uiState,
            onDismiss = { showEditSheet = false },
            onSave = { sName, sRoll, sHouse, tName, tDept ->
                onUpdateProfile(sName, sRoll, sHouse, tName, tDept)
                showEditSheet = false
            }
        )
    }
}

@Composable
private fun StudentPersonalizedSection(
    uiState: SchoolUiState,
    onOpenNotes: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenTimetable: () -> Unit,
    onOpenAssignments: () -> Unit,
    onOpenDigitalLibrary: () -> Unit
) {
    val profile = uiState.userProfile
    val attempted = uiState.bestQuizScores.size
    val totalQuizzes = uiState.quizTopics.size
    val totalCorrect = uiState.bestQuizScores.values.sum()
    val totalQuestionsAttempted = uiState.quizTopics
        .filter { it.id in uiState.bestQuizScores }
        .sumOf { it.questions.size }
    val accuracyText = if (totalQuestionsAttempted > 0) {
        "${((totalCorrect * 100f) / totalQuestionsAttempted).toInt()}%"
    } else {
        "—"
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        CrispWhiteCard(borderColor = SoftBlueOutline) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Student Academic Profile",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlue,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ProfileMetricTile(
                        label = "House",
                        value = profile.studentHouse.substringBefore("(").trim(),
                        modifier = Modifier.weight(1f)
                    )
                    ProfileMetricTile(
                        label = "Attendance",
                        value = "94.5%",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileMetricTile(
                        label = "Quiz Avg",
                        value = accuracyText,
                        modifier = Modifier.weight(1f)
                    )
                }
                Surface(
                    color = SuccessEmeraldBg,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = SuccessEmerald,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Completed $attempted of $totalQuizzes practice quizzes • ${uiState.studyMaterials.size} PDFs ready",
                            style = MaterialTheme.typography.labelMedium,
                            color = SuccessEmerald
                        )
                    }
                }
            }
        }

        CrispWhiteCard(borderColor = SoftBlueOutline) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Student Quick Shortcuts",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlue,
                    fontWeight = FontWeight.Bold
                )
                ProfileShortcutRow(
                    icon = Icons.AutoMirrored.Rounded.Assignment,
                    title = "Pending Homework & Submissions",
                    subtitle = "${uiState.pendingHomeworkCount} pending tasks for ${uiState.selectedClass.shortName}",
                    onClick = onOpenAssignments,
                    tag = "student_profile_assignments_shortcut"
                )
                ProfileShortcutRow(
                    icon = Icons.Rounded.CalendarMonth,
                    title = "Today's ${uiState.selectedClass.shortName} Schedule",
                    subtitle = "${uiState.currentTimetable.count { !it.isBreak }} periods on ${uiState.selectedDay.fullLabel}",
                    onClick = onOpenTimetable,
                    tag = "student_profile_timetable_shortcut"
                )
                ProfileShortcutRow(
                    icon = Icons.Rounded.Quiz,
                    title = "Continue Practice Quizzes",
                    subtitle = "$attempted / $totalQuizzes quizzes attempted",
                    onClick = onOpenQuiz,
                    tag = "student_profile_quiz_shortcut"
                )
                ProfileShortcutRow(
                    icon = Icons.Rounded.PictureAsPdf,
                    title = "Browse Subject Notes",
                    subtitle = "${uiState.studyMaterials.size} chapter revision PDFs",
                    onClick = onOpenNotes,
                    tag = "student_profile_notes_shortcut"
                )
                ProfileShortcutRow(
                    icon = Icons.Rounded.LocalLibrary,
                    title = "Explore Digital Library",
                    subtitle = "${uiState.libraryItems.size} E-books & reference guides",
                    onClick = onOpenDigitalLibrary,
                    tag = "student_profile_library_shortcut"
                )
            }
        }
    }
}

@Composable
private fun TeacherPersonalizedSection(
    uiState: SchoolUiState,
    onOpenNotices: () -> Unit,
    onOpenTimetable: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenAssignments: () -> Unit
) {
    val periodsToday = uiState.currentTimetable.filter { !it.isBreak }
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        CrispWhiteCard(borderColor = SoftBlueOutline) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Faculty Desk Overview",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlue,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ProfileMetricTile(
                        label = "Periods Today",
                        value = "${periodsToday.size}",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileMetricTile(
                        label = "Circulars",
                        value = "${uiState.notices.size}",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileMetricTile(
                        label = "Answer Keys",
                        value = "${uiState.quizTopics.size} Ready",
                        modifier = Modifier.weight(1f)
                    )
                }
                Surface(
                    color = SkyContainer,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MeetingRoom,
                            contentDescription = null,
                            tint = RoyalBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Faculty tools active: Post live notices & view quiz answer keys.",
                            style = MaterialTheme.typography.labelMedium,
                            color = RoyalBlue
                        )
                    }
                }
            }
        }

        CrispWhiteCard(borderColor = SoftBlueOutline) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Faculty Quick Actions",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlue,
                    fontWeight = FontWeight.Bold
                )
                ProfileShortcutRow(
                    icon = Icons.AutoMirrored.Rounded.Assignment,
                    title = "Post & Manage Assignments",
                    subtitle = "${uiState.assignments.size} tasks • set deadlines for classes",
                    onClick = onOpenAssignments,
                    tag = "teacher_profile_assignments_shortcut"
                )
                ProfileShortcutRow(
                    icon = Icons.Rounded.School,
                    title = "Publish Notice / Holiday Circular",
                    subtitle = "Open Notice Board with Faculty '+' button",
                    onClick = onOpenNotices,
                    tag = "teacher_profile_notices_shortcut"
                )
                ProfileShortcutRow(
                    icon = Icons.Rounded.CalendarMonth,
                    title = "${uiState.selectedClass.shortName} Class Schedule",
                    subtitle = "${periodsToday.size} periods • ${uiState.selectedClass.room}",
                    onClick = onOpenTimetable,
                    tag = "teacher_profile_timetable_shortcut"
                )
                ProfileShortcutRow(
                    icon = Icons.Rounded.EmojiEvents,
                    title = "Review Practice Quiz Answer Keys",
                    subtitle = "Teacher Answer Key hints enabled in Quiz tab",
                    onClick = onOpenQuiz,
                    tag = "teacher_profile_quiz_shortcut"
                )
            }
        }
    }
}

@Composable
private fun ProfileMetricTile(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = IceBlueContainer,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, SoftBlueOutline)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = RoyalBlue,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ProfileShortcutRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        color = IceBlueContainer,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, SoftBlueOutline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(SkyContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditProfileModalSheet(
    uiState: SchoolUiState,
    onDismiss: () -> Unit,
    onSave: (
        studentName: String,
        studentRoll: String,
        studentHouse: String,
        teacherName: String,
        teacherDepartment: String
    ) -> Unit
) {
    var studentName by remember(uiState.userProfile) { mutableStateOf(uiState.userProfile.studentName) }
    var studentRoll by remember(uiState.userProfile) { mutableStateOf(uiState.userProfile.studentRollNumber) }
    var studentHouse by remember(uiState.userProfile) { mutableStateOf(uiState.userProfile.studentHouse) }
    var teacherName by remember(uiState.userProfile) { mutableStateOf(uiState.userProfile.teacherName) }
    var teacherDept by remember(uiState.userProfile) { mutableStateOf(uiState.userProfile.teacherDepartment) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = PureWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Personalize Profile",
                style = MaterialTheme.typography.titleLarge,
                color = RoyalBlue,
                fontWeight = FontWeight.Bold
            )

            if (uiState.selectedRole == UserRole.STUDENT) {
                OutlinedTextField(
                    value = studentName,
                    onValueChange = { studentName = it },
                    label = { Text("Student Full Name") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_student_name_input")
                )
                OutlinedTextField(
                    value = studentRoll,
                    onValueChange = { studentRoll = it.filter { ch -> ch.isDigit() }.take(3) },
                    label = { Text("Roll Number") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = studentHouse,
                    onValueChange = { studentHouse = it },
                    label = { Text("School House") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                OutlinedTextField(
                    value = teacherName,
                    onValueChange = { teacherName = it },
                    label = { Text("Teacher Full Name") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_teacher_name_input")
                )
                OutlinedTextField(
                    value = teacherDept,
                    onValueChange = { teacherDept = it },
                    label = { Text("Department / Subject Specialty") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Button(
                onClick = { onSave(studentName, studentRoll, studentHouse, teacherName, teacherDept) },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("save_profile_button")
            ) {
                Text("Save Profile")
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
