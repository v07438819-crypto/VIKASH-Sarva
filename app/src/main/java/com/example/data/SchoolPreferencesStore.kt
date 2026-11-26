package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.UserProfileData
import com.example.model.UserRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.schoolDataStore: DataStore<Preferences> by preferencesDataStore(name = "sages_preferences")

data class StoredPreferences(
    val selectedClassId: String = "class_10",
    val selectedRole: UserRole = UserRole.STUDENT,
    val bookmarkedNoticeIds: Set<String> = emptySet(),
    val bookmarkedMaterialIds: Set<String> = emptySet(),
    val bookmarkedLibraryIds: Set<String> = emptySet(),
    val bestQuizScores: Map<String, Int> = emptyMap(),
    val profileData: UserProfileData = UserProfileData()
)

class SchoolPreferencesStore(private val context: Context) {

    private object Keys {
        val SELECTED_CLASS_ID = stringPreferencesKey("selected_class_id")
        val SELECTED_ROLE = stringPreferencesKey("selected_role")
        val BOOKMARKED_NOTICES = stringSetPreferencesKey("bookmarked_notices")
        val BOOKMARKED_MATERIALS = stringSetPreferencesKey("bookmarked_materials")
        val BOOKMARKED_LIBRARY = stringSetPreferencesKey("bookmarked_library")
        val QUIZ_BEST_SCORES = stringPreferencesKey("quiz_best_scores")
        val STUDENT_NAME = stringPreferencesKey("profile_student_name")
        val STUDENT_ROLL = stringPreferencesKey("profile_student_roll")
        val STUDENT_HOUSE = stringPreferencesKey("profile_student_house")
        val TEACHER_NAME = stringPreferencesKey("profile_teacher_name")
        val TEACHER_DEPARTMENT = stringPreferencesKey("profile_teacher_department")
    }

    val preferencesFlow: Flow<StoredPreferences> = context.schoolDataStore.data.map { prefs ->
        val roleName = prefs[Keys.SELECTED_ROLE] ?: UserRole.STUDENT.name
        val role = runCatching { UserRole.valueOf(roleName) }.getOrDefault(UserRole.STUDENT)
        val rawScores = prefs[Keys.QUIZ_BEST_SCORES].orEmpty()
        val parsedScores = rawScores
            .split("|")
            .mapNotNull { entry ->
                val parts = entry.split(":")
                if (parts.size == 2) {
                    val score = parts[1].toIntOrNull()
                    if (score != null) parts[0] to score else null
                } else null
            }
            .toMap()

        val defaults = UserProfileData()
        val profile = UserProfileData(
            studentName = prefs[Keys.STUDENT_NAME] ?: defaults.studentName,
            studentRollNumber = prefs[Keys.STUDENT_ROLL] ?: defaults.studentRollNumber,
            studentHouse = prefs[Keys.STUDENT_HOUSE] ?: defaults.studentHouse,
            teacherName = prefs[Keys.TEACHER_NAME] ?: defaults.teacherName,
            teacherDepartment = prefs[Keys.TEACHER_DEPARTMENT] ?: defaults.teacherDepartment
        )

        StoredPreferences(
            selectedClassId = prefs[Keys.SELECTED_CLASS_ID] ?: "class_10",
            selectedRole = role,
            bookmarkedNoticeIds = prefs[Keys.BOOKMARKED_NOTICES] ?: emptySet(),
            bookmarkedMaterialIds = prefs[Keys.BOOKMARKED_MATERIALS] ?: emptySet(),
            bookmarkedLibraryIds = prefs[Keys.BOOKMARKED_LIBRARY] ?: emptySet(),
            bestQuizScores = parsedScores,
            profileData = profile
        )
    }

    suspend fun setSelectedClass(classId: String) {
        context.schoolDataStore.edit { prefs ->
            prefs[Keys.SELECTED_CLASS_ID] = classId
        }
    }

    suspend fun setSelectedRole(role: UserRole) {
        context.schoolDataStore.edit { prefs ->
            prefs[Keys.SELECTED_ROLE] = role.name
        }
    }

    suspend fun updateProfile(
        studentName: String,
        studentRoll: String,
        studentHouse: String,
        teacherName: String,
        teacherDepartment: String
    ) {
        context.schoolDataStore.edit { prefs ->
            prefs[Keys.STUDENT_NAME] = studentName.trim().ifEmpty { "Aarav Verma" }
            prefs[Keys.STUDENT_ROLL] = studentRoll.trim().ifEmpty { "14" }
            prefs[Keys.STUDENT_HOUSE] = studentHouse.trim().ifEmpty { "Mahanadi (Blue House)" }
            prefs[Keys.TEACHER_NAME] = teacherName.trim().ifEmpty { "Mrs. Meenakshi Patel" }
            prefs[Keys.TEACHER_DEPARTMENT] = teacherDepartment.trim().ifEmpty { "Mathematics & STEM Faculty" }
        }
    }

    suspend fun toggleNoticeBookmark(noticeId: String) {
        context.schoolDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_NOTICES] ?: emptySet()
            prefs[Keys.BOOKMARKED_NOTICES] = if (noticeId in current) current - noticeId else current + noticeId
        }
    }

    suspend fun toggleMaterialBookmark(materialId: String) {
        context.schoolDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_MATERIALS] ?: emptySet()
            prefs[Keys.BOOKMARKED_MATERIALS] = if (materialId in current) current - materialId else current + materialId
        }
    }

    suspend fun toggleLibraryBookmark(libraryId: String) {
        context.schoolDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_LIBRARY] ?: emptySet()
            prefs[Keys.BOOKMARKED_LIBRARY] = if (libraryId in current) current - libraryId else current + libraryId
        }
    }

    suspend fun saveQuizBestScore(quizId: String, score: Int) {
        context.schoolDataStore.edit { prefs ->
            val currentRaw = prefs[Keys.QUIZ_BEST_SCORES].orEmpty()
            val map = currentRaw
                .split("|")
                .mapNotNull { entry ->
                    val parts = entry.split(":")
                    if (parts.size == 2) parts[0] to (parts[1].toIntOrNull() ?: 0) else null
                }
                .toMap()
                .toMutableMap()
            val existing = map[quizId] ?: 0
            if (score >= existing) {
                map[quizId] = score
                prefs[Keys.QUIZ_BEST_SCORES] = map.entries.joinToString("|") { "${it.key}:${it.value}" }
            }
        }
    }
}
