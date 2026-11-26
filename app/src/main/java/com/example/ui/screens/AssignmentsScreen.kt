package com.example.ui.screens

import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.automirrored.rounded.Assignment
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AttachFile
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.PendingActions
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.AssignmentEntity
import com.example.model.AssignmentFilterTab
import com.example.model.SchoolClass
import com.example.model.StudySubject
import com.example.model.UserRole
import com.example.ui.SchoolUiState
import com.example.ui.components.BlueGradientCard
import com.example.ui.components.CrispWhiteCard
import com.example.ui.components.EmptySearchState
import com.example.ui.theme.HolidayAmber
import com.example.ui.theme.HolidayAmberBg
import com.example.ui.theme.IceBlueContainer
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SoftBlueOutline
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.SuccessEmeraldBg
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssignmentsScreen(
    uiState: SchoolUiState,
    onSelectFilter: (AssignmentFilterTab) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleShowAllClasses: () -> Unit,
    onPostAssignment: (
        title: String,
        subject: String,
        classId: String,
        classLabel: String,
        description: String,
        dueDateLabel: String,
        maxMarks: Int
    ) -> Unit,
    onSubmitAssignment: (assignmentId: String, submissionNote: String, fileName: String) -> Unit,
    onDeleteAssignment: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val isTeacher = uiState.selectedRole == UserRole.TEACHER
    var selectedAssignment by remember { mutableStateOf<AssignmentEntity?>(null) }
    var showPostSheet by remember { mutableStateOf(false) }

    val scopedList = uiState.classScopedAssignments
    val pendingCount = scopedList.count { !it.isSubmitted }
    val submittedCount = scopedList.count { it.isSubmitted }
    val totalCount = scopedList.size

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
                            .testTag("assignments_back_button")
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
                            text = "Assignments & Homework",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${uiState.selectedRole.label} View • ${if (uiState.showAllClassesAssignments) "All Classes" else uiState.selectedClass.shortName}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            if (isTeacher) {
                FloatingActionButton(
                    onClick = { showPostSheet = true },
                    containerColor = PrimaryBlue,
                    contentColor = PureWhite,
                    modifier = Modifier.testTag("teacher_post_assignment_fab")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "Post New Assignment"
                    )
                }
            }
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Summary Banner Card
                item {
                    BlueGradientCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isTeacher) "Faculty Assignment Desk" else "Homework Tracker",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = PureWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (isTeacher) {
                                            "$totalCount active tasks • $submittedCount submissions received"
                                        } else {
                                            "$pendingCount pending tasks • $submittedCount submitted"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFDBEAFE)
                                    )
                                }
                                if (isTeacher) {
                                    Button(
                                        onClick = { showPostSheet = true },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = PureWhite,
                                            contentColor = RoyalBlue
                                        ),
                                        shape = RoundedCornerShape(50),
                                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                        modifier = Modifier.testTag("teacher_post_assignment_cta")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Add,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "Post Task",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            val progress = if (totalCount > 0) submittedCount.toFloat() / totalCount.toFloat() else 0f
                            LinearProgressIndicator(
                                progress = { progress },
                                color = PureWhite,
                                trackColor = PureWhite.copy(alpha = 0.28f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(50))
                            )
                        }
                    }
                }

                // Search & Filters
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = uiState.assignmentSearchQuery,
                            onValueChange = onSearchChange,
                            placeholder = { Text("Search homework by title, subject, or teacher...") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = "Search assignments",
                                    tint = PrimaryBlue
                                )
                            },
                            trailingIcon = {
                                if (uiState.assignmentSearchQuery.isNotEmpty()) {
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
                                .testTag("assignments_search_input")
                        )

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(AssignmentFilterTab.entries) { tab ->
                                val selected = tab == uiState.assignmentFilter
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectFilter(tab) },
                                    label = { Text(tab.label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PrimaryBlue,
                                        selectedLabelColor = PureWhite
                                    ),
                                    modifier = Modifier.testTag("assignment_filter_${tab.name.lowercase()}")
                                )
                            }
                            item {
                                FilterChip(
                                    selected = uiState.showAllClassesAssignments,
                                    onClick = onToggleShowAllClasses,
                                    label = {
                                        Text(
                                            if (uiState.showAllClassesAssignments) "All Classes" else uiState.selectedClass.shortName
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = RoyalBlue,
                                        selectedLabelColor = PureWhite
                                    ),
                                    modifier = Modifier.testTag("assignment_class_scope_chip")
                                )
                            }
                        }
                    }
                }

                if (uiState.filteredAssignments.isEmpty()) {
                    item {
                        EmptySearchState(
                            title = "No assignments here",
                            subtitle = if (uiState.assignmentFilter == AssignmentFilterTab.PENDING) {
                                "Great job! No pending homework tasks match your current filters."
                            } else {
                                "Try switching class scope or clearing your search filter."
                            },
                            icon = Icons.AutoMirrored.Rounded.Assignment
                        )
                    }
                } else {
                    items(uiState.filteredAssignments, key = { it.id }) { assignment ->
                        AssignmentItemCard(
                            assignment = assignment,
                            isTeacher = isTeacher,
                            onClick = { selectedAssignment = assignment },
                            onDelete = { onDeleteAssignment(assignment.id) }
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(72.dp)) }
            }
        }
    }

    selectedAssignment?.let { activeItem ->
        val latest = uiState.assignments.find { it.id == activeItem.id } ?: activeItem
        AssignmentDetailAndSubmitSheet(
            assignment = latest,
            isTeacher = isTeacher,
            onDismiss = { selectedAssignment = null },
            onSubmit = { note, fileName ->
                onSubmitAssignment(latest.id, note, fileName)
                selectedAssignment = null
            }
        )
    }

    if (showPostSheet) {
        PostAssignmentModalSheet(
            allClasses = uiState.allClasses,
            defaultClass = uiState.selectedClass,
            onDismiss = { showPostSheet = false },
            onPost = { title, subject, classId, classLabel, desc, dueDate, maxMarks ->
                onPostAssignment(title, subject, classId, classLabel, desc, dueDate, maxMarks)
                showPostSheet = false
            }
        )
    }
}

@Composable
private fun AssignmentItemCard(
    assignment: AssignmentEntity,
    isTeacher: Boolean,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    CrispWhiteCard(
        onClick = onClick,
        borderColor = if (assignment.isSubmitted) SuccessEmerald.copy(alpha = 0.45f) else SoftBlueOutline,
        modifier = Modifier.testTag("assignment_card_${assignment.id}")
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
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = SkyContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = assignment.subject,
                            style = MaterialTheme.typography.labelSmall,
                            color = RoyalBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = IceBlueContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = assignment.classLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = PrimaryBlue,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Surface(
                    color = if (assignment.isSubmitted) SuccessEmeraldBg else HolidayAmberBg,
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = if (assignment.isSubmitted) Icons.Rounded.CheckCircle else Icons.Rounded.PendingActions,
                            contentDescription = null,
                            tint = if (assignment.isSubmitted) SuccessEmerald else HolidayAmber,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (assignment.isSubmitted) "Submitted" else "Pending",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (assignment.isSubmitted) SuccessEmerald else HolidayAmber,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Text(
                text = assignment.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = assignment.description,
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
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CalendarToday,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Due: ${assignment.dueDateLabel} • ${assignment.maxMarks} Marks",
                            style = MaterialTheme.typography.labelMedium,
                            color = PrimaryBlue,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Text(
                        text = "By ${assignment.assignedBy}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (isTeacher) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onDelete,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("delete_assignment_${assignment.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = "Delete assignment",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                } else {
                    Button(
                        onClick = onClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (assignment.isSubmitted) SuccessEmerald else PrimaryBlue
                        ),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        modifier = Modifier.testTag("assignment_action_${assignment.id}")
                    ) {
                        Text(
                            text = if (assignment.isSubmitted) "Submitted" else "Submit",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AssignmentDetailAndSubmitSheet(
    assignment: AssignmentEntity,
    isTeacher: Boolean,
    onDismiss: () -> Unit,
    onSubmit: (submissionNote: String, fileName: String) -> Unit
) {
    val context = LocalContext.current
    var submissionNote by remember(assignment.id) { mutableStateOf(assignment.submissionNote) }
    var attachedFileName by remember(assignment.id) { mutableStateOf(assignment.submittedFileName) }

    val documentPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            var resolvedName = "Homework_Attachment.pdf"
            context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
                val nameIdx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (nameIdx >= 0 && cursor.moveToFirst()) {
                    resolvedName = cursor.getString(nameIdx) ?: resolvedName
                }
            }
            attachedFileName = resolvedName
        }
    }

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
                        text = "${assignment.subject} • ${assignment.classLabel}",
                        style = MaterialTheme.typography.labelMedium,
                        color = RoyalBlue,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = "Due ${assignment.dueDateLabel}",
                    style = MaterialTheme.typography.labelMedium,
                    color = PrimaryBlue,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = assignment.title,
                style = MaterialTheme.typography.headlineSmall,
                color = RoyalBlue,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Assigned by ${assignment.assignedBy} • Max Marks: ${assignment.maxMarks}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Surface(
                color = IceBlueContainer,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, SoftBlueOutline)
            ) {
                Text(
                    text = assignment.description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                )
            }

            if (assignment.isSubmitted) {
                Surface(
                    color = SuccessEmeraldBg,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = SuccessEmerald,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Submitted by ${assignment.submittedByName} on ${assignment.submittedAtLabel}",
                                style = MaterialTheme.typography.labelMedium,
                                color = SuccessEmerald,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (assignment.submissionNote.isNotBlank()) {
                            Text(
                                text = "Notes: ${assignment.submissionNote}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        if (assignment.submittedFileName.isNotBlank()) {
                            Text(
                                text = "Attachment: ${assignment.submittedFileName}",
                                style = MaterialTheme.typography.labelSmall,
                                color = SuccessEmerald
                            )
                        }
                    }
                }
            } else if (!isTeacher) {
                Text(
                    text = "Your Homework Submission",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlue,
                    fontWeight = FontWeight.Bold
                )

                OutlinedTextField(
                    value = submissionNote,
                    onValueChange = { submissionNote = it },
                    label = { Text("Answer Summary / Notebook Notes") },
                    placeholder = { Text("Write your solution summary or remarks for the teacher...") },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("submission_note_input")
                )

                OutlinedButton(
                    onClick = {
                        documentPickerLauncher.launch(arrayOf("application/pdf", "image/*", "*/*"))
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("attach_homework_file_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AttachFile,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (attachedFileName.isBlank()) "Attach PDF / Photo (Optional)" else attachedFileName,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Button(
                    onClick = { onSubmit(submissionNote, attachedFileName) },
                    enabled = submissionNote.trim().isNotEmpty() || attachedFileName.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("confirm_submit_homework_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.UploadFile,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Submit Assignment")
                }
            } else {
                Surface(
                    color = HolidayAmberBg,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Status: Awaiting student submission before ${assignment.dueDateLabel}.",
                        style = MaterialTheme.typography.labelMedium,
                        color = HolidayAmber,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PostAssignmentModalSheet(
    allClasses: List<SchoolClass>,
    defaultClass: SchoolClass,
    onDismiss: () -> Unit,
    onPost: (
        title: String,
        subject: String,
        classId: String,
        classLabel: String,
        description: String,
        dueDateLabel: String,
        maxMarks: Int
    ) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedSubject by remember { mutableStateOf(StudySubject.MATHEMATICS) }
    var selectedClassId by remember { mutableStateOf(defaultClass.id) }
    var selectedClassLabel by remember { mutableStateOf(defaultClass.shortName) }
    var selectedMarks by remember { mutableIntStateOf(20) }

    val defaultDueMillis = remember {
        Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 3) }.timeInMillis
    }
    var dueDateMillis by remember { mutableStateOf(defaultDueMillis) }
    var showDatePicker by remember { mutableStateOf(false) }

    val formattedDueDate = remember(dueDateMillis) {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(dueDateMillis))
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = PureWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Post New Assignment",
                style = MaterialTheme.typography.titleLarge,
                color = RoyalBlue,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Assignment Title") },
                placeholder = { Text("e.g., Trigonometry Practice Sheet") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("post_assignment_title_input")
            )

            Text(
                text = "Subject",
                style = MaterialTheme.typography.labelLarge,
                color = RoyalBlue
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val subjectChoices = StudySubject.entries.filter { it != StudySubject.ALL }
                items(subjectChoices) { subject ->
                    FilterChip(
                        selected = selectedSubject == subject,
                        onClick = { selectedSubject = subject },
                        label = { Text(subject.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryBlue,
                            selectedLabelColor = PureWhite
                        )
                    )
                }
            }

            Text(
                text = "Target Class",
                style = MaterialTheme.typography.labelLarge,
                color = RoyalBlue
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedClassId == "all",
                        onClick = {
                            selectedClassId = "all"
                            selectedClassLabel = "All Classes"
                        },
                        label = { Text("All Classes") }
                    )
                }
                items(allClasses, key = { it.id }) { schoolClass ->
                    FilterChip(
                        selected = selectedClassId == schoolClass.id,
                        onClick = {
                            selectedClassId = schoolClass.id
                            selectedClassLabel = schoolClass.shortName
                        },
                        label = { Text(schoolClass.shortName) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryBlue,
                            selectedLabelColor = PureWhite
                        )
                    )
                }
            }

            Text(
                text = "Submission Deadline & Marks",
                style = MaterialTheme.typography.labelLarge,
                color = RoyalBlue
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { showDatePicker = true },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("assignment_deadline_picker_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CalendarToday,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Due: $formattedDueDate")
                }

                listOf(10, 20, 25).forEach { marks ->
                    FilterChip(
                        selected = selectedMarks == marks,
                        onClick = { selectedMarks = marks },
                        label = { Text("${marks}M") }
                    )
                }
            }

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Homework Instructions") },
                placeholder = { Text("Explain questions, chapter pages, or submission guidelines...") },
                minLines = 3,
                maxLines = 5,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("post_assignment_desc_input")
            )

            Button(
                onClick = {
                    onPost(
                        title,
                        selectedSubject.label,
                        selectedClassId,
                        selectedClassLabel,
                        description,
                        formattedDueDate,
                        selectedMarks
                    )
                },
                enabled = title.trim().isNotEmpty() && description.trim().isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("submit_post_assignment_button")
            ) {
                Text("Publish Assignment")
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = dueDateMillis)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { dueDateMillis = it }
                        showDatePicker = false
                    }
                ) {
                    Text("Set Deadline")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
