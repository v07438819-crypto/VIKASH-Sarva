package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.SchoolDataRepository
import com.example.data.SchoolPreferencesStore
import com.example.data.local.AssignmentEntity
import com.example.data.local.AssignmentRepository
import com.example.data.local.SchoolDatabase
import com.example.model.AssignmentFilterTab
import com.example.model.DayOfWeekTab
import com.example.model.DigitalLibraryItem
import com.example.model.LibraryResourceType
import com.example.model.NoticeCategory
import com.example.model.NoticeItem
import com.example.model.QuizTopic
import com.example.model.SchoolClass
import com.example.model.StudyMaterial
import com.example.model.StudySubject
import com.example.model.TimetablePeriod
import com.example.model.UserProfileData
import com.example.model.UserRole
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class ActiveQuizSession(
    val topic: QuizTopic,
    val currentQuestionIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val isSubmitted: Boolean = false,
    val elapsedSeconds: Int = 0
) {
    val currentQuestion get() = topic.questions[currentQuestionIndex]
    val answeredCount get() = selectedAnswers.size
    val totalQuestions get() = topic.questions.size
    val score: Int
        get() = topic.questions.indices.count { index ->
            selectedAnswers[index] == topic.questions[index].correctIndex
        }
}

data class SchoolUiState(
    val selectedRole: UserRole = UserRole.STUDENT,
    val selectedClass: SchoolClass = SchoolDataRepository.schoolClasses[4], // Class 10
    val allClasses: List<SchoolClass> = SchoolDataRepository.schoolClasses,
    val notices: List<NoticeItem> = SchoolDataRepository.initialNotices,
    val noticeCategory: NoticeCategory = NoticeCategory.ALL,
    val noticeSearchQuery: String = "",
    val bookmarkedNoticeIds: Set<String> = emptySet(),
    val selectedDay: DayOfWeekTab = currentWeekdayTab(),
    val selectedSubject: StudySubject = StudySubject.ALL,
    val notesSearchQuery: String = "",
    val showBookmarkedNotesOnly: Boolean = false,
    val bookmarkedMaterialIds: Set<String> = emptySet(),
    val studyMaterials: List<StudyMaterial> = SchoolDataRepository.studyMaterials,
    val quizTopics: List<QuizTopic> = SchoolDataRepository.quizTopics,
    val bestQuizScores: Map<String, Int> = emptyMap(),
    val activeQuizSession: ActiveQuizSession? = null,
    val schoolInfo: com.example.model.SchoolContactInfo = SchoolDataRepository.schoolContactInfo,
    val userProfile: UserProfileData = UserProfileData(),
    val assignments: List<AssignmentEntity> = emptyList(),
    val assignmentFilter: AssignmentFilterTab = AssignmentFilterTab.ALL,
    val assignmentSearchQuery: String = "",
    val showAllClassesAssignments: Boolean = false,
    val libraryItems: List<DigitalLibraryItem> = SchoolDataRepository.digitalLibraryItems,
    val librarySubjectFilter: StudySubject = StudySubject.ALL,
    val libraryTypeFilter: LibraryResourceType = LibraryResourceType.ALL,
    val librarySearchQuery: String = "",
    val showSavedLibraryOnly: Boolean = false,
    val bookmarkedLibraryIds: Set<String> = emptySet()
) {
    val filteredNotices: List<NoticeItem>
        get() = notices.filter { item ->
            val matchesCategory = noticeCategory == NoticeCategory.ALL || item.category == noticeCategory
            val q = noticeSearchQuery.trim()
            val matchesQuery = q.isEmpty() ||
                item.title.contains(q, ignoreCase = true) ||
                item.summary.contains(q, ignoreCase = true) ||
                item.targetAudience.contains(q, ignoreCase = true)
            matchesCategory && matchesQuery
        }

    val currentTimetable: List<TimetablePeriod>
        get() = SchoolDataRepository.getTimetableFor(selectedClass.id, selectedDay)

    val filteredMaterials: List<StudyMaterial>
        get() = studyMaterials.filter { item ->
            val matchesSubject = selectedSubject == StudySubject.ALL || item.subject == selectedSubject
            val matchesBookmark = !showBookmarkedNotesOnly || item.id in bookmarkedMaterialIds
            val q = notesSearchQuery.trim()
            val matchesQuery = q.isEmpty() ||
                item.title.contains(q, ignoreCase = true) ||
                item.chapterLabel.contains(q, ignoreCase = true) ||
                item.subject.label.contains(q, ignoreCase = true)
            matchesSubject && matchesBookmark && matchesQuery
        }

    val classScopedAssignments: List<AssignmentEntity>
        get() = assignments.filter { item ->
            showAllClassesAssignments || item.classId == selectedClass.id || item.classId == "all"
        }

    val pendingHomeworkCount: Int
        get() = assignments.count { item ->
            (item.classId == selectedClass.id || item.classId == "all") && !item.isSubmitted
        }

    val filteredAssignments: List<AssignmentEntity>
        get() = classScopedAssignments.filter { item ->
            val matchesStatus = when (assignmentFilter) {
                AssignmentFilterTab.ALL -> true
                AssignmentFilterTab.PENDING -> !item.isSubmitted
                AssignmentFilterTab.SUBMITTED -> item.isSubmitted
            }
            val q = assignmentSearchQuery.trim()
            val matchesQuery = q.isEmpty() ||
                item.title.contains(q, ignoreCase = true) ||
                item.subject.contains(q, ignoreCase = true) ||
                item.assignedBy.contains(q, ignoreCase = true)
            matchesStatus && matchesQuery
        }

    val filteredLibraryItems: List<DigitalLibraryItem>
        get() = libraryItems.filter { item ->
            val matchesSubject = librarySubjectFilter == StudySubject.ALL || item.subject == librarySubjectFilter
            val matchesType = libraryTypeFilter == LibraryResourceType.ALL || item.type == libraryTypeFilter
            val matchesSaved = !showSavedLibraryOnly || item.id in bookmarkedLibraryIds
            val q = librarySearchQuery.trim()
            val matchesQuery = q.isEmpty() ||
                item.title.contains(q, ignoreCase = true) ||
                item.authorOrPublisher.contains(q, ignoreCase = true) ||
                item.subject.label.contains(q, ignoreCase = true) ||
                item.summary.contains(q, ignoreCase = true) ||
                item.chapters.any { it.contains(q, ignoreCase = true) }
            matchesSubject && matchesType && matchesSaved && matchesQuery
        }
}

private fun currentWeekdayTab(): DayOfWeekTab {
    return when (Calendar.getInstance().get(Calendar.DAY_OF_WEEK)) {
        Calendar.TUESDAY -> DayOfWeekTab.TUE
        Calendar.WEDNESDAY -> DayOfWeekTab.WED
        Calendar.THURSDAY -> DayOfWeekTab.THU
        Calendar.FRIDAY -> DayOfWeekTab.FRI
        Calendar.SATURDAY -> DayOfWeekTab.SAT
        else -> DayOfWeekTab.MON
    }
}

class SchoolViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsStore = SchoolPreferencesStore(application.applicationContext)
    private val assignmentRepository = AssignmentRepository(
        SchoolDatabase.getInstance(application.applicationContext).assignmentDao()
    )
    private val _uiState = MutableStateFlow(SchoolUiState())
    val uiState: StateFlow<SchoolUiState> = _uiState.asStateFlow()

    private var quizTimerJob: Job? = null

    init {
        viewModelScope.launch {
            assignmentRepository.seedInitialAssignmentsIfEmpty()
        }
        viewModelScope.launch {
            assignmentRepository.allAssignments.collect { list ->
                _uiState.update { it.copy(assignments = list) }
            }
        }
        viewModelScope.launch {
            prefsStore.preferencesFlow.collect { stored ->
                val matchedClass = SchoolDataRepository.schoolClasses.find { it.id == stored.selectedClassId }
                    ?: SchoolDataRepository.schoolClasses[4]
                _uiState.update { state ->
                    state.copy(
                        selectedRole = stored.selectedRole,
                        selectedClass = matchedClass,
                        bookmarkedNoticeIds = stored.bookmarkedNoticeIds,
                        bookmarkedMaterialIds = stored.bookmarkedMaterialIds,
                        bookmarkedLibraryIds = stored.bookmarkedLibraryIds,
                        bestQuizScores = stored.bestQuizScores,
                        userProfile = stored.profileData
                    )
                }
            }
        }
    }

    fun selectLibrarySubject(subject: StudySubject) {
        _uiState.update { it.copy(librarySubjectFilter = subject) }
    }

    fun selectLibraryType(type: LibraryResourceType) {
        _uiState.update { it.copy(libraryTypeFilter = type) }
    }

    fun updateLibrarySearch(query: String) {
        _uiState.update { it.copy(librarySearchQuery = query) }
    }

    fun toggleSavedLibraryOnly() {
        _uiState.update { it.copy(showSavedLibraryOnly = !it.showSavedLibraryOnly) }
    }

    fun toggleLibraryBookmark(libraryId: String) {
        viewModelScope.launch { prefsStore.toggleLibraryBookmark(libraryId) }
    }

    fun getStudyMaterialOrLibraryPdf(id: String): StudyMaterial? {
        val studyMatch = _uiState.value.studyMaterials.find { it.id == id }
        if (studyMatch != null) return studyMatch
        val libItem = _uiState.value.libraryItems.find { it.id == id } ?: return null
        return StudyMaterial(
            id = libItem.id,
            title = libItem.title,
            subject = libItem.subject,
            classRange = libItem.classRange,
            chapterLabel = "${libItem.type.label} • ${libItem.editionLabel}",
            fileSizeLabel = libItem.lengthLabel,
            updatedDate = "Nov 2026",
            overview = libItem.summary,
            keyPoints = libItem.chapters,
            formulasOrRules = listOf(
                "Author / Curated By: ${libItem.authorOrPublisher}",
                "Resource Format: ${libItem.type.label} (${libItem.lengthLabel})",
                "Recommended For: ${libItem.classRange}"
            ),
            workedExampleTitle = "Featured Excerpt & Study Preview",
            workedExampleBody = libItem.sampleExcerpt
        )
    }

    fun selectAssignmentFilter(filter: AssignmentFilterTab) {
        _uiState.update { it.copy(assignmentFilter = filter) }
    }

    fun updateAssignmentSearch(query: String) {
        _uiState.update { it.copy(assignmentSearchQuery = query) }
    }

    fun toggleShowAllClassesAssignments() {
        _uiState.update { it.copy(showAllClassesAssignments = !it.showAllClassesAssignments) }
    }

    fun postAssignment(
        title: String,
        subject: String,
        classId: String,
        classLabel: String,
        description: String,
        dueDateLabel: String,
        maxMarks: Int
    ) {
        if (title.trim().isEmpty()) return
        val teacherName = _uiState.value.userProfile.teacherName
        viewModelScope.launch {
            assignmentRepository.postAssignment(
                title = title,
                subject = subject,
                classId = classId,
                classLabel = classLabel,
                description = description,
                dueDateLabel = dueDateLabel,
                maxMarks = maxMarks,
                assignedBy = teacherName
            )
        }
    }

    fun submitAssignment(
        assignmentId: String,
        submissionNote: String,
        fileName: String
    ) {
        val studentName = _uiState.value.userProfile.studentName
        viewModelScope.launch {
            assignmentRepository.submitAssignment(
                assignmentId = assignmentId,
                submissionNote = submissionNote,
                fileName = fileName,
                submittedByName = studentName
            )
        }
    }

    fun deleteAssignment(assignmentId: String) {
        viewModelScope.launch {
            assignmentRepository.deleteAssignment(assignmentId)
        }
    }

    fun updateUserProfile(
        studentName: String,
        studentRoll: String,
        studentHouse: String,
        teacherName: String,
        teacherDepartment: String
    ) {
        viewModelScope.launch {
            prefsStore.updateProfile(
                studentName = studentName,
                studentRoll = studentRoll,
                studentHouse = studentHouse,
                teacherName = teacherName,
                teacherDepartment = teacherDepartment
            )
        }
    }

    fun selectRole(role: UserRole) {
        _uiState.update { it.copy(selectedRole = role) }
        viewModelScope.launch { prefsStore.setSelectedRole(role) }
    }

    fun selectClass(schoolClass: SchoolClass) {
        _uiState.update { it.copy(selectedClass = schoolClass) }
        viewModelScope.launch { prefsStore.setSelectedClass(schoolClass.id) }
    }

    fun selectNoticeCategory(category: NoticeCategory) {
        _uiState.update { it.copy(noticeCategory = category) }
    }

    fun updateNoticeSearch(query: String) {
        _uiState.update { it.copy(noticeSearchQuery = query) }
    }

    fun toggleNoticeBookmark(noticeId: String) {
        viewModelScope.launch { prefsStore.toggleNoticeBookmark(noticeId) }
    }

    fun publishNotice(
        title: String,
        summary: String,
        body: String,
        category: NoticeCategory,
        targetAudience: String
    ) {
        val cleanTitle = title.trim()
        val cleanSummary = summary.trim().ifEmpty { body.trim().take(120) }
        val cleanBody = body.trim().ifEmpty { cleanSummary }
        if (cleanTitle.isEmpty()) return

        val dateLabel = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
        val newNotice = NoticeItem(
            id = "notice_${System.currentTimeMillis()}",
            title = cleanTitle,
            summary = cleanSummary,
            body = cleanBody,
            dateLabel = dateLabel,
            category = if (category == NoticeCategory.ALL) NoticeCategory.ANNOUNCEMENT else category,
            targetAudience = targetAudience.trim().ifEmpty { "All Classes" },
            postedBy = "Faculty Notice Desk",
            isPinned = true
        )
        _uiState.update { state ->
            state.copy(notices = listOf(newNotice) + state.notices)
        }
    }

    fun selectDay(day: DayOfWeekTab) {
        _uiState.update { it.copy(selectedDay = day) }
    }

    fun selectStudySubject(subject: StudySubject) {
        _uiState.update { it.copy(selectedSubject = subject) }
    }

    fun updateNotesSearch(query: String) {
        _uiState.update { it.copy(notesSearchQuery = query) }
    }

    fun toggleBookmarkedNotesOnly() {
        _uiState.update { it.copy(showBookmarkedNotesOnly = !it.showBookmarkedNotesOnly) }
    }

    fun toggleMaterialBookmark(materialId: String) {
        viewModelScope.launch { prefsStore.toggleMaterialBookmark(materialId) }
    }

    fun startQuiz(topic: QuizTopic) {
        quizTimerJob?.cancel()
        _uiState.update {
            it.copy(activeQuizSession = ActiveQuizSession(topic = topic))
        }
        quizTimerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                _uiState.update { state ->
                    val session = state.activeQuizSession
                    if (session != null && !session.isSubmitted) {
                        state.copy(activeQuizSession = session.copy(elapsedSeconds = session.elapsedSeconds + 1))
                    } else {
                        state
                    }
                }
            }
        }
    }

    fun selectQuizOption(questionIndex: Int, optionIndex: Int) {
        _uiState.update { state ->
            val session = state.activeQuizSession ?: return@update state
            if (session.isSubmitted) return@update state
            val updated = session.selectedAnswers.toMutableMap().apply {
                this[questionIndex] = optionIndex
            }
            state.copy(activeQuizSession = session.copy(selectedAnswers = updated))
        }
    }

    fun goToQuizQuestion(index: Int) {
        _uiState.update { state ->
            val session = state.activeQuizSession ?: return@update state
            val bounded = index.coerceIn(0, session.totalQuestions - 1)
            state.copy(activeQuizSession = session.copy(currentQuestionIndex = bounded))
        }
    }

    fun submitQuiz() {
        quizTimerJob?.cancel()
        val session = _uiState.value.activeQuizSession ?: return
        val finalScore = session.score
        _uiState.update { state ->
            state.copy(activeQuizSession = session.copy(isSubmitted = true))
        }
        viewModelScope.launch {
            prefsStore.saveQuizBestScore(session.topic.id, finalScore)
        }
    }

    fun exitQuiz() {
        quizTimerJob?.cancel()
        _uiState.update { it.copy(activeQuizSession = null) }
    }

    fun getStudyMaterialById(id: String): StudyMaterial? {
        return _uiState.value.studyMaterials.find { it.id == id }
    }

    override fun onCleared() {
        quizTimerJob?.cancel()
        super.onCleared()
    }
}
