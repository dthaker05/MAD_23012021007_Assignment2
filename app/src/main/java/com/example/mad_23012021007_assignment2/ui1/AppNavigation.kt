package com.example.mad_23012021007_assignment2.ui1



import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onNavigateToLibrary = { navController.navigate("library") },
                onNavigateToLogin = { navController.navigate("login") }
            )
        }

        composable("library") {
            LibraryScreen(onBookSelected = { bookName ->
                val encoded = java.net.URLEncoder.encode(bookName, "utf-8")
                navController.navigate("test/$encoded")
            })
        }

        composable(
            "test/{book}",
            arguments = listOf(navArgument("book") { type = NavType.StringType })
        ) { backStackEntry ->
            val book = backStackEntry.arguments?.getString("book") ?: "Unknown Book"
            val decoded = java.net.URLDecoder.decode(book, "utf-8")
            TestScreen(bookName = decoded)
        }

        // Login route
        // replace your existing "login" composable with this
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    // after login, go to dashboard (clear the login from backstack)
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("dashboard") {
            // Pass userName if you have it; for now default is "Student"
            DashboardScreen(
                userName = "Student",
                onLogout = {
                    // navigate back to home or login
                    navController.navigate("home") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                onGoToLibrary = {
                    navController.navigate("library")
                }
            )
        }

    }
}
