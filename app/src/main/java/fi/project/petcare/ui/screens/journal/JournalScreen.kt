package fi.project.petcare.ui.screens.journal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import fi.project.petcare.domain.model.JournalEntry
import fi.project.petcare.domain.model.JournalType
import java.util.*

@Composable
fun JournalScreen(petId: String) {
    val entries = remember { mutableStateListOf(
        JournalEntry(UUID.randomUUID().toString(), petId, JournalType.WALK, Date(), "Long walk in the park", "Happy"),
        JournalEntry(UUID.randomUUID().toString(), petId, JournalType.FEEDING, Date(), "Morning kibble", "Hungry")
    ) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO */ }) {
                Icon(Icons.Default.Add, contentDescription = "Add Entry")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Care Journal", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Track daily routines and moods.", style = MaterialTheme.typography.bodyMedium)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Recent Activity", style = MaterialTheme.typography.titleLarge)
                IconButton(onClick = { }) { Icon(Icons.Default.History, contentDescription = null) }
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(entries) { entry ->
                    JournalCard(entry)
                }
            }
        }
    }
}

@Composable
fun JournalCard(entry: JournalEntry) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(entry.type.name.take(1))
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(entry.type.name, style = MaterialTheme.typography.titleMedium)
                Text(entry.notes ?: "", style = MaterialTheme.typography.bodyMedium)
                Text(entry.timestamp.toString(), style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
