package com.ng.empiretechlabs.sduconnect.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ng.empiretechlabs.sduconnect.SduApp
import com.ng.empiretechlabs.sduconnect.data.Models
import com.ng.empiretechlabs.sduconnect.ui.auth.LoginScreen
import com.ng.empiretechlabs.sduconnect.ui.auth.RegisterScreen
import com.ng.empiretechlabs.sduconnect.ui.dashboard.DashboardScreen
import com.ng.empiretechlabs.sduconnect.ui.onboarding.OnboardingScreen
import com.ng.empiretechlabs.sduconnect.ui.setup.SetupScreen

object Routes {
    const val Onboarding = "onboarding"
    const val Login = "login"
    const val Register = "register"
    const val Setup = "setup"
    const val Dashboard = "dashboard"
}

@Composable
fun SduNavHost(
    app: SduApp,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
) {
    val navController = rememberNavController()
    var user by remember { mutableStateOf(app.sessionStore.readUser()) }

    val start = when {
        user != null && user!!.setupComplete -> Routes.Dashboard
        user != null -> Routes.Setup
        app.sessionStore.hasSeenOnboarding() -> Routes.Login
        else -> Routes.Onboarding
    }

    fun goDashboard(next: Models.SessionUser) {
        user = next
        app.sessionStore.saveUser(next)
        navController.navigate(Routes.Dashboard) {
            popUpTo(0) { inclusive = true }
        }
    }

    NavHost(navController = navController, startDestination = start) {
        composable(Routes.Onboarding) {
            OnboardingScreen(
                onFinished = {
                    app.sessionStore.setOnboarded(true)
                    navController.navigate(Routes.Register) {
                        popUpTo(Routes.Onboarding) { inclusive = true }
                    }
                },
                onLogin = {
                    app.sessionStore.setOnboarded(true)
                    navController.navigate(Routes.Login) {
                        popUpTo(Routes.Onboarding) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.Login) {
            LoginScreen(
                repository = app.repository,
                onLoggedIn = { next ->
                    user = next
                    app.sessionStore.saveUser(next)
                    if (next.setupComplete) {
                        goDashboard(next)
                    } else {
                        navController.navigate(Routes.Setup) {
                            popUpTo(Routes.Login) { inclusive = true }
                        }
                    }
                },
                onRegister = { navController.navigate(Routes.Register) },
            )
        }
        composable(Routes.Register) {
            RegisterScreen(
                repository = app.repository,
                onRegistered = { next ->
                    user = next
                    app.sessionStore.saveUser(next)
                    navController.navigate(Routes.Setup) {
                        popUpTo(Routes.Register) { inclusive = true }
                    }
                },
                onLogin = { navController.navigate(Routes.Login) },
            )
        }
        composable(Routes.Setup) {
            val current = user
            if (current == null) {
                navController.navigate(Routes.Login) { popUpTo(0) { inclusive = true } }
            } else {
                SetupScreen(
                    repository = app.repository,
                    user = current,
                    onComplete = { goDashboard(it) },
                )
            }
        }
        composable(Routes.Dashboard) {
            val current = user
            if (current == null) {
                navController.navigate(Routes.Login) { popUpTo(0) { inclusive = true } }
            } else {
                DashboardScreen(
                    repository = app.repository,
                    user = current,
                    darkTheme = darkTheme,
                    onDarkThemeChange = onDarkThemeChange,
                    onEditProfile = {
                        navController.navigate(Routes.Setup)
                    },
                    onLogout = {
                        user = null
                        app.sessionStore.clearUser()
                        navController.navigate(Routes.Onboarding) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                )
            }
        }
    }
}
