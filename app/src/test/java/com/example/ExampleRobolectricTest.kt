package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.SchoolDataRepository
import com.example.model.DayOfWeekTab
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read app name from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Atmanand School", appName)
    }

    @Test
    fun `repository provides notices, timetables, notes, quizzes, and school contact`() {
        assertTrue(SchoolDataRepository.initialNotices.isNotEmpty())
        assertTrue(SchoolDataRepository.studyMaterials.isNotEmpty())
        assertTrue(SchoolDataRepository.quizTopics.all { it.questions.size == 5 })
        val schedule = SchoolDataRepository.getTimetableFor("class_10", DayOfWeekTab.MON)
        assertTrue(schedule.any { !it.isBreak } && schedule.any { it.isBreak })
        assertTrue(SchoolDataRepository.schoolContactInfo.principalMessage.isNotBlank())
    }
}
