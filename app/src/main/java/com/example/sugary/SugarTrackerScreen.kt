package com.example.sugary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SugarTrackerScreen(viewModel: SugarTrackerViewModel) {
    val entries by viewModel.entries.collectAsState()
    var title by remember { mutableStateOf("") }
    var grams by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Sugar Counter", style = MaterialTheme.typography.headlineMedium)
        Text("Track sugar in grams (g)", style = MaterialTheme.typography.bodyMedium)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Title (e.g., oatmeal)") },
        )

        OutlinedTextField(
            value = grams,
            onValueChange = { grams = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Amount in grams") },
        )

        Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
            TextButton(
                onClick = {
                    grams.toDoubleOrNull()?.let {
                        viewModel.addEntry(title = title, amountGrams = it)
                        title = ""
                        grams = ""
                    }
                },
            ) {
                Text("Add")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Total: ${"%.1f".format(viewModel.totalSugarGrams())} g")
                entries.forEach { entry ->
                    Text("${entry.date}: ${entry.title} - ${"%.1f".format(entry.amountGrams)} g")
                }
            }
        }
    }
}
