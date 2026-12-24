package com.example.myapplication.ui.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.components.DrawSetCard
import com.example.myapplication.ui.screens.CommonViewModel
import com.example.myapplication.ui.theme.MainColor

@Composable
fun MainScreen(
    onItemClicked: (Int) -> Unit,
    onCreateClicked: () -> Unit,
    viewModel: CommonViewModel
) {
    val sets by viewModel.sets.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp)
    ) {
        Text(
            text = "Мои наборы",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (sets.isEmpty()) {
            Text(
                text = "Список пуст. Создайте свой первый набор!",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 16.dp)
            )
        } else {
            sets.forEachIndexed { id, item ->
                DrawSetCard(
                    currentCard = item,
                    onCardClicked = { onItemClicked(id) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onCreateClicked() },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MainColor, contentColor = Color.Black)
        ) {
            Text(text = "+ Новый набор", fontSize = 18.sp)
        }
    }
}