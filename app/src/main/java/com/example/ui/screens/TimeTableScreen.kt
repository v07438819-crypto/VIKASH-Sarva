package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FreeBreakfast
import androidx.compose.material.icons.rounded.MeetingRoom
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.DayOfWeekTab
import com.example.model.SchoolClass
import com.example.model.TimetablePeriod
import com.example.ui.SchoolUiState
import com.example.ui.components.CrispWhiteCard
import com.example.ui.components.SchoolLogoHeaderBar
import com.example.ui.theme.HolidayAmber
import com.example.ui.theme.HolidayAmberBg
import com.example.ui.theme.IceBlueContainer
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SoftBlueOutline

@Composable
fun TimeTableScreen(
    uiState: SchoolUiState,
    onSelectClass: (SchoolClass) -> Unit,
    onSelectDay: (DayOfWeekTab) -> Unit,
    onOpenSchoolInfo: () -> Unit,
    onOpenProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        SchoolLogoHeaderBar(
            onSchoolInfoClick = onOpenSchoolInfo,
            onProfileClick = onOpenProfile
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "Class Time Table",
                            style = MaterialTheme.typography.headlineMedium,
                            color = RoyalBlue,
                            fontWeight = FontWeight.Bold
                        )

                        // Class-wise selector row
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
                                    modifier = Modifier.testTag("timetable_class_${schoolClass.id}")
                                )
                            }
                        }

                        // Class Metadata Card
                        Surface(
                            color = SkyContainer,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, SoftBlueOutline)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = uiState.selectedClass.displayName,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = RoyalBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Class Teacher: ${uiState.selectedClass.classTeacher}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Surface(
                                    color = PureWhite,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = uiState.selectedClass.room,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = PrimaryBlue,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }

                        // Mon-Sat Day Tabs
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            DayOfWeekTab.entries.forEach { day ->
                                val isSelected = day == uiState.selectedDay
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { onSelectDay(day) }
                                        .testTag("timetable_day_${day.name.lowercase()}"),
                                    color = if (isSelected) PrimaryBlue else PureWhite,
                                    border = BorderStroke(1.dp, if (isSelected) PrimaryBlue else SoftBlueOutline),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.padding(vertical = 12.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = day.shortLabel,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (isSelected) PureWhite else RoyalBlue,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                items(uiState.currentTimetable) { period ->
                    if (period.isBreak) {
                        RecessBreakRow(period = period)
                    } else {
                        TimetablePeriodCard(period = period)
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun RecessBreakRow(period: TimetablePeriod) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = HolidayAmberBg,
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.FreeBreakfast,
                    contentDescription = "Recess Break",
                    tint = HolidayAmber,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = period.breakLabel,
                    style = MaterialTheme.typography.titleSmall,
                    color = HolidayAmber,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = period.timeRange,
                style = MaterialTheme.typography.labelSmall,
                color = HolidayAmber
            )
        }
    }
}

@Composable
private fun TimetablePeriodCard(period: TimetablePeriod) {
    CrispWhiteCard(
        borderColor = SoftBlueOutline,
        modifier = Modifier.testTag("timetable_period_${period.periodNumber}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = IceBlueContainer,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, SoftBlueOutline),
                modifier = Modifier.size(56.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "P${period.periodNumber}",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlue,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = period.subject,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Person,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = period.teacherName,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = period.timeRange,
                            style = MaterialTheme.typography.labelSmall,
                            color = PrimaryBlue
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MeetingRoom,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = period.roomNumber,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
