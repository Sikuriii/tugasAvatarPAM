// Di dalam file MainActivity.kt
package com.example.avatar2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.avatar2.ui.theme.Avatar2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Avatar2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation() // Panggil Composable Navigasi Utama
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "selection") {
        composable("selection") {
            // Fungsi ini sekarang dikenali karena akan diimpor
            SelectionScreen(navController = navController)
        }
        composable("male_avatar") {
            // Fungsi ini sekarang dikenali karena akan diimpor
            MaleAvatarScreen()
        }
        composable("female_avatar") {
            // Fungsi ini sekarang dikenali karena akan diimpor
            FemaleAvatarScreen()
        }
    }
}

fun composable(string: String, function: @Composable () -> Unit) {}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Avatar2Theme {
        AppNavigation()
    }
}