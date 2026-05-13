package com.karunada.vanya.ui.profile

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
fun ProfileScreen(navController: NavController) {
    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()
    val user = auth.currentUser
    val database = FirebaseDatabase.getInstance().getReference("users")
    
    val app = context.applicationContext as VanyaApplication
    val historyDao = app.database.historyDao()
    val historyList by historyDao.getAllHistory().collectAsState(initial = emptyList())

    val sharedPref = context.getSharedPreferences("vanya_prefs", Context.MODE_PRIVATE)
    var userName by remember { mutableStateOf(sharedPref.getString("userName", user?.displayName ?: "User") ?: "User") }
    var userEmail by remember { mutableStateOf(user?.email ?: "Not logged in") }
    var userAge by remember { mutableStateOf("...") }
    var userType by remember { mutableStateOf(sharedPref.getString("userType", "adult") ?: "adult") }

    LaunchedEffect(user?.uid) {
        user?.uid?.let { uid ->
            database.child(uid).get().addOnSuccessListener { snapshot ->
                val name = snapshot.child("name").value as? String
                val age = snapshot.child("age").value?.toString()
                val type = snapshot.child("userType").value as? String
                
                if (name != null) {
                    userName = name
                    sharedPref.edit().putString("userName", name).apply()
                }
                if (age != null) userAge = age
                if (type != null) {
                    userType = type
                    sharedPref.edit().putString("userType", type).apply()
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Header
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person, 
                    contentDescription = null, 
                    modifier = Modifier.size(64.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(text = userName, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(text = userEmail, fontSize = 16.sp, color = Color.Gray)
            Text(text = "Type: ${userType.replaceFirstChar { it.uppercase() }}", fontSize = 14.sp, color = ForestGreenPrimary)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // User Details Section
            SectionHeader("USER DETAILS")
            ProfileMenuItem(icon = Icons.Default.Badge, title = "Name", value = userName)
            ProfileMenuItem(icon = Icons.Default.Email, title = "Email", value = userEmail)
            ProfileMenuItem(icon = Icons.Default.CalendarToday, title = "Age", value = userAge)
            ProfileMenuItem(icon = Icons.Default.Language, title = "Language", value = "English")
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // My Activity Section
            SectionHeader("MY ACTIVITY")
            val wikiCount = historyList.count { it.type == "wiki" }
            val alertCount = historyList.count { it.type == "alert" }
            val quizCount = historyList.count { it.type == "quiz" }
            val guideCount = historyList.count { it.type == "guide" }

            ActivityItem(label = "📖 Recently Viewed", value = "$wikiCount animals")
            ActivityItem(label = "🚨 Alerts Sent", value = alertCount.toString())
            ActivityItem(label = "📚 Guides Read", value = guideCount.toString())
            ActivityItem(label = "🎯 Quizzes Taken", value = quizCount.toString())
            
            Button(
                onClick = { navController.navigate("history") },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = ForestGreenPrimary)
            ) {
                Text("VIEW FULL HISTORY")
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            // About Section
            SectionHeader("ABOUT")
            ProfileMenuItem(icon = Icons.Default.Info, title = "About Vanya")
            ProfileMenuItem(icon = Icons.Default.Description, title = "Privacy Policy")
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = { 
                    auth.signOut()
                    sharedPref.edit().clear().apply()
                    navController.navigate("login") { 
                        popUpTo(0) { inclusive = true } 
                    } 
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Icon(Icons.Default.ExitToApp, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("LOGOUT")
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray,
            modifier = Modifier.padding(vertical = 8.dp)
        )
        HorizontalDivider()
    }
}

@Composable
fun ProfileMenuItem(icon: ImageVector, title: String, value: String? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = ForestGreenPrimary)
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = title, modifier = Modifier.weight(1f))
        if (value != null) {
            Text(text = value, color = Color.Gray, fontSize = 14.sp)
        }
        Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.Gray)
    }
}

@Composable
fun ActivityItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label)
        Text(text = value, fontWeight = FontWeight.Bold)
    }
}
