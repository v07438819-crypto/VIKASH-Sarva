package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AssignmentDao {

    @Query("SELECT * FROM assignments ORDER BY createdAtMillis DESC")
    fun observeAllAssignments(): Flow<List<AssignmentEntity>>

    @Query("SELECT COUNT(*) FROM assignments")
    suspend fun getAssignmentCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<AssignmentEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: AssignmentEntity)

    @Query(
        """
        UPDATE assignments
        SET isSubmitted = 1,
            submissionNote = :submissionNote,
            submittedFileName = :fileName,
            submittedAtLabel = :submittedAtLabel,
            submittedByName = :submittedByName
        WHERE id = :id
        """
    )
    suspend fun markSubmitted(
        id: String,
        submissionNote: String,
        fileName: String,
        submittedAtLabel: String,
        submittedByName: String
    )

    @Query("DELETE FROM assignments WHERE id = :id")
    suspend fun deleteById(id: String)
}
