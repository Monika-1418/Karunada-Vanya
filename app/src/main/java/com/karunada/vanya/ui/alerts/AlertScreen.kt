package com.karunada.vanya.ui.alerts

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.karunada.vanya.data.model.Alert
import com.karunada.vanya.ui.components.OSMMapView
import com.karunada.vanya.ui.theme.ForestGreenPrimary
import org.osmdroid.util.GeoPoint

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlertScreen(navController: NavController) {
    // Mock data for alerts with coordinates
    val alerts = listOf(
        Alert(id = "1", animalType = "Elephant", description = "Near Bandipur Gate", timestamp = System.currentTimeMillis() - 2700000),
        Alert(id = "2", animalType = "Leopard", description = "Village Road, Sector 3", timestamp = System.currentTimeMillis() - 10800000)
    )

    // Example points for markers
    val markers = listOf(
        GeoPoint(11.6667, 76.6250), // Bandipur
        GeoPoint(11.6700, 76.6300)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Live Alerts") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate("add_alert") }) {
                        Icon(Icons.Default.Add, contentDescription = "Add Alert")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("add_alert") },
                containerColor = ForestGreenPrimary,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Alert")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // OpenStreetMap View
            OSMMapView(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .padding(16.dp),
                markers = markers
            )

            Text(
                text = "ACTIVE ALERTS (${alerts.size})",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(alerts) { alert ->
                    AlertItem(alert)
                }
            }
        }
    }
}

@Composable
fun AlertItem(alert: Alert) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val emoji = when (alert.animalType) {
                    "Elephant" -> "🐘"
                    "Leopard" -> "🐆"
                    else -> "📍"
                }
                Text(text = emoji, fontSize = 24.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "${alert.animalType} Spotted", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            Text(text = "📍 ${alert.description}", fontSize = 14.sp)
            Text(text = "⏰ Reported 45 minutes ago", fontSize = 12.sp, color = Color.Gray)
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Expires in 5h 15m", fontSize = 12.sp, color = Color.Red)
                Button(
                    onClick = { /* WhatsApp Integration */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
                ) {
                    Text("WHATSAPP ALERT")
                }
            }
        }
    }
}
