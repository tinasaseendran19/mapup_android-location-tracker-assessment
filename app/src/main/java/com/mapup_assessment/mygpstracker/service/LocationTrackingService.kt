package com.mapup_assessment.mygpstracker.service

import android.Manifest
import android.app.*
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import com.google.android.gms.location.*
import com.mapup_assessment.mygpstracker.data.db.AppDatabase
import com.mapup_assessment.mygpstracker.data.entity.LocationEntity
import com.mapup_assessment.mygpstracker.data.entity.SessionEntity
import kotlinx.coroutines.*

class LocationTrackingService : Service() {

    companion object {
        const val ACTION_START = "ACTION_START"
        const val ACTION_STOP = "ACTION_STOP"
        const val NOTIFICATION_ID = 1
    }

    private lateinit var fusedClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback
    private lateinit var db: AppDatabase

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private var sessionId: Long? = null
    private var lastSavedLocation: Location? = null

    override fun onCreate() {
        super.onCreate()

        db = AppDatabase.getInstance(this)
        fusedClient = LocationServices.getFusedLocationProviderClient(this)

        startForeground(NOTIFICATION_ID, createNotification())
        startSession()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_STOP -> {
                stopTracking()
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                return START_NOT_STICKY
            }

            ACTION_START -> {
                startLocationUpdates()
            }
        }
        return START_STICKY
    }

    // ---------------- SESSION ----------------

    private fun startSession() {
        scope.launch {
            val id = db.sessionDao().insert(
                SessionEntity(startTime = System.currentTimeMillis())
            )
            sessionId = id

            getSharedPreferences("tracker", MODE_PRIVATE)
                .edit()
                .putBoolean("SESSION_RUNNING", true)
                .apply()
            showToast("Tracking started")


            Log.d("LocationService", "Session started: $id")
        }
    }

    private fun stopTracking() {
        fusedClient.removeLocationUpdates(locationCallback)

        sessionId?.let { id ->
            scope.launch {
                db.sessionDao().endSession(id, System.currentTimeMillis())
                Log.d("LocationService", "Session ended: $id")
            }
        }
        getSharedPreferences("tracker", MODE_PRIVATE)
            .edit()
            .putBoolean("SESSION_RUNNING", false)
            .apply()
        showToast("Tracking stopped")
    }

    // ---------------- LOCATION ----------------

    private fun startLocationUpdates() {
        val request = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            5000
        ).build()

        locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { location ->
                    saveLocation(location)
                }
            }
        }

        if (!hasLocationPermission()) return

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            return
        }
        fusedClient.requestLocationUpdates(
            request,
            locationCallback,
            mainLooper
        )
    }

    private fun saveLocation(location: Location) {
        val activeSessionId = sessionId ?: return

        // accuracy filter
        if (location.accuracy > 20f) return

        //  GPS jitter filter
        lastSavedLocation?.let { last ->
            val distance = last.distanceTo(location)
            if (distance < 5f) return
        }

        lastSavedLocation = location

        scope.launch {
            db.locationDao().insert(
                LocationEntity(
                    sessionId = activeSessionId,
                    latitude = location.latitude,
                    longitude = location.longitude,
                    timestamp = System.currentTimeMillis()
                )
            )
            Log.d("LocationService", "Location saved")
        }
    }

    // ---------------- NOTIFICATION ----------------

    private fun createNotification(): Notification {
        val channelId = "tracking"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Location Tracking",
                NotificationManager.IMPORTANCE_LOW
            )
            getSystemService(NotificationManager::class.java)
                .createNotificationChannel(channel)
        }

        val stopIntent = Intent(this, LocationTrackingService::class.java).apply {
            action = ACTION_STOP
        }

        val stopPendingIntent = PendingIntent.getService(
            this,
            0,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, channelId)
            .setContentTitle("Tracking Active")
            .setContentText("Recording your route")
            .setSmallIcon(android.R.drawable.ic_menu_mylocation)
            .setOngoing(true)
            .addAction(0, "Stop", stopPendingIntent)
            .build()
    }

    // ---------------- UTILS ----------------

    private fun hasLocationPermission(): Boolean {
        return ActivityCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        scope.cancel()
        Log.d("LocationService", "Service destroyed")
        super.onDestroy()
    }

    private fun showToast(msg: String) {
        Handler(Looper.getMainLooper()).post {
            Toast.makeText(applicationContext, msg, Toast.LENGTH_SHORT).show()
        }
    }
}
