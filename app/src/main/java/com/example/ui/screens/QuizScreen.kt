package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.QuizTopic
import com.example.model.UserRole
import com.example.ui.ActiveQuizSession
import com.example.ui.SchoolUiState
import com.example.ui.components.BlueGradientCard
import com.example.ui.components.CrispWhiteCard
import com.example.ui.components.SchoolLogoHeaderBar
import com.example.ui.theme.IceBlueContainer
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SoftBlueOutline
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.SuccessEmeraldBg
import com.example.ui.theme.UrgentRose
import com.example.ui.theme.UrgentRoseBg

@Composable
fun QuizScreen(
    uiState: SchoolUiState,
    onStartQuiz: (QuizTopic) -> Unit,
    onSelectOption: (questionIndex: Int, optionIndex: Int) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onSubmitQuiz: () -> Unit,
    onExitQuiz: () -> Unit,
    onOpenSchoolInfo: () -> Unit,
    onOpenProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeSession = uiState.activeQuizSession

    if (activeSession != null) {
        BackHandler(onBack = onExitQuiz)
        if (activeSession.isSubmitted) {
            QuizResultReviewView(
                session = activeSession,
                onRetry = { onStartQuiz(activeSession.topic) },
                onBackToHub = onExitQuiz,
                modifier = modifier
            )
        } else {
            ActiveQuizRunnerView(
                session = activeSession,
                isTeacherMode = uiState.selectedRole == UserRole.TEACHER,
                onSelectOption = onSelectOption,
                onGoToQuestion = onGoToQuestion,
                onSubmitQuiz = onSubmitQuiz,
                onExitQuiz = onExitQuiz,
                modifier = modifier
            )
        }
    } else {
        QuizHubView(
            uiState = uiState,
            onStartQuiz = onStartQuiz,
            onOpenSchoolInfo = onOpenSchoolInfo,
            onOpenProfile = onOpenProfile,
            modifier = modifier
        )
    }
}

@Composable
private fun QuizHubView(
    uiState: SchoolUiState,
    onStartQuiz: (QuizTopic) -> Unit,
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
                    val completedCount = uiState.bestQuizScores.size
                    BlueGradientCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "Interactive Practice Quizzes",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = PureWhite,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Timed MCQs with instant explanations across core subjects",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFDBEAFE)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Surface(
                                    color = PureWhite.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "$completedCount / ${uiState.quizTopics.size} Quizzes Attempted",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = PureWhite,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                    )
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(PureWhite.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = null,
                                    tint = PureWhite,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }
                    }
                }

                items(uiState.quizTopics, key = { it.id }) { topic ->
                    val bestScore = uiState.bestQuizScores[topic.id]
                    CrispWhiteCard(
                        onClick = { onStartQuiz(topic) },
                        borderColor = SoftBlueOutline,
                        modifier = Modifier.testTag("quiz_topic_card_${topic.id}")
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
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Surface(
                                        color = SkyContainer,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = topic.subject.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = RoyalBlue,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    Surface(
                                        color = IceBlueContainer,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = topic.difficulty,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PrimaryBlue,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                                if (bestScore != null) {
                                    Surface(
                                        color = SuccessEmeraldBg,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = "Best: $bestScore/${topic.questions.size}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SuccessEmerald,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }

                            Text(
                                text = topic.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = topic.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${topic.questions.size} Questions • ~${topic.durationMinutes} min • ${topic.classLevel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PrimaryBlue
                                )
                                Button(
                                    onClick = { onStartQuiz(topic) },
                                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                    modifier = Modifier.testTag("start_quiz_${topic.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (bestScore != null) "Retake" else "Start",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun ActiveQuizRunnerView(
    session: ActiveQuizSession,
    isTeacherMode: Boolean,
    onSelectOption: (Int, Int) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onSubmitQuiz: () -> Unit,
    onExitQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val question = session.currentQuestion
    val qIndex = session.currentQuestionIndex
    val selectedOption = session.selectedAnswers[qIndex]
    val progress = (qIndex + 1).toFloat() / session.totalQuestions.toFloat()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Surface(color = PureWhite, shadowElevation = 2.dp) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        IconButton(
                            onClick = onExitQuiz,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("quiz_exit_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Exit quiz",
                                tint = RoyalBlue
                            )
                        }
                        Column {
                            Text(
                                text = session.topic.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlue,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Question ${qIndex + 1} of ${session.totalQuestions}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Surface(
                        color = SkyContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = "Timer",
                                tint = PrimaryBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = formatDuration(session.elapsedSeconds),
                                style = MaterialTheme.typography.labelMedium,
                                color = RoyalBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { progress },
                    color = PrimaryBlue,
                    trackColor = SkyContainer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                )
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 840.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    CrispWhiteCard(borderColor = SoftBlueOutline) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "QUESTION ${qIndex + 1}",
                                style = MaterialTheme.typography.labelMedium,
                                color = PrimaryBlue,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = question.prompt,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.SemiBold
                            )
                            if (isTeacherMode) {
                                Surface(
                                    color = SkyContainer,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "Teacher Key: Option ${('A' + question.correctIndex)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = RoyalBlue,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                items(question.options.indices.toList()) { optionIndex ->
                    val isSelected = selectedOption == optionIndex
                    val letter = ('A' + optionIndex).toString()
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelectOption(qIndex, optionIndex) }
                            .testTag("quiz_option_$optionIndex"),
                        color = if (isSelected) SkyContainer else PureWhite,
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) PrimaryBlue else SoftBlueOutline
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(if (isSelected) PrimaryBlue else IceBlueContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = letter,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isSelected) PureWhite else RoyalBlue,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = question.options[optionIndex],
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Bottom Quiz Controls
        Surface(
            color = PureWhite,
            shadowElevation = 6.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { onGoToQuestion(qIndex - 1) },
                    enabled = qIndex > 0,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("quiz_prev_button")
                ) {
                    Text("Previous")
                }

                if (qIndex < session.totalQuestions - 1) {
                    Button(
                        onClick = { onGoToQuestion(qIndex + 1) },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("quiz_next_button")
                    ) {
                        Text("Next")
                    }
                } else {
                    Button(
                        onClick = onSubmitQuiz,
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessEmerald),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("quiz_submit_button")
                    ) {
                        Text("Submit (${session.answeredCount}/${session.totalQuestions})")
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizResultReviewView(
    session: ActiveQuizSession,
    onRetry: () -> Unit,
    onBackToHub: () -> Unit,
    modifier: Modifier = Modifier
) {
    val score = session.score
    val total = session.totalQuestions
    val percentage = ((score * 100f) / total).toInt()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Surface(color = PureWhite, shadowElevation = 2.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackToHub,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("quiz_result_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to quizzes",
                        tint = RoyalBlue
                    )
                }
                Text(
                    text = "Quiz Results & Answer Review",
                    style = MaterialTheme.typography.titleLarge,
                    color = RoyalBlue,
                    fontWeight = FontWeight.Bold
                )
            }
        }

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
                    BlueGradientCard {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EmojiEvents,
                                contentDescription = null,
                                tint = PureWhite,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = "$score / $total Correct ($percentage%)",
                                style = MaterialTheme.typography.headlineMedium,
                                color = PureWhite,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = when {
                                    percentage >= 80 -> "Outstanding mastery! Keep up the great work."
                                    percentage >= 60 -> "Good effort! Review the explanations below."
                                    else -> "Keep practicing — revisit the Study Notes PDF and retry!"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFDBEAFE)
                            )
                            Text(
                                text = "Completed in ${formatDuration(session.elapsedSeconds)}",
                                style = MaterialTheme.typography.labelMedium,
                                color = PureWhite
                            )
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = onBackToHub,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("quiz_all_topics_button")
                        ) {
                            Text("All Quizzes")
                        }
                        Button(
                            onClick = onRetry,
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("quiz_retry_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Retry Quiz")
                        }
                    }
                }

                items(session.topic.questions.indices.toList()) { idx ->
                    val q = session.topic.questions[idx]
                    val chosen = session.selectedAnswers[idx]
                    val isCorrect = chosen == q.correctIndex

                    CrispWhiteCard(
                        borderColor = if (isCorrect) SuccessEmerald.copy(alpha = 0.45f) else UrgentRose.copy(alpha = 0.45f)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = if (isCorrect) SuccessEmeraldBg else UrgentRoseBg,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                            contentDescription = null,
                                            tint = if (isCorrect) SuccessEmerald else UrgentRose,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = if (isCorrect) "Q${idx + 1} Correct" else "Q${idx + 1} Review",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isCorrect) SuccessEmerald else UrgentRose,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Text(
                                text = q.prompt,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )

                            if (chosen != null && !isCorrect) {
                                Text(
                                    text = "Your Answer: ${q.options[chosen]}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = UrgentRose
                                )
                            } else if (chosen == null) {
                                Text(
                                    text = "Not answered",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = UrgentRose
                                )
                            }

                            Text(
                                text = "Correct Answer: ${q.options[q.correctIndex]}",
                                style = MaterialTheme.typography.bodySmall,
                                color = SuccessEmerald,
                                fontWeight = FontWeight.SemiBold
                            )

                            Surface(
                                color = IceBlueContainer,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = q.explanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

private fun formatDuration(totalSeconds: Int): String {
    val mins = totalSeconds / 60
    val secs = totalSeconds % 60
    return "%02d:%02d".format(mins, secs)
}
