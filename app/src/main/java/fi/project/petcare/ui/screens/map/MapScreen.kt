package fi.project.petcare.ui.screens.map

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun MapScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = MaterialTheme.shapes.large
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(48.dp), tint = MaterialTheme.colorScheme.primary)
                    Text("Interactive Map Integration", style = MaterialTheme.typography.titleLarge)
                    Text("Find pet-friendly spots nearby", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text("Nearby Pet-Friendly Spots", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            
            val spots = listOf("Bark Park", "Paws Cafe", "Happy Tail Hotel")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(spots) { spot ->
                    PlaceCard(spot)
                }
            }
        }
    }
}

@Composable
fun PlaceCard(name: String) {
    Card(modifier = Modifier.width(200.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Star, 
                    contentDescription = null, 
                    modifier = Modifier.size(16.dp), 
                    tint = Color(0xFFFFD700)
                )
                Text(" 4.8", style = MaterialTheme.typography.bodySmall)
            }
            Text("Open until 8:00 PM", style = MaterialTheme.typography.labelSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { }, modifier = Modifier.fillMaxWidth()) {
                Text("Directions")
            }
        }
    }
}
