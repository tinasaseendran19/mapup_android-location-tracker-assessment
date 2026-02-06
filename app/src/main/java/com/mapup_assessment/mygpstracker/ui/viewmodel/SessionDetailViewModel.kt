package com.mapup_assessment.mygpstracker.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mapup_assessment.mygpstracker.data.db.AppDatabase
import com.mapup_assessment.mygpstracker.data.entity.LocationEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class SessionDetailViewModel (
    application: Application,
    private val sessionId: Long
) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)

    val locations: StateFlow<List<LocationEntity>> =
        db.locationDao()
            .getLocationsForSession(sessionId)
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )
}