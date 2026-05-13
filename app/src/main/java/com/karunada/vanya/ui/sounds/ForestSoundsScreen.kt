package com.karunada.vanya.ui.sounds

import android.media.MediaPlayer
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.karunada.vanya.VanyaApplication
import com.karunada.vanya.data.model.UserHistory
import com.karunada.vanya.ui.theme.ForestGreenPrimary
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForestSoundsScreen(navController: NavController) {
    var isQuizMode by remember { mutableStateOf(false) }
    val context = LocalContext.current
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    fun playSound(fileName: String) {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            val afd = context.assets.openFd("sounds/$fileName")
            mediaPlayer = MediaPlayer().apply {
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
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
                title = { Text("Forest Sounds") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    TextButton(onClick = { isQuizMode = !isQuizMode }) {
                        Text(if (isQuizMode) "🔊 Sounds" else "🎯 Quiz", color = ForestGreenPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (isQuizMode) {
                SoundQuizContent(onPlaySound = { playSound(it) })
            } else {
                ForestSoundsContent(onPlaySound = { playSound(it) })
            }
        }
    }
}

@Composable
fun ForestSoundsContent(onPlaySound: (String) -> Unit) {
    val sounds = listOf(
        SoundItem("🐅", "Tiger", "tiger_roar.mp3"),
        SoundItem("🐘", "Elephant", "elephant.mp3"),
        SoundItem("🦁", "Lion", "lion_sound.mp3")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "TAP TO HEAR", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Gray)
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            contentPadding = PaddingValues(vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sounds) { sound ->
                Card(
                    modifier = Modifier.aspectRatio(1f).clickable { onPlaySound(sound.file) },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Text(text = sound.emoji, fontSize = 32.sp)
                        Text(text = sound.name, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp), tint = ForestGreenPrimary)
                    }
                }
            }
        }
    }
}

@Composable
fun SoundQuizContent(onPlaySound: (String) -> Unit) {
    val context = LocalContext.current
    val quizData = listOf(
        QuizQuestion("tiger_roar.mp3", listOf("Tiger", "Lion", "Elephant"), "Tiger"),
        QuizQuestion("elephant.mp3", listOf("Lion", "Elephant", "Tiger"), "Elephant"),
        QuizQuestion("lion_sound.mp3", listOf("Elephant", "Tiger", "Lion"), "Lion")
    )

    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf("") }
    var score by remember { mutableIntStateOf(0) }
    var showResult by remember { mutableStateOf(false) }

    if (showResult) {
        // Record History once finished
        LaunchedEffect(Unit) {
            val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect
            val quizId = "quiz_${System.currentTimeMillis()}"
            
            // Firebase
            val quizHistory = mapOf(
                "score" to score,
                "totalQuestions" to quizData.size,
                "completedAt" to System.currentTimeMillis()
            )
            FirebaseDatabase.getInstance().getReference("users/$uid/history/quiz/$quizId").setValue(quizHistory)
            
            // Room
            val app = context.applicationContext as VanyaApplication
            app.database.historyDao().insertHistory(
                UserHistory(
                    id = quizId,
                    type = "quiz",
                    itemId = "forest_sounds_quiz",
                    itemName = "Forest Sounds Quiz",
                    score = score,
                    totalQuestions = quizData.size,
                    timestamp = System.currentTimeMillis()
                )
            )
        }

        Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text("Quiz Finished!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Your Score: $score / ${quizData.size}", fontSize = 18.sp)
            Button(onClick = { currentQuestionIndex = 0; score = 0; showResult = false }, modifier = Modifier.padding(top = 16.dp)) { Text("Restart Quiz") }
        }
    } else {
        val currentQuestion = quizData[currentQuestionIndex]
        Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Question ${currentQuestionIndex + 1} of ${quizData.size}", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = { onPlaySound(currentQuestion.soundFile) }, modifier = Modifier.padding(16.dp), colors = ButtonDefaults.buttonColors(containerColor = ForestGreenPrimary)) {
                Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("PLAY SOUND")
            }
            Text(text = "Which animal is this?", fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 16.dp))
            currentQuestion.options.forEach { option ->
                Row(modifier = Modifier.fillMaxWidth().clickable { selectedOption = option }.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = selectedOption == option, onClick = { selectedOption = option })
                    Text(text = option)
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    if (selectedOption == currentQuestion.correctAnswer) score++
                    if (currentQuestionIndex < quizData.size - 1) { currentQuestionIndex++; selectedOption = "" } else { showResult = true }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedOption.isNotEmpty()
            ) {
                Text(if (currentQuestionIndex < quizData.size - 1) "NEXT QUESTION" else "FINISH")
            }
        }
    }
}

data class SoundItem(val emoji: String, val name: String, val file: String)
data class QuizQuestion(val soundFile: String, val options: List<String>, val correctAnswer: String)
