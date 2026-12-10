package com.example.myapplication.ui.screens

import androidx.lifecycle.ViewModel
import com.example.myapplication.ui.components.SetCardData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CommonViewModel : ViewModel() {
    private val _sets = MutableStateFlow(
        listOf(
            SetCardData("Во что поиграть?", listOf("Minecraft", "CS")),
            SetCardData("Куда пойти поесть?", listOf("Ресторан", "Столовая", "Пиццерия", "Кофейня"))
        )
    )

    val sets: StateFlow<List<SetCardData>> = _sets.asStateFlow()

    fun addSet(newSet: SetCardData) {
        _sets.update { currentList ->
            val a = currentList.toMutableList()
            a.add(newSet)
            a
        }
    }

    fun removeSet(setToRemove: SetCardData) {
        _sets.update { currentList ->
            val a = currentList.toMutableList()
            for (i in 0..<a.size) {
                if (a[i] == setToRemove) {
                    a.removeAt(i)
                    break
                }
            }
            a
        }
    }
}