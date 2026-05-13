package com.karunada.vanya.ui.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunada.vanya.ui.theme.ForestGreenPrimary

@Composable
fun UserTypeSelectionScreen(onTypeSelected: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Who will use this app?",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        UserTypeCard(
            title = "👦 CHILD",
            description = "Age 6-16 years\nWildlife Learning",
            onClick = { onTypeSelected("child") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        UserTypeCard(
            title = "👨‍🌾 ADULT",
            description = "Village Resident\nWildlife Alerts",
            onClick = { onTypeSelected("adult") }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "(You can switch later)",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun UserTypeCard(title: String, description: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = ForestGreenPrimary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = description, fontSize = 16.sp)
        }
    }
}
