package com.example.lab1.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun NumberField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    suffix: String? = null,
    error: String? = null
) {
    Column(modifier = modifier) {
        OutlinedTextField(
            value = value,
            onValueChange = { raw ->
                // замінюємо кому на крапку, прибираємо все крім цифр і крапки
                val cleaned = raw
                    .replace(',', '.')
                    .filter { it.isDigit() || it == '.' }
                onValueChange(cleaned)
            },
            label = { Text(label) },
            singleLine = true,
            trailingIcon = if (suffix != null) { { Text(suffix) } } else null,
            modifier = Modifier.fillMaxWidth(),
            isError = error != null
        )

        if (!error.isNullOrEmpty()) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp
            )
        }
    }
}
