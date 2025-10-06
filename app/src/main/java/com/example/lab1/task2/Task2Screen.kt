package com.example.lab1.task2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab1.components.NumberField

@Composable
fun Task2Screen() {
    var Hg by remember { mutableStateOf("") }
    var Cg by remember { mutableStateOf("") }
    var Og by remember { mutableStateOf("") }
    var Sg by remember { mutableStateOf("") }
    var Qdaf by remember { mutableStateOf("") }
    var Wr by remember { mutableStateOf("") }
    var Ad by remember { mutableStateOf("") }
    var Vg by remember { mutableStateOf("") }

    var output by remember { mutableStateOf("") }
    val scroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Перерахунок мазуту (з горючої на робочу масу)", color = MaterialTheme.colorScheme.onSurface)

        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
            NumberField("Hᵍ (%)", Hg, { Hg = it }, modifier = Modifier.weight(1f))
            NumberField("Cᵍ (%)", Cg, { Cg = it }, modifier = Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
            NumberField("Oᵍ (%)", Og, { Og = it }, modifier = Modifier.weight(1f))
            NumberField("Sᵍ (%)", Sg, { Sg = it }, modifier = Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
            NumberField("Qdaf (МДж/кг)", Qdaf, { Qdaf = it }, modifier = Modifier.weight(1f))
            NumberField("Wᵣ (%)", Wr, { Wr = it }, modifier = Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
            NumberField("A (dry) (%)", Ad, { Ad = it }, modifier = Modifier.weight(1f))
            NumberField("Vᵍ (мг/кг)", Vg, { Vg = it }, modifier = Modifier.weight(1f))
        }

        Button(
            onClick = {
                // контрольний приклад із PDF
                Hg = "11.20"; Cg = "85.50"; Og = "0.80"; Sg = "2.50"
                Qdaf = "40.40"; Wr = "2.00"; Ad = "0.15"; Vg = "333.3"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Заповнити приклад")
        }

        Button(
            onClick = {
                output = computeTask2(Hg, Cg, Og, Sg, Qdaf, Wr, Ad, Vg)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Розрахувати")
        }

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
