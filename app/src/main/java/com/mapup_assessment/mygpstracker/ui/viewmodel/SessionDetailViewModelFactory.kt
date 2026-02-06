package com.mapup_assessment.mygpstracker.ui.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class SessionDetailViewModelFactory(
    private val application: Application,
    private val sessionId: Long
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return SessionDetailViewModel(application, sessionId) as T
    }
}
