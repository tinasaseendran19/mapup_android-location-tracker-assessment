package com.mapup_assessment.mygpstracker.ui.screens

import android.app.Application
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import com.mapup_assessment.mygpstracker.ui.viewmodel.SessionDetailViewModel
import com.mapup_assessment.mygpstracker.ui.viewmodel.SessionDetailViewModelFactory
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SessionDetailScreen(sessionId: Long) {

    val context = LocalContext.current
    val app = context.applicationContext as Application

    val viewModel: SessionDetailViewModel = viewModel(
        factory = SessionDetailViewModelFactory(app, sessionId)
    )

    val locations by viewModel.locations.collectAsState()

    val points = locations.map {
        LatLng(it.latitude, it.longitude)
    }

    val distance = remember(locations) {
        DistanceUtil.calculateDistance(locations)
    }

    val cameraPositionState = rememberCameraPositionState()

    Column {

        Text(
            text = "Distance: ${formatDistance(distance)}",
            modifier = Modifier.padding(16.dp)
        )

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {

            if (points.isNotEmpty()) {

                Marker(
                    state = MarkerState(points.first()),
                    title = "Start"
                )

                Marker(
                    state = MarkerState(points.last()),
                    title = "End"
                )

                Polyline(points = points, width = 8f)

                LaunchedEffect(points.last()) {
                    cameraPositionState.animate(
                        CameraUpdateFactory.newLatLngZoom(points.last(), 18f)
                    )
                }
            }
        }
    }
}

fun formatDistance(meters: Float): String {
    return when {
        meters < 1000 -> {
            "${meters.toInt()} m"
        }

        else -> {
            String.format("%.2f km", meters / 1000f)
        }
    }
}
