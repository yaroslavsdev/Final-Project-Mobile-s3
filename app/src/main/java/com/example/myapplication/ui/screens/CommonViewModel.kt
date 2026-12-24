package com.example.myapplication.ui.screens

import androidx.lifecycle.ViewModel
import com.example.myapplication.ui.components.SetCardData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CommonViewModel : ViewModel() {
    private val _sets = MutableStateFlow(
        listOf(
            SetCardData("Во что поиграть?", listOf("1", "2", "3")),
            SetCardData("Что посмотреть?", listOf("1", "2"))
        )
    )
    val sets: StateFlow<List<SetCardData>> = _sets

    fun createNewSet(): Int {
        val currentList = _sets.value.toMutableList()
        currentList.add(SetCardData("Новый набор", emptyList()))
        _sets.value = currentList
        return currentList.lastIndex
    }

    fun updateSet(index: Int, newLabel: String, newOptions: List<String>) {
        val currentList = _sets.value.toMutableList()
        if (index in currentList.indices) {
            currentList[index] = SetCardData(newLabel, newOptions)
            _sets.value = currentList
        }
    }

    fun deleteSet(index: Int) {
        val currentList = _sets.value.toMutableList()
        if (index in currentList.indices) {
            currentList.removeAt(index)
            _sets.value = currentList
        }
    }

    fun getRandomOption(index: Int): String {
        val list = _sets.value.getOrNull(index)?.options ?: emptyList()
        if (list.isEmpty()) return ""
        return list.random()
    }
}