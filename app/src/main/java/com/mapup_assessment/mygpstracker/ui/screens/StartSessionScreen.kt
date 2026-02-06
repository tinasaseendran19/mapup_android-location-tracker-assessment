package com.mapup_assessment.mygpstracker.ui.screens


import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.mapup_assessment.mygpstracker.service.LocationTrackingService

@Composable
fun StartSessionScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val isSessionRunning = remember {
        context
            .getSharedPreferences("tracker", Context.MODE_PRIVATE)
            .getBoolean("SESSION_RUNNING", false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Create Session", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))
        val context = LocalContext.current

        Button(
            enabled = !isSessionRunning,
            onClick = {
                if (checkLocationPermission(context)) {
                    val intent = Intent(context, LocationTrackingService::class.java).apply {
                        action = LocationTrackingService.ACTION_START
                    }

                    ContextCompat.startForegroundService(context, intent)

                    navController.navigate("live") {
                        popUpTo("start") { inclusive = true }
                    }
                } else {
                    requestLocationPermission(context)
                }
            }) {
            Text("Start Session")
        }
    }

}


fun checkLocationPermission(context: Context): Boolean {
    return ActivityCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_FINE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED
}

fun requestLocationPermission(context: Context) {
    ActivityCompat.requestPermissions(
        context as Activity,
        arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
        101
    )
}


