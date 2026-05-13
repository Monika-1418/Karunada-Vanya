package com.karunada.vanya.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.karunada.vanya.VanyaApplication
import com.karunada.vanya.data.model.UserHistory
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(navController: NavController) {
    val context = LocalContext.current
    val app = context.applicationContext as VanyaApplication
    val historyDao = app.database.historyDao()
    
    val historyList by historyDao.getAllHistory().collectAsState(initial = emptyList())
    
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Wiki", "Alerts", "Quizzes", "Guides")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My History") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 16.dp) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }
            
            val filteredHistory = when (selectedTab) {
                0 -> historyList.filter { it.type == "wiki" }
                1 -> historyList.filter { it.type == "alert" }
                2 -> historyList.filter { it.type == "quiz" }
                3 -> historyList.filter { it.type == "guide" }
                else -> emptyList()
            }

            if (filteredHistory.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Text("No history found in this category", color = Color.Gray)
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(filteredHistory) { item ->
                        HistoryItem(item)
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}

@Composable
fun HistoryItem(history: UserHistory) {
    val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
    val dateString = sdf.format(Date(history.timestamp))

    ListItem(
        headlineContent = { Text(history.itemName, fontWeight = FontWeight.Bold) },
        supportingContent = { 
            Column {
                Text(dateString, fontSize = 12.sp, color = Color.Gray)
                if (history.type == "quiz" && history.score != null) {
                    Text("Score: ${history.score}/${history.totalQuestions}", color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    )
}
