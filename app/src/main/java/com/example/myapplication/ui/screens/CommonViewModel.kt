package com.example.myapplication.ui.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.AppDatabase
import com.example.myapplication.ui.components.SetCardData
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CommonViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).setDao()

    val sets: StateFlow<List<SetCardData>> = dao.getAllSets().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun createNewSet(onCreated: (Int) -> Unit) {
        viewModelScope.launch {
            val newId = dao.insertSet(SetCardData("Новый набор", emptyList()))
            onCreated(newId.toInt())
        }
    }

    fun updateSet(id: Int, newLabel: String, newOptions: List<String>) {
        viewModelScope.launch {
            dao.updateSet(SetCardData(label = newLabel, options = newOptions, id = id))
        }
    }

    fun deleteSet(id: Int) {
        viewModelScope.launch {
            dao.deleteSetById(id)
        }
    }

    fun getRandomOption(id: Int): String {
        val list = sets.value.find { it.id == id }?.options ?: emptyList()
        if (list.isEmpty()) return ""
        return list.random()
    }
}