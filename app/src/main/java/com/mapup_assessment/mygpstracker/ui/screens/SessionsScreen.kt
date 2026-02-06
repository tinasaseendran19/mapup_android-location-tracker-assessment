package com.mapup_assessment.mygpstracker.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mapup_assessment.mygpstracker.ui.viewmodel.SessionListViewModel
import java.util.Date
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SessionsScreen(
    navController: NavController,
    viewModel: SessionListViewModel = viewModel()
) {
    val sessions by viewModel.sessions.collectAsState()

    LazyColumn {
        items(sessions) { session ->
            SessionRow(session) { sessionId ->
                navController.navigate("session_detail/$sessionId")
            }
        }
    }
}