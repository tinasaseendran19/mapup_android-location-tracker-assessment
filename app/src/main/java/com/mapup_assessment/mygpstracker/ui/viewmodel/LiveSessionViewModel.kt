package com.mapup_assessment.mygpstracker.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mapup_assessment.mygpstracker.data.db.AppDatabase
import com.mapup_assessment.mygpstracker.data.entity.LocationEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LiveSessionViewModel(
    application: Application
) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val _activeSessionId = MutableStateFlow<Long?>(null)
    val activeSessionId: StateFlow<Long?> = _activeSessionId

    val locations: StateFlow<List<LocationEntity>> =
        _activeSessionId
            .filterNotNull()
            .flatMapLatest { sessionId ->
                db.locationDao().getLocationsForSession(sessionId)
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    init {
        viewModelScope.launch {
            val session = db.sessionDao().getActiveSession()
            _activeSessionId.value = session?.id

        }
    }
}
