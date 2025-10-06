package com.example.lab1.task1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab1.components.NumberField

@Composable
fun Task1Screen() {
    var Hp by remember { mutableStateOf("") }
    var Cp by remember { mutableStateOf("") }
    var Sp by remember { mutableStateOf("") }
    var Np by remember { mutableStateOf("") }
    var Op by remember { mutableStateOf("") }
    var Wp by remember { mutableStateOf("") }
    var Ap by remember { mutableStateOf("") }
    var output by remember { mutableStateOf("") }

    val scroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Введіть склад палива (на робочу масу), %", color = MaterialTheme.colorScheme.onSurface)

        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
            NumberField("Hₚ (%)", Hp, { Hp = it }, modifier = Modifier.weight(1f))
            NumberField("Cₚ (%)", Cp, { Cp = it }, modifier = Modifier.weight(1f))
        }

        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
            NumberField("Sₚ (%)", Sp, { Sp = it }, modifier = Modifier.weight(1f))
            NumberField("Nₚ (%)", Np, { Np = it }, modifier = Modifier.weight(1f))
        }

        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
            NumberField("Oₚ (%)", Op, { Op = it }, modifier = Modifier.weight(1f))
            NumberField("Wₚ (%)", Wp, { Wp = it }, modifier = Modifier.weight(1f))
        }

        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
            NumberField("Aₚ (%)", Ap, { Ap = it }, modifier = Modifier.weight(1f))
            Button(onClick = {
                Hp = "1.9"; Cp = "21.1"; Sp = "2.60"; Np = "0.20"; Op = "7.10"; Wp = "53.0"; Ap = "14.1"
            }, modifier = Modifier.weight(1f)) { Text("Заповнити приклад") }
        }

        Button(onClick = { output = computeTask1(Hp, Cp, Sp, Np, Op, Wp, Ap) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Розрахувати") }

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp)) {
                Text("Результат:", color = MaterialTheme.colorScheme.onSurface)
                Spacer(Modifier.height(8.dp))
                Text(
                    text = if (output.isEmpty()) "Натисніть «Розрахувати»." else output,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(Modifier.height(30.dp))
    }
}
