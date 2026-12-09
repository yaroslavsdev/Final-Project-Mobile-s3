package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.BackgroundColor

@Composable
fun DrawLetter(letter: Char) {
    Box(
        modifier = Modifier.size(100.dp).background(color = BackgroundColor).padding(10.dp),
        contentAlignment = Alignment.TopStart
    ) {
        Text(text = letter.toString())
    }
}

@Composable
fun DrawSetCard(currentCard: SetCardData) {
    Card(
        modifier = Modifier.fillMaxSize().padding(10.dp)
    ) {
        Row(
            modifier = Modifier.padding(10.dp)
        ) {
            val firstLetter: Char = if (currentCard.label.isNotEmpty()) {
                currentCard.label.first()
            } else {
                'X'
            }

            DrawLetter(firstLetter)

            Column {
                Text(text = currentCard.label)

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = "Вариантов: ${currentCard.options.size}")
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun Test() {
    val data: List<String> = listOf("Minecraft", "CS")
    val testCard = SetCardData("Во что поиграть?", data)
    DrawSetCard(testCard)
}