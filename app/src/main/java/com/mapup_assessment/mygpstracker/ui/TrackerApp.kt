package com.mapup_assessment.mygpstracker.ui

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mapup_assessment.mygpstracker.ui.navigation.BottomBar
import com.mapup_assessment.mygpstracker.ui.screens.LiveSessionScreen
import com.mapup_assessment.mygpstracker.ui.screens.SessionDetailScreen
import com.mapup_assessment.mygpstracker.ui.screens.SessionsScreen
import com.mapup_assessment.mygpstracker.ui.screens.SettingsScreen
import com.mapup_assessment.mygpstracker.ui.screens.StartSessionScreen

@Composable
fun TrackerApp() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val sessionId = context
        .getSharedPreferences("tracker", Context.MODE_PRIVATE)
        .getLong("SESSION_ID", -1)
    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "start",
            modifier = Modifier.padding(padding)
        ) {
            composable("start") { StartSessionScreen(navController) }
            composable("sessions") { SessionsScreen(navController) }
            composable(
                "session_detail/{id}",
                arguments = listOf(
                    navArgument("id") { type = NavType.LongType }
                )
            ) {
                val sessionId = it.arguments!!.getLong("id")
                SessionDetailScreen(sessionId)
            }
            composable("live") {
                LiveSessionScreen()
            }
            composable("settings") { SettingsScreen() }
        }
    }
}