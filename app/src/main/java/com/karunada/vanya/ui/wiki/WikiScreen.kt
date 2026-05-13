package com.karunada.vanya.ui.wiki

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.karunada.vanya.data.model.WildlifeData
import com.karunada.vanya.ui.theme.ForestGreenPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WikiScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    
    // Mock data
    val wildlifeList = listOf(
        WildlifeData(id = "1", nameEn = "Tiger", nameKn = "ಹುಲಿ", category = "MAMMALS", imageUrl = "🐅"),
        WildlifeData(id = "2", nameEn = "Elephant", nameKn = "ಆನೆ", category = "MAMMALS", imageUrl = "🐘"),
        WildlifeData(id = "3", nameEn = "Panther", nameKn = "ಚಿರತೆ", category = "MAMMALS", imageUrl = "🐆"),
        WildlifeData(id = "4", nameEn = "Hornbill", nameKn = "ಕೋತಿ", category = "BIRDS", imageUrl = "🦜"),
        WildlifeData(id = "5", nameEn = "Eagle", nameKn = "ಹದ್ದು", category = "BIRDS", imageUrl = "🦅"),
        WildlifeData(id = "6", nameEn = "Peacock", nameKn = "ನವಿಲು", category = "BIRDS", imageUrl = "🦚")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Wildlife Wiki") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier
            .padding(padding)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search animals...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            val categories = wildlifeList.groupBy { it.category }
            
            categories.forEach { (category, animals) ->
                Text(
                    text = category,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = ForestGreenPrimary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                
                Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                    animals.forEach { animal ->
                        AnimalCard(animal) {
                            navController.navigate("animal_detail/${animal.id}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AnimalCard(animal: WildlifeData, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(end = 12.dp)
            .size(120.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = animal.imageUrl, fontSize = 40.sp)
            Text(text = animal.nameEn, fontWeight = FontWeight.Bold)
            Text(text = animal.nameKn, fontSize = 12.sp)
        }
    }
}
