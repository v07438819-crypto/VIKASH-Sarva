package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "assignments")
data class AssignmentEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subject: String,
    val classId: String,
    val classLabel: String,
    val description: String,
    val dueDateLabel: String,
    val maxMarks: Int,
    val assignedBy: String,
    val createdAtMillis: Long,
    val isSubmitted: Boolean = false,
    val submissionNote: String = "",
    val submittedFileName: String = "",
    val submittedAtLabel: String = "",
    val submittedByName: String = ""
)
