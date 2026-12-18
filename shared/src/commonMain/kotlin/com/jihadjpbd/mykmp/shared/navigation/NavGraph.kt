package com.jihadjpbd.mykmp.shared.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jihadjpbd.mykmp.shared.components.KajKothayBottomNavBar
import com.jihadjpbd.mykmp.shared.ui.ai.AIAssistantScreen
import com.jihadjpbd.mykmp.shared.ui.auth.LoginScreen
import com.jihadjpbd.mykmp.shared.ui.auth.OTPVerificationScreen
import com.jihadjpbd.mykmp.shared.ui.home.HomeScreen
import com.jihadjpbd.mykmp.shared.ui.office.OfficeDetailsScreen
import com.jihadjpbd.mykmp.shared.ui.office.OfficeFinderScreen
import com.jihadjpbd.mykmp.shared.ui.onboarding.LanguageSelectionScreen
import com.jihadjpbd.mykmp.shared.ui.onboarding.OnboardingScreen
import com.jihadjpbd.mykmp.shared.ui.onboarding.SplashScreen
import com.jihadjpbd.mykmp.shared.ui.profile.BookmarksScreen
import com.jihadjpbd.mykmp.shared.ui.profile.HelpSupportScreen
import com.jihadjpbd.mykmp.shared.ui.profile.MyJourneysScreen
import com.jihadjpbd.mykmp.shared.ui.profile.NotificationsScreen
import com.jihadjpbd.mykmp.shared.ui.profile.ProfileScreen
import com.jihadjpbd.mykmp.shared.ui.profile.SettingsScreen
import com.jihadjpbd.mykmp.shared.ui.services.CategoriesScreen
import com.jihadjpbd.mykmp.shared.ui.services.DocumentChecklistScreen
import com.jihadjpbd.mykmp.shared.ui.services.SearchScreen
import com.jihadjpbd.mykmp.shared.ui.services.ServiceDetailsScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Define top level routes that should show the bottom bar
    val topLevelRoutes = listOf(
        Routes.HOME,
        Routes.CATEGORIES, // "Services" tab
        Routes.MY_JOURNEYS,
        Routes.PROFILE
    )

    val showBottomBar = currentRoute in topLevelRoutes

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                KajKothayBottomNavBar(
                    currentRoute = currentRoute,
                    onNavigateTo = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.SPLASH,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Onboarding & Auth
            composable(Routes.SPLASH) {
                SplashScreen(onNavigateToOnboarding = {
                    navController.navigate(Routes.ONBOARDING) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                })
            }
            composable(Routes.ONBOARDING) {
                OnboardingScreen(onNavigateNext = {
                    navController.navigate(Routes.LANGUAGE_SELECTION)
                })
            }
            composable(Routes.LANGUAGE_SELECTION) {
                LanguageSelectionScreen(onNavigateNext = {
                    navController.navigate(Routes.LOGIN)
                })
            }
            composable(Routes.LOGIN) {
                LoginScreen(
                    onNavigateToOTP = { navController.navigate(Routes.OTP_VERIFICATION) },
                    onNavigateToHome = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                )
            }
            composable(Routes.OTP_VERIFICATION) {
                OTPVerificationScreen(onNavigateToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true } // Clear auth stack
                    }
                })
            }

            // Top Level
            composable(Routes.HOME) {
                HomeScreen(
                    onNavigateToSearch = { navController.navigate(Routes.SEARCH) },
                    onNavigateToService = { navController.navigate(Routes.SERVICE_DETAILS) }
                )
            }
            composable(Routes.CATEGORIES) {
                CategoriesScreen(
                    onNavigateToService = { navController.navigate(Routes.SERVICE_DETAILS) }
                )
            }
            composable(Routes.MY_JOURNEYS) {
                MyJourneysScreen()
            }
            composable(Routes.PROFILE) {
                ProfileScreen(
                    onNavigateToNotifications = { navController.navigate(Routes.NOTIFICATIONS) },
                    onNavigateToBookmarks = { navController.navigate(Routes.BOOKMARKS) },
                    onNavigateToSettings = { navController.navigate(Routes.SETTINGS) },
                    onNavigateToHelp = { navController.navigate(Routes.HELP_SUPPORT) }
                )
            }

            // AI Assistant
            composable(Routes.AI_ASSISTANT) {
                AIAssistantScreen(
                    onBack = { navController.popBackStack() },
                    onNavigateToService = { navController.navigate(Routes.SERVICE_DETAILS) }
                )
            }

            // Services Flow
            composable(Routes.SEARCH) {
                SearchScreen(
                    onBack = { navController.popBackStack() },
                    onNavigateToService = { navController.navigate(Routes.SERVICE_DETAILS) }
                )
            }
            composable(Routes.SERVICE_DETAILS) {
                ServiceDetailsScreen(
                    onBack = { navController.popBackStack() },
                    onNavigateToChecklist = { navController.navigate(Routes.DOCUMENT_CHECKLIST) }
                )
            }
            composable(Routes.DOCUMENT_CHECKLIST) {
                DocumentChecklistScreen(
                    onBack = { navController.popBackStack() },
                    onNavigateToOffice = { navController.navigate(Routes.OFFICE_FINDER) }
                )
            }

            // Office Flow
            composable(Routes.OFFICE_FINDER) {
                OfficeFinderScreen(
                    onBack = { navController.popBackStack() },
                    onNavigateToDetails = { navController.navigate(Routes.OFFICE_DETAILS) }
                )
            }
            composable(Routes.OFFICE_DETAILS) {
                OfficeDetailsScreen(
                    onBack = { navController.popBackStack() }
                )
            }

            // Profile Sub-screens
            composable(Routes.NOTIFICATIONS) {
                NotificationsScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.BOOKMARKS) {
                BookmarksScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.SETTINGS) {
                SettingsScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.HELP_SUPPORT) {
                HelpSupportScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
