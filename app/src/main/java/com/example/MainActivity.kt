package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.StudyRepository
import com.example.ui.auth.AuthScreen
import com.example.ui.auth.signOut
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.ImportantQuestionsScreen
import com.example.ui.screens.MockTestHubScreen
import com.example.ui.screens.PyqPapersScreen
import com.example.ui.screens.QuizRunnerScreen
import com.example.ui.screens.RemindersScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.screens.TopicDetailScreen
import com.example.ui.screens.UnitDetailScreen
import com.example.ui.theme.PharmaPwTheme
import com.example.viewmodel.StudyViewModel
import com.example.viewmodel.UiState
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

object PharmaRoutes {
    const val HOME = "home"
    const val QUESTIONS = "questions"
    const val PYQS = "pyqs"
    const val MOCK_TESTS = "mock_tests"
    const val REMINDERS = "reminders"
    const val SUBJECT = "subject/{subjectCode}"
    const val UNIT = "unit/{subjectCode}/{unitNumber}"
    const val TOPIC = "topic/{topicId}"
    const val QUIZ = "quiz/{subjectCode}/{unitNumber}"

    fun subject(code: String) = "subject/$code"
    fun unit(code: String, unitNum: Int) = "unit/$code/$unitNum"
    fun topic(topicId: String) = "topic/$topicId"
    fun quiz(code: String, unitNum: Int) = "quiz/$code/$unitNum"
}

private data class BottomTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val bottomTabs = listOf(
    BottomTab(PharmaRoutes.HOME, "Home", Icons.Rounded.Home, Icons.Outlined.Home),
    BottomTab(PharmaRoutes.QUESTIONS, "Imp Qs", Icons.Rounded.Star, Icons.Outlined.StarOutline),
    BottomTab(PharmaRoutes.PYQS, "PYQs", Icons.Rounded.Description, Icons.Outlined.Description),
    BottomTab(PharmaRoutes.MOCK_TESTS, "Tests", Icons.Rounded.Quiz, Icons.Outlined.Quiz),
    BottomTab(PharmaRoutes.REMINDERS, "Alerts", Icons.Rounded.Alarm, Icons.Outlined.Alarm)
)

internal fun FirebaseAuth.authStateFlow(): Flow<FirebaseUser?> = callbackFlow {
    val listener = FirebaseAuth.AuthStateListener { auth ->
        trySend(auth.currentUser)
    }
    addAuthStateListener(listener)
    awaitClose { removeAuthStateListener(listener) }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val systemDark = isSystemInDarkTheme()
            var isDarkTheme by rememberSaveable { mutableStateOf(systemDark) }
            PharmaPwTheme(darkTheme = isDarkTheme) {
                AppContent(
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = { isDarkTheme = !isDarkTheme }
                )
            }
        }
    }
}

@Composable
fun AppContent(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    auth: FirebaseAuth = Firebase.auth
) {
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    if (user == null) {
        AuthScreen(onAuthSuccess = {})
    } else {
        val uid = user.uid
        val displayName = user.displayName ?: "B.Pharm Scholar"
        key(uid) {
            PharmaPwShell(
                currentUserId = uid,
                userDisplayName = displayName,
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme
            )
        }
    }
}

@Composable
private fun PharmaPwShell(
    currentUserId: String,
    userDisplayName: String,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val viewModel: StudyViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                StudyViewModel(
                    repository = StudyRepository(db),
                    currentUserId = currentUserId,
                    userDisplayName = userDisplayName
                )
            }
        }
    )

    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val topicProgressState by viewModel.topicProgressState.collectAsStateWithLifecycle()
    val testAttemptsState by viewModel.testAttemptsState.collectAsStateWithLifecycle()
    val remindersState by viewModel.remindersState.collectAsStateWithLifecycle()
    val actionMessage by viewModel.actionMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(actionMessage) {
        val msg = actionMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearMessage()
        }
    }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in bottomTabs.map { it.route }

    val profile = (profileState as? UiState.Success)?.data
    val progressMap = (topicProgressState as? UiState.Success)?.data ?: emptyMap()
    val attempts = (testAttemptsState as? UiState.Success)?.data ?: emptyList()
    val reminders = (remindersState as? UiState.Success)?.data ?: emptyList()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomTabs.forEach { tab ->
                        val selected = currentRoute == tab.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(PharmaRoutes.HOME) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tab.label
                                )
                            },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { outerPadding ->
        if (profileState is UiState.Loading && topicProgressState is UiState.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(outerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            NavHost(
                navController = navController,
                startDestination = PharmaRoutes.HOME
            ) {
                composable(PharmaRoutes.HOME) {
                    HomeDashboardScreen(
                        profile = profile,
                        topicProgressMap = progressMap,
                        reminders = reminders,
                        isDarkTheme = isDarkTheme,
                        onToggleTheme = onToggleTheme,
                        onSignOutClick = {
                            signOut(credentialManager = credentialManager, scope = scope)
                        },
                        onOpenSubject = { code ->
                            navController.navigate(PharmaRoutes.subject(code))
                        },
                        onContinueLearning = { _, _, topicId ->
                            navController.navigate(PharmaRoutes.topic(topicId))
                        },
                        onOpenImportantQuestions = {
                            navController.navigate(PharmaRoutes.QUESTIONS) {
                                popUpTo(PharmaRoutes.HOME) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onOpenPyqs = {
                            navController.navigate(PharmaRoutes.PYQS) {
                                popUpTo(PharmaRoutes.HOME) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onOpenMockTests = {
                            navController.navigate(PharmaRoutes.MOCK_TESTS) {
                                popUpTo(PharmaRoutes.HOME) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onOpenReminders = {
                            navController.navigate(PharmaRoutes.REMINDERS) {
                                popUpTo(PharmaRoutes.HOME) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onToggleReminder = viewModel::toggleReminder,
                        onUpdateDailyTarget = viewModel::updateDailyTargets,
                        contentPadding = outerPadding
                    )
                }

                composable(PharmaRoutes.QUESTIONS) {
                    ImportantQuestionsScreen(
                        bottomBarPadding = PaddingValues(bottom = outerPadding.calculateBottomPadding())
                    )
                }

                composable(PharmaRoutes.PYQS) {
                    PyqPapersScreen(
                        bottomBarPadding = PaddingValues(bottom = outerPadding.calculateBottomPadding())
                    )
                }

                composable(PharmaRoutes.MOCK_TESTS) {
                    MockTestHubScreen(
                        testAttempts = attempts,
                        onStartMockTest = { code ->
                            navController.navigate(PharmaRoutes.quiz(code, 0))
                        },
                        bottomBarPadding = PaddingValues(bottom = outerPadding.calculateBottomPadding())
                    )
                }

                composable(PharmaRoutes.REMINDERS) {
                    RemindersScreen(
                        reminders = reminders,
                        onAddReminder = viewModel::addReminder,
                        onToggleReminder = viewModel::toggleReminder,
                        onDeleteReminder = viewModel::deleteReminder,
                        bottomBarPadding = PaddingValues(bottom = outerPadding.calculateBottomPadding())
                    )
                }

                composable(
                    route = PharmaRoutes.SUBJECT,
                    arguments = listOf(navArgument("subjectCode") { type = NavType.StringType })
                ) { entry ->
                    val code = entry.arguments?.getString("subjectCode") ?: "BP501T"
                    SubjectDetailScreen(
                        subjectCode = code,
                        topicProgressMap = progressMap,
                        onBack = { navController.popBackStack() },
                        onOpenUnit = { unitNum ->
                            navController.navigate(PharmaRoutes.unit(code, unitNum))
                        },
                        onStartSubjectMock = {
                            navController.navigate(PharmaRoutes.quiz(code, 0))
                        }
                    )
                }

                composable(
                    route = PharmaRoutes.UNIT,
                    arguments = listOf(
                        navArgument("subjectCode") { type = NavType.StringType },
                        navArgument("unitNumber") { type = NavType.IntType }
                    )
                ) { entry ->
                    val code = entry.arguments?.getString("subjectCode") ?: "BP501T"
                    val unitNum = entry.arguments?.getInt("unitNumber") ?: 1
                    UnitDetailScreen(
                        subjectCode = code,
                        unitNumber = unitNum,
                        topicProgressMap = progressMap,
                        onBack = { navController.popBackStack() },
                        onOpenTopic = { topicId ->
                            navController.navigate(PharmaRoutes.topic(topicId))
                        },
                        onStartUnitTest = {
                            navController.navigate(PharmaRoutes.quiz(code, unitNum))
                        }
                    )
                }

                composable(
                    route = PharmaRoutes.TOPIC,
                    arguments = listOf(navArgument("topicId") { type = NavType.StringType })
                ) { entry ->
                    val topicId = entry.arguments?.getString("topicId") ?: "bp501t_u1_t1"
                    TopicDetailScreen(
                        topicId = topicId,
                        topicProgressMap = progressMap,
                        onBack = { navController.popBackStack() },
                        onTopicOpened = viewModel::markTopicOpened,
                        onToggleCompleted = viewModel::toggleTopicCompleted,
                        onToggleBookmarked = viewModel::toggleTopicBookmarked,
                        onNavigateTopic = { nextId ->
                            navController.navigate(PharmaRoutes.topic(nextId)) {
                                popUpTo(PharmaRoutes.TOPIC) { inclusive = true }
                            }
                        }
                    )
                }

                composable(
                    route = PharmaRoutes.QUIZ,
                    arguments = listOf(
                        navArgument("subjectCode") { type = NavType.StringType },
                        navArgument("unitNumber") { type = NavType.IntType }
                    )
                ) { entry ->
                    val code = entry.arguments?.getString("subjectCode") ?: "BP501T"
                    val unitNum = entry.arguments?.getInt("unitNumber") ?: 0
                    QuizRunnerScreen(
                        subjectCode = code,
                        unitNumber = unitNum,
                        onBack = { navController.popBackStack() },
                        onQuizSubmitted = viewModel::recordTestAttempt
                    )
                }
            }
        }
    }
}
