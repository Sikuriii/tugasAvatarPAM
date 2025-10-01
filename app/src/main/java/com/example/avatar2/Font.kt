// Di dalam file Type.kt

package com.example.avatar2 // PASTIKAN NAMA PAKET INI BENAR

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

// Definisikan keluarga font untuk Montserrat
val PoppinsFamily = FontFamily(
    // Menghubungkan file `montserrat_regular.ttf` dengan ketebalan Normal
    Font(R.font.poppins_bold, FontWeight.Normal),

    // Menghubungkan file `montserrat_bold.ttf` dengan ketebalan Bold
    Font(R.font.poppins_bold, FontWeight.Bold)
)