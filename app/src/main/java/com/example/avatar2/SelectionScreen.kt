// Di dalam file SelectionScreen.kt

package com.example.avatar2 // Sesuaikan dengan paket Anda

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun SelectionScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Anda Laki-laki atau Perempuan?", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = { navController.navigate("female_avatar") }) {
                Text("Perempuan")
            }
            Button(onClick = { navController.navigate("male_avatar") }) {
                Text("Laki-laki")
            }
        }
    }
}