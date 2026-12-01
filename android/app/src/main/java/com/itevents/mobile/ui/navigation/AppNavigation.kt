
package com.itevents.mobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.itevents.mobile.data.api.RetrofitClient
import com.itevents.mobile.ui.screens.AddEventScreen
import com.itevents.mobile.ui.screens.AdminScreen
import com.itevents.mobile.ui.screens.EventDetailsScreen
import com.itevents.mobile.ui.screens.EventsScreen
import com.itevents.mobile.ui.screens.LoginScreen
import com.itevents.mobile.ui.screens.MyRegistrationsScreen
import com.itevents.mobile.ui.screens.RegisterScreen

object AppRoutes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val EVENTS = "events"
    const val EVENT_DETAILS = "event/{eventId}"
    const val MY_REGISTRATIONS = "my-registrations"
    const val ADMIN = "admin"
    const val ADD_EVENT = "add-event"

    fun eventDetails(eventId: Long): String {
        return "event/$eventId"
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.LOGIN
    ) {

        composable(AppRoutes.LOGIN) {
            LoginScreen(
                onLoginSuccess = { role ->
                    val destination =
                        if (role == "ADMIN") AppRoutes.ADMIN
                        else AppRoutes.EVENTS

                    navController.navigate(destination) {
                        popUpTo(AppRoutes.LOGIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(AppRoutes.REGISTER)
                }
            )
        }

        composable(AppRoutes.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(AppRoutes.EVENTS) {
                        popUpTo(AppRoutes.LOGIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(AppRoutes.EVENTS) {
            EventsScreen(
                onEventClick = { eventId ->
                    navController.navigate(AppRoutes.eventDetails(eventId))
                },
                onMyRegistrationsClick = {
                    navController.navigate(AppRoutes.MY_REGISTRATIONS)
                },
                onLogout = {
                    RetrofitClient.clearAuthToken()

                    navController.navigate(AppRoutes.LOGIN) {
                        popUpTo(AppRoutes.EVENTS) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(
            route = AppRoutes.EVENT_DETAILS,
            arguments = listOf(
                navArgument("eventId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->

            val eventId =
                backStackEntry.arguments?.getLong("eventId") ?: 0L

            EventDetailsScreen(
                eventId = eventId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(AppRoutes.MY_REGISTRATIONS) {
            MyRegistrationsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(AppRoutes.ADMIN) {
            AdminScreen(
                onLogout = {
                    RetrofitClient.clearAuthToken()

                    navController.navigate(AppRoutes.LOGIN) {
                        popUpTo(AppRoutes.ADMIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onAddEvent = {
                    navController.navigate(AppRoutes.ADD_EVENT)
                }
            )
        }

        composable(AppRoutes.ADD_EVENT) {
            AddEventScreen(
                onBack = {
                    navController.popBackStack()
                },
                onEventCreated = {
                    navController.popBackStack()
                }
            )
        }
    }
}
