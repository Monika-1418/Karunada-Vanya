package com.karunada.vanya.ui.guide

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.karunada.vanya.VanyaApplication
import com.karunada.vanya.data.model.UserHistory
import com.karunada.vanya.ui.theme.ForestGreenPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuideScreen(navController: NavController) {
    val context = LocalContext.current
    val guideName = "Elephant Encounter Guide"
    val guideId = "elephant_encounter"

    // Record History
    LaunchedEffect(Unit) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect
        
        // Firebase
        val guideHistory = mapOf(
            "guideId" to guideId,
            "guideName" to guideName,
            "readAt" to System.currentTimeMillis()
        )
        FirebaseDatabase.getInstance().getReference("users/$uid/history/guides/$guideId").setValue(guideHistory)
        
        // Room
        val app = context.applicationContext as VanyaApplication
        app.database.historyDao().insertHistory(
            UserHistory(
                id = "guide_$guideId",
                type = "guide",
                itemId = guideId,
                itemName = guideName,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Safety Guide") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            item {
                Text(
                    text = guideName,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = ForestGreenPrimary
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            item { GuideSection(title = "✅ DO'S", items = listOf(
                "Stay calm and keep a safe distance (at least 50m).",
                "Move slowly and avoid sudden movements.",
                "Give the elephant a clear path to move away.",
                "Keep your pets/livestock secured and quiet."
            ), color = Color(0xFF2E7D32), icon = Icons.Default.CheckCircle) }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            item { GuideSection(title = "❌ DON'TS", items = listOf(
                "Do not use camera flash or shine bright lights.",
                "Do not shout or make loud noises to scare it.",
                "Do not block the elephant's exit route.",
                "Do not attempt to feed or approach the elephant."
            ), color = Color(0xFFC62828), icon = Icons.Default.Cancel) }

            item {
                Spacer(modifier = Modifier.height(32.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Call, contentDescription = null, tint = Color.Red)
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("Emergency Contact", fontWeight = FontWeight.Bold)
                            Text("Forest Dept: 1926", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GuideSection(title: String, items: List<String>, color: Color, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column {
        Text(text = title, fontWeight = FontWeight.Bold, color = color, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(8.dp))
        items.forEach { item ->
            Row(modifier = Modifier.padding(vertical = 4.dp)) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = color)
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = item, fontSize = 15.sp)
            }
        }
    }
}
