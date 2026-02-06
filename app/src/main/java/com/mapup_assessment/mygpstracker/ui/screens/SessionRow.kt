package com.mapup_assessment.mygpstracker.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.mapup_assessment.mygpstracker.ui.viewmodel.SessionUiModel
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp

@Composable
fun SessionRow(
    session: SessionUiModel,
    onClick: (Long) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick(session.id) }
    ) {
        Column(Modifier.padding(16.dp)) {

            Text("Start Time: ${formatTime(session.startTime)}")

            session.endTime?.let {
                Text("End Time: ${formatTime(it)}")
            }

            Text("Total Duration: ${session.durationSec / 60} min")
        }
    }
}

fun formatTime(timestampMillis: Long): String {
    val formatter = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.getDefault())
    return formatter.format(java.util.Date(timestampMillis))
}