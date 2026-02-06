package com.mapup_assessment.mygpstracker.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mapup_assessment.mygpstracker.ui.screens.CsvExporter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SettingsViewModel(application: Application) :
    AndroidViewModel(application) {

    fun exportCsv(onResult: (String) -> Unit) {
        viewModelScope.launch {
            try {
                val file = CsvExporter.exportSessions(getApplication())
                withContext(Dispatchers.Main) {
                    onResult("CSV saved to Downloads: ${file.name}")
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onResult("Export failed")
                }
            }
        }
    }
}
