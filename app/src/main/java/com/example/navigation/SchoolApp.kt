package com.example.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.Assignment
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.SchoolViewModel
import com.example.ui.screens.AssignmentsScreen
import com.example.ui.screens.DigitalLibraryScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.NoticeBoardScreen
import com.example.ui.screens.PdfViewerScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SchoolInfoScreen
import com.example.ui.screens.StudyMaterialScreen
import com.example.ui.screens.TimeTableScreen
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyContainer

object SchoolRoutes {
    const val HOME = "home_dashboard"
    const val NOTICES = "notice_board"
    const val TIMETABLE = "time_table"
    const val NOTES = "study_materials"
    const val QUIZ = "practice_quiz"
    const val SCHOOL_INFO = "school_info"
    const val PROFILE = "user_profile"
    const val ASSIGNMENTS = "assignments_homework"
    const val DIGITAL_LIBRARY = "digital_library"
    const val PDF_VIEWER = "pdf_viewer/{materialId}"

    fun pdfViewerRoute(materialId: String): String = "pdf_viewer/$materialId"
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val primaryTabs = listOf(
    BottomNavTab(
        route = SchoolRoutes.HOME,
        label = "Home",
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "bottom_nav_home"
    ),
    BottomNavTab(
        route = SchoolRoutes.NOTICES,
        label = "Notices",
        selectedIcon = Icons.Rounded.Campaign,
        unselectedIcon = Icons.Outlined.Campaign,
        testTag = "bottom_nav_notices"
    ),
    BottomNavTab(
        route = SchoolRoutes.TIMETABLE,
        label = "Schedule",
        selectedIcon = Icons.Rounded.CalendarMonth,
        unselectedIcon = Icons.Outlined.CalendarMonth,
        testTag = "bottom_nav_timetable"
    ),
    BottomNavTab(
        route = SchoolRoutes.NOTES,
        label = "Notes",
        selectedIcon = Icons.AutoMirrored.Rounded.MenuBook,
        unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
        testTag = "bottom_nav_notes"
    ),
    BottomNavTab(
        route = SchoolRoutes.QUIZ,
        label = "Quiz",
        selectedIcon = Icons.Rounded.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        testTag = "bottom_nav_quiz"
    )
)

@Composable
fun SchoolApp(
    viewModel: SchoolViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route

    val showChromeNavigation = currentRoute in primaryTabs.map { it.route } &&
        uiState.activeQuizSession == null

    fun navigateToTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavigationRail && showChromeNavigation) {
                NavigationRail(
                    containerColor = PureWhite,
                    contentColor = RoyalBlue
                ) {
                    primaryTabs.forEach { tab ->
                        val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateToTopLevel(tab.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tab.label
                                )
                            },
                            label = {
                                Text(
                                    text = tab.label,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = RoyalBlue,
                                selectedTextColor = RoyalBlue,
                                indicatorColor = SkyContainer,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag(tab.testTag)
                        )
                    }
                    NavigationRailItem(
                        selected = currentRoute == SchoolRoutes.SCHOOL_INFO,
                        onClick = { navController.navigate(SchoolRoutes.SCHOOL_INFO) },
                        icon = {
                            Icon(
                                imageVector = if (currentRoute == SchoolRoutes.SCHOOL_INFO) Icons.Rounded.Info else Icons.Outlined.Info,
                                contentDescription = "School Info"
                            )
                        },
                        label = { Text("Info", maxLines = 1) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = RoyalBlue,
                            selectedTextColor = RoyalBlue,
                            indicatorColor = SkyContainer
                        ),
                        modifier = Modifier.testTag("rail_nav_school_info")
                    )
                    NavigationRailItem(
                        selected = currentRoute == SchoolRoutes.ASSIGNMENTS,
                        onClick = { navController.navigate(SchoolRoutes.ASSIGNMENTS) },
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Assignment,
                                contentDescription = "Assignments"
                            )
                        },
                        label = { Text("Tasks", maxLines = 1) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = RoyalBlue,
                            selectedTextColor = RoyalBlue,
                            indicatorColor = SkyContainer
                        ),
                        modifier = Modifier.testTag("rail_nav_assignments")
                    )
                    NavigationRailItem(
                        selected = currentRoute == SchoolRoutes.DIGITAL_LIBRARY,
                        onClick = { navController.navigate(SchoolRoutes.DIGITAL_LIBRARY) },
                        icon = {
                            Icon(
                                imageVector = Icons.Rounded.LocalLibrary,
                                contentDescription = "Digital Library"
                            )
                        },
                        label = { Text("Library", maxLines = 1) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = RoyalBlue,
                            selectedTextColor = RoyalBlue,
                            indicatorColor = SkyContainer
                        ),
                        modifier = Modifier.testTag("rail_nav_library")
                    )
                    NavigationRailItem(
                        selected = currentRoute == SchoolRoutes.PROFILE,
                        onClick = { navController.navigate(SchoolRoutes.PROFILE) },
                        icon = {
                            Icon(
                                imageVector = Icons.Rounded.AccountCircle,
                                contentDescription = "User Profile"
                            )
                        },
                        label = { Text("Profile", maxLines = 1) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = RoyalBlue,
                            selectedTextColor = RoyalBlue,
                            indicatorColor = SkyContainer
                        ),
                        modifier = Modifier.testTag("rail_nav_profile")
                    )
                }
            }

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (!useNavigationRail && showChromeNavigation) {
                        NavigationBar(
                            containerColor = PureWhite,
                            tonalElevation = 4.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            primaryTabs.forEach { tab ->
                                val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToTopLevel(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = tab.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    alwaysShowLabel = true,
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = RoyalBlue,
                                        selectedTextColor = PrimaryBlue,
                                        indicatorColor = SkyContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = SchoolRoutes.HOME,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    composable(SchoolRoutes.HOME) {
                        HomeDashboardScreen(
                            uiState = uiState,
                            onSelectRole = viewModel::selectRole,
                            onSelectClass = viewModel::selectClass,
                            onOpenNotices = { navigateToTopLevel(SchoolRoutes.NOTICES) },
                            onOpenTimetable = { navigateToTopLevel(SchoolRoutes.TIMETABLE) },
                            onOpenNotes = { navigateToTopLevel(SchoolRoutes.NOTES) },
                            onOpenQuiz = { navigateToTopLevel(SchoolRoutes.QUIZ) },
                            onOpenSchoolInfo = { navController.navigate(SchoolRoutes.SCHOOL_INFO) },
                            onOpenProfile = { navController.navigate(SchoolRoutes.PROFILE) },
                            onOpenAssignments = { navController.navigate(SchoolRoutes.ASSIGNMENTS) },
                            onOpenDigitalLibrary = { navController.navigate(SchoolRoutes.DIGITAL_LIBRARY) }
                        )
                    }

                    composable(SchoolRoutes.NOTICES) {
                        NoticeBoardScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectNoticeCategory,
                            onSearchChange = viewModel::updateNoticeSearch,
                            onToggleBookmark = viewModel::toggleNoticeBookmark,
                            onPublishNotice = viewModel::publishNotice,
                            onOpenSchoolInfo = { navController.navigate(SchoolRoutes.SCHOOL_INFO) },
                            onOpenProfile = { navController.navigate(SchoolRoutes.PROFILE) }
                        )
                    }

                    composable(SchoolRoutes.TIMETABLE) {
                        TimeTableScreen(
                            uiState = uiState,
                            onSelectClass = viewModel::selectClass,
                            onSelectDay = viewModel::selectDay,
                            onOpenSchoolInfo = { navController.navigate(SchoolRoutes.SCHOOL_INFO) },
                            onOpenProfile = { navController.navigate(SchoolRoutes.PROFILE) }
                        )
                    }

                    composable(SchoolRoutes.NOTES) {
                        StudyMaterialScreen(
                            uiState = uiState,
                            onSelectSubject = viewModel::selectStudySubject,
                            onSearchChange = viewModel::updateNotesSearch,
                            onToggleBookmarksOnly = viewModel::toggleBookmarkedNotesOnly,
                            onToggleMaterialBookmark = viewModel::toggleMaterialBookmark,
                            onOpenPdf = { material ->
                                navController.navigate(SchoolRoutes.pdfViewerRoute(material.id))
                            },
                            onOpenSchoolInfo = { navController.navigate(SchoolRoutes.SCHOOL_INFO) },
                            onOpenProfile = { navController.navigate(SchoolRoutes.PROFILE) }
                        )
                    }

                    composable(SchoolRoutes.QUIZ) {
                        QuizScreen(
                            uiState = uiState,
                            onStartQuiz = viewModel::startQuiz,
                            onSelectOption = viewModel::selectQuizOption,
                            onGoToQuestion = viewModel::goToQuizQuestion,
                            onSubmitQuiz = viewModel::submitQuiz,
                            onExitQuiz = viewModel::exitQuiz,
                            onOpenSchoolInfo = { navController.navigate(SchoolRoutes.SCHOOL_INFO) },
                            onOpenProfile = { navController.navigate(SchoolRoutes.PROFILE) }
                        )
                    }

                    composable(SchoolRoutes.SCHOOL_INFO) {
                        SchoolInfoScreen(
                            schoolInfo = uiState.schoolInfo,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(SchoolRoutes.PROFILE) {
                        ProfileScreen(
                            uiState = uiState,
                            onSelectRole = viewModel::selectRole,
                            onSelectClass = viewModel::selectClass,
                            onUpdateProfile = viewModel::updateUserProfile,
                            onOpenNotices = {
                                navController.popBackStack()
                                navigateToTopLevel(SchoolRoutes.NOTICES)
                            },
                            onOpenTimetable = {
                                navController.popBackStack()
                                navigateToTopLevel(SchoolRoutes.TIMETABLE)
                            },
                            onOpenNotes = {
                                navController.popBackStack()
                                navigateToTopLevel(SchoolRoutes.NOTES)
                            },
                            onOpenQuiz = {
                                navController.popBackStack()
                                navigateToTopLevel(SchoolRoutes.QUIZ)
                            },
                            onOpenAssignments = {
                                navController.popBackStack()
                                navController.navigate(SchoolRoutes.ASSIGNMENTS)
                            },
                            onOpenDigitalLibrary = {
                                navController.popBackStack()
                                navController.navigate(SchoolRoutes.DIGITAL_LIBRARY)
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(SchoolRoutes.ASSIGNMENTS) {
                        AssignmentsScreen(
                            uiState = uiState,
                            onSelectFilter = viewModel::selectAssignmentFilter,
                            onSearchChange = viewModel::updateAssignmentSearch,
                            onToggleShowAllClasses = viewModel::toggleShowAllClassesAssignments,
                            onPostAssignment = viewModel::postAssignment,
                            onSubmitAssignment = viewModel::submitAssignment,
                            onDeleteAssignment = viewModel::deleteAssignment,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(SchoolRoutes.DIGITAL_LIBRARY) {
                        DigitalLibraryScreen(
                            uiState = uiState,
                            onSelectSubject = viewModel::selectLibrarySubject,
                            onSelectType = viewModel::selectLibraryType,
                            onSearchChange = viewModel::updateLibrarySearch,
                            onToggleSavedOnly = viewModel::toggleSavedLibraryOnly,
                            onToggleBookmark = viewModel::toggleLibraryBookmark,
                            onOpenAsPdf = { item ->
                                navController.navigate(SchoolRoutes.pdfViewerRoute(item.id))
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = SchoolRoutes.PDF_VIEWER,
                        arguments = listOf(navArgument("materialId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val materialId = backStackEntry.arguments?.getString("materialId").orEmpty()
                        val material = viewModel.getStudyMaterialOrLibraryPdf(materialId)
                        if (material != null) {
                            PdfViewerScreen(
                                material = material,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
