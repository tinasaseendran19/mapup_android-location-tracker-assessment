package com.mapup_assessment.mygpstracker.ui.screens


import android.Manifest
import android.app.Application
import android.content.pm.PackageManager
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.Marker
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.mapup_assessment.mygpstracker.ui.viewmodel.LiveSessionViewModel
import com.google.maps.android.compose.*

@Composable
fun LiveSessionScreen() {


    val context = LocalContext.current
    val hasPermission = remember {
        ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    val application = context.applicationContext as Application

    val viewModel: LiveSessionViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory.getInstance(application)
    )
    val locations by viewModel.locations.collectAsState()

    val cameraPositionState = rememberCameraPositionState()

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(
            isMyLocationEnabled = hasPermission   // 🔥 THIS IS REQUIRED
        ),
        uiSettings = MapUiSettings(
            myLocationButtonEnabled = true        // optional but recommended
        )
    ) {


        val points = locations.map {
            LatLng(it.latitude, it.longitude)
        }

        if (points.size >= 2) {
            Polyline(
                points = points,
                width = 8f
            )
        }

        if (points.isNotEmpty()) {
            LaunchedEffect(points.last()) {
                cameraPositionState.animate(
                    CameraUpdateFactory.newLatLngZoom(
                        points.last(),
                        18f
                    )
                )
            }
        }

    }
}

