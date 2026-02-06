package com.mapup_assessment.mygpstracker.ui.screens

import android.content.Context
import android.os.Environment
import com.mapup_assessment.mygpstracker.data.db.AppDatabase
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.*

object CsvExporter {

    suspend fun exportSessions(context: Context): File {
        val db = AppDatabase.getInstance(context)

        val sessions = db.sessionDao().getAllSessionsOnce()

        val fileName = "gps_sessions_${System.currentTimeMillis()}.csv"
        val dir = Environment.getExternalStoragePublicDirectory(
            Environment.DIRECTORY_DOWNLOADS
        )

        val file = File(dir, fileName)
        val writer = FileWriter(file)

        writer.appendLine(
            "session_id,start_time,end_time,latitude,longitude,timestamp"
        )

        for (session in sessions) {
            val locations =
                db.locationDao().getLocationsOnce(session.id)

            for (loc in locations) {
                writer.appendLine(
                    "${session.id}," +
                            "${formatTime(session.startTime)}," +
                            "${session.endTime?.let { formatTime(it) } ?: ""}," +
                            "${loc.latitude}," +
                            "${loc.longitude}," +
                            "${loc.timestamp}"
                )
            }
        }

        writer.flush()
        writer.close()

        return file
    }

    private fun formatTime(time: Long): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        return sdf.format(Date(time))
    }
}