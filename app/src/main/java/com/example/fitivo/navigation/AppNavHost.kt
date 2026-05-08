package com.example.fitivo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.fitivo.ui.screens.OnboardingScreen.OnboardingScreen
import com.example.fitivo.ui.screens.auth.LoginScreen
import com.example.fitivo.ui.screens.auth.RegistrationScreen
import com.example.fitivo.ui.screens.splashscreen.SplashScreen
import com.example.fitivo.ui.screens.home.HomeScreen
import com.example.fitivo.ui.screens.chat.AIChatScreen
import com.example.fitivo.ui.screens.goals.GoalsScreen
import com.example.fitivo.ui.screens.notification.NotificationsScreen
import com.example.fitivo.ui.screens.workouts.WorkoutsScreen
import com.example.fitivo.ui.screens.workouts.WorkoutTimerScreen
import com.example.fitivo.ui.screens.profile.ProfileScreen
import com.example.fitivo.ui.screens.profile.EditProfileScreen
import com.example.fitivo.ui.screens.settings.SettingsScreen
import com.example.fitivo.ui.screens.subscribtion.SubscriptionScreen
import com.example.fitivo.viewmodel.MainViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH,
    viewModel: MainViewModel = viewModel()
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }

        composable(ROUTE_ONBOARDING) {
            OnboardingScreen(navController)
        }

        composable(ROUTE_LOGIN) {
            LoginScreen(navController, viewModel)
        }

        composable(ROUTE_REGISTRATION) {
            RegistrationScreen(navController, viewModel)
        }

        composable(ROUTE_HOME) {
            HomeScreen(navController, viewModel)
        }

        composable(ROUTE_AI_CHAT) {
            AIChatScreen(navController)
        }

        composable(ROUTE_WORKOUTS) {
            WorkoutsScreen(navController, viewModel)
        }

        composable(
            route = "$ROUTE_WORKOUT_TIMER/{activityName}",
            arguments = listOf(navArgument("activityName") { type = NavType.StringType })
        ) { backStackEntry ->
            val activityName = backStackEntry.arguments?.getString("activityName") ?: "Workout"
            WorkoutTimerScreen(navController, activityName)
        }

        composable(ROUTE_PROFILE) {
            ProfileScreen(navController, viewModel)
        }

        composable(ROUTE_EDIT_PROFILE) {
            EditProfileScreen(navController, viewModel)
        }

        composable(ROUTE_GOALS) {
            GoalsScreen(navController)
        }

        composable(ROUTE_NOTIFICATIONS) {
            NotificationsScreen(navController)
        }

        composable(ROUTE_SETTINGS) {
            SettingsScreen(navController)
        }

        composable(ROUTE_SUBSCRIPTION) {
            SubscriptionScreen(navController)
        }
    }
}
