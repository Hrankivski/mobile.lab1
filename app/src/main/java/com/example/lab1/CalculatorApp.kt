package com.example.lab1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab1.task1.Task1Screen
import com.example.lab1.task2.Task2Screen

@Composable
fun CalculatorApp() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Завдання 1", "Завдання 2")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        Text(
            text = "Лабораторна 1 — калькулятор палива",
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        when (selectedTab) {
            0 -> Task1Screen()
            1 -> Task2Screen()
        }
    }
}
