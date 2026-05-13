package com.karunada.vanya.ui.home

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import androidx.navigation.compose.currentBackStackEntryAsState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.karunada.vanya.ui.theme.ForestGreenPrimary
import com.karunada.vanya.ui.theme.LeafGreen
import kotlinx.coroutines.launch
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, userName: String) {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("vanya_prefs", Context.MODE_PRIVATE)
    
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val auth = FirebaseAuth.getInstance()
    val database = FirebaseDatabase.getInstance().getReference("users")
    
    var displayName by remember { mutableStateOf(sharedPref.getString("userName", userName) ?: userName) }
    var userType by remember { mutableStateOf(sharedPref.getString("userType", "adult") ?: "adult") }

    LaunchedEffect(Unit) {
        val uid = auth.currentUser?.uid ?: return@LaunchedEffect
        database.child(uid).get().addOnSuccessListener { snapshot ->
            val name = snapshot.child("name").value as? String
            val type = snapshot.child("userType").value as? String
            
            if (name != null) {
                displayName = name
                sharedPref.edit().putString("userName", name).apply()
            }
            if (type != null) {
                userType = type
                sharedPref.edit().putString("userType", type).apply()
            }
        }
    }

    val greetingText = if (userType == "child") "Hello, Wildlife Explorer! 🌿" else "Stay Safe, $displayName 🛡️"
    val barTitle = if (displayName.length > 15) "Hi, ${displayName.split(" ")[0]} 👋" else "Hi, $displayName 👋"

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(modifier = Modifier.height(12.dp))
                Text("Karunada-Vanya", modifier = Modifier.padding(16.dp), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = true,
                    onClick = { scope.launch { drawerState.close() } },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("Profile") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate("profile")
                    },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("Safety Guide") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate("safety")
                    },
                    icon = { Icon(Icons.Default.HealthAndSafety, contentDescription = null) }
                )
                Spacer(modifier = Modifier.weight(1f))
                Text("Version 1.0", modifier = Modifier.padding(16.dp), color = Color.Gray, fontSize = 12.sp)
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { 
                        Text(text = barTitle, fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                        }
                    },
                    actions = {
                        IconButton(onClick = { navController.navigate("alerts") }) {
                            BadgedBox(badge = { Badge { Text("3") } }) {
                                Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White)
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = ForestGreenPrimary)
                )
            },
            bottomBar = { BottomNavigationBar(navController, displayName, userType) }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Text(text = greetingText, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "🌤️ Sunny · Bandipur Area", fontSize = 16.sp, color = Color.Gray)
                
                Spacer(modifier = Modifier.height(24.dp))

                if (userType == "child") {
                    WildlifeWikiSection(navController)
                    Spacer(modifier = Modifier.height(24.dp))
                    ForestSoundsSection(navController)
                    Spacer(modifier = Modifier.height(24.dp))
                    LiveAlertsSection(navController)
                    Spacer(modifier = Modifier.height(24.dp))
                    SafetyGuideSection(navController)
                } else {
                    LiveAlertsSection(navController)
                    Spacer(modifier = Modifier.height(24.dp))
                    SafetyGuideSection(navController)
                    Spacer(modifier = Modifier.height(24.dp))
                    WildlifeWikiSection(navController)
                    Spacer(modifier = Modifier.height(24.dp))
                    ForestSoundsSection(navController)
                }
            }
        }
    }
}

@Composable
fun WildlifeWikiSection(navController: NavController) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "📚 WILDLIFE WIKI", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            TextButton(onClick = { navController.navigate("wiki") }) {
                Text("SEE ALL →", color = ForestGreenPrimary)
            }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            val animals = listOf("🐅 Tiger", "🐘 Elephant", "🦜 Hornbill", "🐆 Panther")
            items(animals) { animal ->
                Card(
                    modifier = Modifier.size(100.dp).clickable { navController.navigate("wiki") },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Text(text = animal)
                    }
                }
            }
        }
    }
}

@Composable
fun LiveAlertsSection(navController: NavController) {
    Column {
        Text(text = "🚨 LIVE ALERTS (2 Active)", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(bottom = 12.dp))
        AlertCard(animal = "🐘 Elephant", distance = "2.3 km away", time = "45m ago") {
            navController.navigate("alerts")
        }
        Spacer(modifier = Modifier.height(8.dp))
        AlertCard(animal = "🐆 Leopard", distance = "5.1 km away", time = "3h ago") {
            navController.navigate("alerts")
        }
    }
}

@Composable
fun AlertCard(animal: String, distance: String, time: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(text = animal, fontWeight = FontWeight.Bold)
                Text(text = time, color = Color.Gray)
            }
            Text(text = distance, color = Color.Gray)
            TextButton(onClick = onClick, modifier = Modifier.align(Alignment.End)) {
                Text("VIEW ON MAP", color = ForestGreenPrimary)
            }
        }
    }
}

@Composable
fun SafetyGuideSection(navController: NavController) {
    Column {
        Text(text = "🛡️ SAFETY GUIDE", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(bottom = 12.dp))
        Card(
            modifier = Modifier.fillMaxWidth().clickable { navController.navigate("safety") },
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "\"What to do if elephant enters your farm\"", fontWeight = FontWeight.Medium)
                TextButton(onClick = { navController.navigate("safety") }) {
                    Text("OPEN GUIDE →", color = ForestGreenPrimary)
                }
            }
        }
    }
}

@Composable
fun ForestSoundsSection(navController: NavController) {
    Column {
        Text(text = "🎵 FOREST SOUNDS", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(bottom = 12.dp))
        Button(
            onClick = { navController.navigate("sounds") },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = LeafGreen)
        ) {
            Text("PLAY & LEARN →")
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavController, userName: String, userType: String) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = currentRoute?.startsWith("home") == true,
            onClick = { 
                if (currentRoute?.startsWith("home") != true) {
                    val encodedName = URLEncoder.encode(userName, StandardCharsets.UTF_8.toString())
                    navController.navigate("home/$encodedName") {
                        popUpTo("home/{userName}") { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.MenuBook, contentDescription = "Wiki") },
            label = { Text("Wiki") },
            selected = currentRoute == "wiki",
            onClick = { navController.navigate("wiki") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Warning, contentDescription = "Alerts") },
            label = { Text("Alerts") },
            selected = currentRoute == "alerts",
            onClick = { navController.navigate("alerts") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.HealthAndSafety, contentDescription = "Safety") },
            label = { Text("Safety") },
            selected = currentRoute == "safety",
            onClick = { navController.navigate("safety") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            label = { Text("Profile") },
            selected = currentRoute == "profile",
            onClick = { navController.navigate("profile") }
        )
    }
}
