package fi.project.petcare.ui.screens.nutrition

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun NutritionScreen(petId: String) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Nutrition & Diet", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Daily Calorie Target", style = MaterialTheme.typography.titleMedium)
                Text("450 kcal", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.ExtraBold)
                LinearProgressIndicator(
                    progress = { 0.7f },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                )
                Text("315 / 450 kcal consumed", style = MaterialTheme.typography.bodySmall)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { /* TODO: Open Camera */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.QrCodeScanner, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Scan Food Barcode")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Nutritional Breakdown", style = MaterialTheme.typography.titleLarge)
        Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NutrientInfoCard("Protein", "24%", Modifier.weight(1f))
            NutrientInfoCard("Fat", "12%", Modifier.weight(1f))
            NutrientInfoCard("Fiber", "4%", Modifier.weight(1f))
        }
    }
}

@Composable
fun NutrientInfoCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
    }
}
