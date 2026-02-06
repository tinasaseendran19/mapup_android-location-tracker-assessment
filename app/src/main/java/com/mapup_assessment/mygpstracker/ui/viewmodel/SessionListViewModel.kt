package com.mapup_assessment.mygpstracker.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mapup_assessment.mygpstracker.data.db.AppDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.*

class SessionListViewModel(application: Application) :
    AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)

    val sessions: StateFlow<List<SessionUiModel>> =
        db.sessionDao()
            .getAllSessions()
            .map { sessionList ->

                sessionList.map { session ->

                    val endTime = session.endTime ?: System.currentTimeMillis()
                    val durationSec = (endTime - session.startTime) / 1000

                    SessionUiModel(
                        id = session.id,
                        startTime = session.startTime,
                        endTime = session.endTime,
                        durationSec = durationSec
                    )
                }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )
}

data class SessionUiModel(
    val id: Long,
    val startTime: Long,
    val endTime: Long?,
    val durationSec: Long
)
