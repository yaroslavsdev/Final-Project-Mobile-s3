package com.example.myapplication.ui.screens.main

import androidx.lifecycle.ViewModel
import com.example.myapplication.ui.components.SetCardData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainScreenViewModel : ViewModel() {
    private val sets_ = MutableStateFlow(
        listOf(
            SetCardData("Во что поиграть?", listOf("Minecraft", "CS")),
            SetCardData("Куда пойти поесть?", listOf("Ресторан", "Столовая", "Пиццерия", "Кофейня"))
        )
    )

    val sets: StateFlow<List<SetCardData>> = sets_.asStateFlow()

    fun addSet(newSet: SetCardData) {
        sets_.update { currentList ->
            val a = currentList.toMutableList()
            a.add(newSet)
            a
        }
    }

    fun removeSet(setToRemove: SetCardData) {
        sets_.update { currentList ->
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