package com.karunada.vanya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.karunada.vanya.ui.auth.LoginScreen
import com.karunada.vanya.ui.auth.SignUpScreen
import com.karunada.vanya.ui.home.HomeScreen
import com.karunada.vanya.ui.wiki.WikiScreen
import com.karunada.vanya.ui.wiki.AnimalDetailScreen
import com.karunada.vanya.ui.alerts.AlertScreen
import com.karunada.vanya.ui.alerts.AddAlertScreen
import com.karunada.vanya.ui.guide.GuideScreen
import com.karunada.vanya.ui.profile.ProfileScreen
import com.karunada.vanya.ui.profile.HistoryScreen
import com.karunada.vanya.ui.sounds.ForestSoundsScreen
import com.karunada.vanya.ui.theme.KarunyaTheme
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KarunyaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { userName ->
                    val encodedName = URLEncoder.encode(userName, StandardCharsets.UTF_8.toString())
                    navController.navigate("home/$encodedName") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate("signup")
                }
            )
        }
        composable("signup") {
            SignUpScreen(
                onSignUpSuccess = { userName ->
                    val encodedName = URLEncoder.encode(userName, StandardCharsets.UTF_8.toString())
                    navController.navigate("home/$encodedName") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(
            route = "home/{userName}",
            arguments = listOf(navArgument("userName") { type = NavType.StringType })
        ) { backStackEntry ->
            val encodedName = backStackEntry.arguments?.getString("userName") ?: "Explorer"
            val userName = URLDecoder.decode(encodedName, StandardCharsets.UTF_8.toString())
            HomeScreen(navController = navController, userName = userName)
        }
        composable("wiki") {
            WikiScreen(navController = navController)
        }
        composable("animal_detail/{animalId}") { backStackEntry ->
            val animalId = backStackEntry.arguments?.getString("animalId")
            AnimalDetailScreen(animalId = animalId, navController = navController)
        }
        composable("alerts") {
            AlertScreen(navController = navController)
        }
        composable("add_alert") {
            AddAlertScreen(navController = navController)
        }
        composable("safety") {
            GuideScreen(navController = navController)
        }
        composable("profile") {
            ProfileScreen(navController = navController)
        }
        composable("history") {
            HistoryScreen(navController = navController)
        }
        composable("sounds") {
            ForestSoundsScreen(navController = navController)
        }
    }
}
