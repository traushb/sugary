package com.example.sugary

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.time.LocalDate

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SugarTrackerScreen(viewModel: SugarTrackerViewModel) {
    val entries by viewModel.entries.collectAsState()
    val totalGrams by viewModel.totalGrams.collectAsState()
    val csvPreview by viewModel.lastExport.collectAsState()

    var title by remember { mutableStateOf("") }
    var grams by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Sugary Timeline") }) },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Today’s total", style = MaterialTheme.typography.titleMedium)
                    Text("${"%.1f".format(totalGrams)} g", style = MaterialTheme.typography.displaySmall)
                }
            }

            OutlinedTextField(title, { title = it }, label = { Text("Food title") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(grams, { grams = it }, label = { Text("Sugar grams") }, modifier = Modifier.fillMaxWidth())

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = {
                    grams.toDoubleOrNull()?.let { parsed ->
                        viewModel.addEntry(title = title, grams = parsed, date = LocalDate.now())
                        title = ""
                        grams = ""
                    }
                }) { Text("Add") }
                FilledTonalButton(onClick = { viewModel.exportCsv() }) { Text("Export CSV") }
            }

            TimelineGraph(entries = entries, modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                items(entries, key = { it.id }) { entry ->
                    Card {
                        Text(
                            text = "${LocalDate.ofEpochDay(entry.dateEpochDay)} • ${entry.title}: ${"%.1f".format(entry.amountGrams)} g",
                            modifier = Modifier.padding(12.dp),
                        )
                    }
                }
            }

            if (csvPreview.isNotBlank()) {
                Card {
                    Column(Modifier.padding(12.dp)) {
                        Text("CSV Preview", style = MaterialTheme.typography.titleSmall)
                        Text(csvPreview)
                    }
                }
            }
        }
    }
}

@Composable
private fun TimelineGraph(entries: List<SugarEntry>, modifier: Modifier = Modifier) {
    if (entries.isEmpty()) {
        Box(modifier = modifier, contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Add entries to see progress graph")
        }
        return
    }

    val max = entries.maxOf { it.amountGrams }.coerceAtLeast(1.0)
    Canvas(modifier = modifier.padding(8.dp)) {
        val stepX = size.width / (entries.size.coerceAtLeast(2) - 1).coerceAtLeast(1)
        entries.zipWithNext().forEachIndexed { index, pair ->
            val startY = size.height - ((pair.first.amountGrams / max) * size.height).toFloat()
            val endY = size.height - ((pair.second.amountGrams / max) * size.height).toFloat()
            drawLine(
                color = Color(0xFF6750A4),
                start = Offset(x = index * stepX, y = startY),
                end = Offset(x = (index + 1) * stepX, y = endY),
                strokeWidth = 6f,
            )
        }
    }
}
