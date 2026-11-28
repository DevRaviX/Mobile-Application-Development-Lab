package com.ravi.practical5.ui.tables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun AddTableDialog(
    existingNumbers: Set<Int>,
    onDismiss: () -> Unit,
    onConfirm: (tableNumber: Int, capacity: Int) -> Unit
) {
    var tableNumberText by remember { mutableStateOf("") }
    var capacityText by remember { mutableStateOf("4") }
    var errorText by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add New Table") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = tableNumberText,
                    onValueChange = { input ->
                        if (input.all { it.isDigit() }) {
                            tableNumberText = input
                            errorText = null
                        }
                    },
                    label = { Text("Table Number") },
                    placeholder = { Text("e.g. 7") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = capacityText,
                    onValueChange = { input ->
                        if (input.all { it.isDigit() }) {
                            capacityText = input
                            errorText = null
                        }
                    },
                    label = { Text("Seating Capacity") },
                    placeholder = { Text("e.g. 4") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                errorText?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val number = tableNumberText.toIntOrNull()
                    val capacity = capacityText.toIntOrNull()
                    when {
                        number == null || number <= 0 -> errorText = "Enter a valid table number"
                        existingNumbers.contains(number) -> errorText = "Table $number already exists"
                        capacity == null || capacity <= 0 -> errorText = "Enter valid seating capacity"
                        else -> onConfirm(number, capacity)
                    }
                }
            ) {
                Text("Add Table")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
