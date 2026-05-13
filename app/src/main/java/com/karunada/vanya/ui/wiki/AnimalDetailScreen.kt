package com.karunada.vanya.ui.wiki

import android.media.MediaPlayer
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FavoriteBorder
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
import com.karunada.vanya.data.model.WildlifeData
import com.karunada.vanya.ui.components.VideoPlayer
import com.karunada.vanya.ui.theme.ForestGreenPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimalDetailScreen(animalId: String?, navController: NavController) {
    val context = LocalContext.current
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    // Mock data with a working video URL (using a sample video)
    val animal = WildlifeData(
        id = animalId ?: "1",
        nameEn = "BENGAL TIGER",
        nameKn = "ಬಂಗಾಳ ಹುಲಿ",
        habitat = "Dense forests",
        diet = "Deer, wild boar",
        status = "Endangered",
        funFact = "Tigers are excellent swimmers and love water!",
        imageUrl = "🐅",
        soundUrl = "tiger_roar.mp3",
        videoUrl = "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4"
    )

    // Record History
    LaunchedEffect(animalId) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect
        val dbRef = FirebaseDatabase.getInstance().getReference("users/$uid/history/wiki/${animal.id}")
        
        dbRef.get().addOnSuccessListener { snapshot ->
            val existingCount = snapshot.child("viewCount").value as? Long ?: 0L
            val history = mapOf(
                "animalId" to animal.id,
                "animalName" to animal.nameEn,
                "viewedAt" to System.currentTimeMillis(),
                "viewCount" to (existingCount + 1)
            )
            dbRef.setValue(history)
        }

        val app = context.applicationContext as VanyaApplication
        app.database.historyDao().insertHistory(
            UserHistory(
                id = "wiki_${animal.id}",
                type = "wiki",
                itemId = animal.id,
                itemName = animal.nameEn,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    fun playSound() {
        mediaPlayer?.release()
        try {
            val afd = context.assets.openFd("sounds/${animal.soundUrl}")
            mediaPlayer = MediaPlayer().apply {
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                prepare()
                start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    DisposableEffect(Unit) {
        onDispose { mediaPlayer?.release() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = animal.nameEn, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Bookmark */ }) {
                        Icon(Icons.Default.FavoriteBorder, contentDescription = "Bookmark")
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
        ) {
            // Video Section
            if (animal.videoUrl.isNotEmpty()) {
                Text(
                    text = "🎥 EDUCATIONAL VIDEO",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreenPrimary
                )
                VideoPlayer(videoUrl = animal.videoUrl)
            } else {
                Box(
                    modifier = Modifier.fillMaxWidth().height(250.dp).padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = animal.imageUrl, fontSize = 120.sp)
                }
            }

            HorizontalDivider()

            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = animal.nameEn, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(text = animal.nameKn, fontSize = 20.sp, color = ForestGreenPrimary)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                FactRow(label = "🌍 Habitat", value = animal.habitat)
                FactRow(label = "🍖 Diet", value = animal.diet)
                FactRow(label = "🔢 Status", value = animal.status)
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(text = "💡 DID YOU KNOW?", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = animal.funFact, fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp))
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(
                    onClick = { playSound() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = ForestGreenPrimary)
                ) {
                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("HEAR ${animal.nameEn} SOUND")
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "✨ Powered by Gemini AI",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
            
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = { /* Previous */ }) { Text("← PREVIOUS") }
                TextButton(onClick = { /* Next */ }) { Text("NEXT →") }
            }
        }
    }
}

@Composable
fun FactRow(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(text = "$label: ", fontWeight = FontWeight.Bold)
        Text(text = value)
    }
}
