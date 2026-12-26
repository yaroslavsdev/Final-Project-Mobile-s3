package com.example.myapplication.ui.screens.editSet

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.screens.CommonViewModel
import com.example.myapplication.ui.theme.BackgroundColor2
import com.example.myapplication.ui.theme.ErrorColor
import com.example.myapplication.ui.theme.MainColor

@Composable
fun EditSetScreen(
    cardId: Int,
    onBackClicked: () -> Unit,
    onRandomClicked: () -> Unit,
    viewModel: CommonViewModel
) {
    val sets by viewModel.sets.collectAsState()
    val currentSet = sets.find { it.id == cardId } ?: return

    var labelText by remember(cardId) { mutableStateOf(currentSet.label) }
    var optionsList by remember(cardId) { mutableStateOf(currentSet.options) }
    var newOptionText by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(top = 12.dp, bottom = 24.dp, start = 12.dp, end = 12.dp)
    ) {
        TextButton(
            onClick = onBackClicked,
            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp),
            modifier = Modifier.align(Alignment.Start)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))

            Text(text = "Назад", color = Color.White, fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Редактирование",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Название набора",
            color = Color.White.copy(alpha = 0.85f),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = labelText,
            onValueChange = {
                labelText = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            placeholder = { Text("Введите название") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Варианты",
            color = Color.White.copy(alpha = 0.85f),
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        optionsList.forEachIndexed { index, option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = option,
                    onValueChange = { newText ->
                        val temp = optionsList.toMutableList()
                        temp[index] = newText
                        optionsList = temp
                    },
                    modifier = Modifier.weight(1f).height(52.dp),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        val temp = optionsList.toMutableList()
                        temp.removeAt(index)
                        optionsList = temp
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorColor, contentColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(52.dp)
                ) {
                    Text("x", color = Color.White, fontSize = 22.sp, textAlign = TextAlign.Center)
                }
            }
        }

        if (optionsList.isEmpty()) {
            Text(
                text = "Вариантов пока нет. Добавьте хотя бы один.",
                color = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = newOptionText,
                onValueChange = {
                    newOptionText = it
                    errorMessage = ""
                },
                modifier = Modifier.weight(1f).height(52.dp),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                placeholder = { Text("Новый вариант") }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    if (newOptionText.isBlank()) {
                        errorMessage = "Введите текст варианта!"
                    } else {
                        optionsList = optionsList + newOptionText.trim()
                        newOptionText = ""
                    }
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BackgroundColor2, contentColor = Color.White)
            ) {
                Text(text = "+", fontSize = 22.sp, textAlign = TextAlign.Center)
            }
        }

        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = errorMessage, color = ErrorColor, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val cleanOptions = optionsList.filter { it.isNotBlank() }
                if (labelText.isBlank()) {
                    errorMessage = "Название набора не может быть пустым!"
                } else {
                    viewModel.updateSet(cardId, labelText.trim(), cleanOptions)
                    errorMessage = ""
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BackgroundColor2, contentColor = Color.White)
        ) {
            Text("Сохранить", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val cleanOptions = optionsList.filter { it.isNotBlank() }
                if (labelText.isBlank()) {
                    errorMessage = "Введите название набора!"
                } else if (cleanOptions.isEmpty()) {
                    errorMessage = "Добавьте хотя бы один вариант!"
                } else {
                    viewModel.updateSet(cardId, labelText.trim(), cleanOptions)
                    onRandomClicked()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MainColor)
        ) {
            Text("Выбрать случайно", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                viewModel.deleteSet(cardId)
                onBackClicked()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ErrorColor)
        ) {
            Text("Удалить набор", fontSize = 16.sp, color = Color.White)
        }
    }
}