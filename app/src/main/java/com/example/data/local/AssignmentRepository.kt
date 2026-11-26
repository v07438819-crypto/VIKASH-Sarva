package com.example.data.local

import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AssignmentRepository(private val dao: AssignmentDao) {

    val allAssignments: Flow<List<AssignmentEntity>> = dao.observeAllAssignments()

    suspend fun seedInitialAssignmentsIfEmpty() {
        if (dao.getAssignmentCount() > 0) return
        val now = System.currentTimeMillis()
        val initialItems = listOf(
            AssignmentEntity(
                id = "hw_math_10",
                title = "Quadratic Equations Word Problems Set",
                subject = "Mathematics",
                classId = "class_10",
                classLabel = "Class 10",
                description = "Solve Exercise 4.3 Questions 1 to 6 in your fair notebook. Show discriminant checks clearly before finding the roots.",
                dueDateLabel = "29 Nov 2026",
                maxMarks = 20,
                assignedBy = "Mrs. Meenakshi Patel",
                createdAtMillis = now - 10_000L
            ),
            AssignmentEntity(
                id = "hw_sci_10",
                title = "Ray Diagrams for Concave & Convex Mirrors",
                subject = "Science",
                classId = "class_10",
                classLabel = "Class 10",
                description = "Draw neat labeled ray diagrams for all 6 object positions of a concave mirror and verify magnification signs.",
                dueDateLabel = "30 Nov 2026",
                maxMarks = 15,
                assignedBy = "Mr. Sandeep Tiwari",
                createdAtMillis = now - 20_000L
            ),
            AssignmentEntity(
                id = "hw_eng_all",
                title = "Formal Letter: Science Exhibition Invitation",
                subject = "English",
                classId = "all",
                classLabel = "All Classes",
                description = "Draft a formal invitation letter (120–150 words) inviting district education mentors to our Annual Science & Robotics Expo.",
                dueDateLabel = "02 Dec 2026",
                maxMarks = 10,
                assignedBy = "Ms. Priya Nair",
                createdAtMillis = now - 30_000L
            ),
            AssignmentEntity(
                id = "hw_sst_10",
                title = "Federalism & Three-Tier Panchayati Raj Chart",
                subject = "Social Science",
                classId = "class_10",
                classLabel = "Class 10",
                description = "Prepare a comparison table of Union, State, and Concurrent Lists with 5 real constitutional examples each.",
                dueDateLabel = "04 Dec 2026",
                maxMarks = 20,
                assignedBy = "Mrs. Kavita Sharma",
                createdAtMillis = now - 40_000L,
                isSubmitted = true,
                submissionNote = "Completed comparison chart for all three lists with 6 examples per category.",
                submittedFileName = "Federalism_Chart_Aarav.pdf",
                submittedAtLabel = "25 Nov 2026",
                submittedByName = "Aarav Verma"
            ),
            AssignmentEntity(
                id = "hw_cs_11",
                title = "Python Functions & List Slicing Lab Sheet",
                subject = "Computer",
                classId = "class_11",
                classLabel = "Class 11",
                description = "Write clean Python functions for prime check, Fibonacci series, and even-index list slicing with sample outputs.",
                dueDateLabel = "01 Dec 2026",
                maxMarks = 25,
                assignedBy = "Mr. Deepak Sahu",
                createdAtMillis = now - 50_000L
            ),
            AssignmentEntity(
                id = "hw_math_8",
                title = "Linear Equations Practice Worksheet",
                subject = "Mathematics",
                classId = "class_8",
                classLabel = "Class 8",
                description = "Complete Questions 1–10 from Chapter 2 Linear Equations in One Variable and verify each solution.",
                dueDateLabel = "01 Dec 2026",
                maxMarks = 20,
                assignedBy = "Mrs. Kavita Sharma",
                createdAtMillis = now - 60_000L
            )
        )
        dao.insertAll(initialItems)
    }

    suspend fun postAssignment(
        title: String,
        subject: String,
        classId: String,
        classLabel: String,
        description: String,
        dueDateLabel: String,
        maxMarks: Int,
        assignedBy: String
    ) {
        val item = AssignmentEntity(
            id = "hw_${System.currentTimeMillis()}",
            title = title.trim(),
            subject = subject,
            classId = classId,
            classLabel = classLabel,
            description = description.trim(),
            dueDateLabel = dueDateLabel.trim(),
            maxMarks = maxMarks,
            assignedBy = assignedBy,
            createdAtMillis = System.currentTimeMillis()
        )
        dao.insert(item)
    }

    suspend fun submitAssignment(
        assignmentId: String,
        submissionNote: String,
        fileName: String,
        submittedByName: String
    ) {
        val submittedAt = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date())
        dao.markSubmitted(
            id = assignmentId,
            submissionNote = submissionNote.trim(),
            fileName = fileName.trim(),
            submittedAtLabel = submittedAt,
            submittedByName = submittedByName
        )
    }

    suspend fun deleteAssignment(assignmentId: String) {
        dao.deleteById(assignmentId)
    }
}
