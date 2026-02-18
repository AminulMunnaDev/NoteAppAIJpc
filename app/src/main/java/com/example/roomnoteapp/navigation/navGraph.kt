package com.example.roomnoteapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.roomnoteapp.ui.addNote.AddNoteScreen
import com.example.roomnoteapp.ui.home.HomeScreen
import com.example.roomnoteapp.ui.splash.SplashScreen


sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object AddNote : Screen("add_note")
    object EditNote : Screen("edit_note")  // ← ADD
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.AddNote.route) {
            AddNoteScreen(navController)
        }
        // ← ADD THIS
        composable(
            route = "${Screen.EditNote.route}/{noteId}",
            arguments = listOf(navArgument("noteId") { type = NavType.IntType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: return@composable
            AddNoteScreen(navController = navController, noteId = noteId)
        }
    }
}