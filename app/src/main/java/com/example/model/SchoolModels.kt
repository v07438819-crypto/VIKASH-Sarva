package com.example.model

enum class UserRole(val label: String) {
    STUDENT("Student"),
    TEACHER("Teacher")
}

data class UserProfileData(
    val studentName: String = "Aarav Verma",
    val studentRollNumber: String = "14",
    val studentHouse: String = "Mahanadi (Blue House)",
    val teacherName: String = "Mrs. Meenakshi Patel",
    val teacherEmployeeId: String = "SAGES-FAC-042",
    val teacherDepartment: String = "Mathematics & STEM Faculty",
    val email: String = "aarav.verma@sages.edu.in",
    val teacherEmail: String = "meenakshi.patel@sages.edu.in"
)

data class SchoolClass(
    val id: String,
    val displayName: String,
    val shortName: String,
    val section: String,
    val classTeacher: String,
    val room: String
)

enum class NoticeCategory(val label: String) {
    ALL("All"),
    ANNOUNCEMENT("Announcements"),
    HOLIDAY("Holidays"),
    EXAM("Exams"),
    EVENT("Events")
}

data class NoticeItem(
    val id: String,
    val title: String,
    val summary: String,
    val body: String,
    val dateLabel: String,
    val category: NoticeCategory,
    val targetAudience: String,
    val postedBy: String,
    val isPinned: Boolean = false
)

enum class DayOfWeekTab(val shortLabel: String, val fullLabel: String) {
    MON("Mon", "Monday"),
    TUE("Tue", "Tuesday"),
    WED("Wed", "Wednesday"),
    THU("Thu", "Thursday"),
    FRI("Fri", "Friday"),
    SAT("Sat", "Saturday")
}

data class TimetablePeriod(
    val periodNumber: Int,
    val timeRange: String,
    val subject: String,
    val teacherName: String,
    val roomNumber: String,
    val isBreak: Boolean = false,
    val breakLabel: String = ""
)

enum class StudySubject(val label: String) {
    ALL("All Subjects"),
    MATHEMATICS("Mathematics"),
    SCIENCE("Science"),
    ENGLISH("English"),
    SOCIAL_SCIENCE("Social Science"),
    HINDI("Hindi"),
    COMPUTER("Computer")
}

data class StudyMaterial(
    val id: String,
    val title: String,
    val subject: StudySubject,
    val classRange: String,
    val chapterLabel: String,
    val fileSizeLabel: String,
    val updatedDate: String,
    val overview: String,
    val keyPoints: List<String>,
    val formulasOrRules: List<String>,
    val workedExampleTitle: String,
    val workedExampleBody: String
)

data class QuizQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class QuizTopic(
    val id: String,
    val title: String,
    val subject: StudySubject,
    val classLevel: String,
    val difficulty: String,
    val durationMinutes: Int,
    val description: String,
    val questions: List<QuizQuestion>
)

data class SchoolContactInfo(
    val schoolName: String,
    val shortCode: String,
    val affiliationText: String,
    val motto: String,
    val address: String,
    val phonePrimary: String,
    val phoneOffice: String,
    val email: String,
    val website: String,
    val officeHours: String,
    val principalName: String,
    val principalDesignation: String,
    val principalMessage: String,
    val highlights: List<Pair<String, String>>
)

enum class AssignmentFilterTab(val label: String) {
    ALL("All"),
    PENDING("Pending"),
    SUBMITTED("Submitted")
}

enum class LibraryResourceType(val label: String) {
    ALL("All"),
    EBOOK("E-Books"),
    REFERENCE("Reference")
}

data class DigitalLibraryItem(
    val id: String,
    val title: String,
    val authorOrPublisher: String,
    val subject: StudySubject,
    val type: LibraryResourceType,
    val classRange: String,
    val editionLabel: String,
    val lengthLabel: String,
    val summary: String,
    val chapters: List<String>,
    val sampleExcerpt: String
)
