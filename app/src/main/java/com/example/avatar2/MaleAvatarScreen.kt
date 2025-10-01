// Di dalam file MaleAvatarScreen.kt
package com.example.avatar2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.avatar2.ui.theme.Avatar2Theme

data class MaleCharacterState(
    val isHeadVisible: Boolean = true,
    val isHairVisible: Boolean = true,
    val isMoustacheVisible: Boolean = true,
    val isEyesVisible: Boolean = true,
    val isEyebrowVisible: Boolean = true,
    val isBeardVisible: Boolean = true
)

@Composable
fun MaleAvatarScreen() {
    var characterState by remember { mutableStateOf(MaleCharacterState()) }
    Box(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxHeight().weight(1f).background(Color.White))
            Box(modifier = Modifier.fillMaxHeight().weight(1f).background(Color.White))
        }
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Halo Cowo",
                color = Color.Black,
                fontSize = 32.sp,
                modifier = Modifier.padding(top = 48.dp, bottom = 24.dp),
                fontFamily = PoppinsFamily, // Pastikan `PoppinsFamily` diimpor
                fontWeight = FontWeight.Bold,
            )
            Box(
                modifier = Modifier
                    .size(300.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                if (characterState.isHeadVisible) Image(
                    painter = painterResource(id = R.drawable.body),
                    contentDescription = "Head",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.matchParentSize()
                )
                if (characterState.isHairVisible) Image(
                    painter = painterResource(id = R.drawable.hair),
                    contentDescription = "Hair",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = (-120).dp)
                        .scale(0.65f)
                )
                if (characterState.isEyesVisible) Image(
                    painter = painterResource(id = R.drawable.eyes),
                    contentDescription = "Eyes",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = (-15).dp)
                        .scale(0.3f)
                )
                if (characterState.isEyebrowVisible) Image(
                    painter = painterResource(id = R.drawable.eyebrow),
                    contentDescription = "Eyebrow",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = (-65).dp)
                        .scale(0.4f)
                )
                if (characterState.isBeardVisible) Image(
                    painter = painterResource(id = R.drawable.beard),
                    contentDescription = "Beard",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = 100.dp)
                        .scale(0.5f)
                )
                if (characterState.isMoustacheVisible) Image(
                    painter = painterResource(id = R.drawable.moustache),
                    contentDescription = "Moustache",
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = 50.dp)
                        .scale(0.7f)
                )
            }
            Column(modifier = Modifier.padding(top = 24.dp)) {
                MaleChecklistItem(label = "Hair", isChecked = characterState.isHairVisible, onCheckedChange = { characterState = characterState.copy(isHairVisible = it) })
                MaleChecklistItem(label = "Moustache", isChecked = characterState.isMoustacheVisible, onCheckedChange = { characterState = characterState.copy(isMoustacheVisible = it) })
                MaleChecklistItem(label = "Eyebrow", isChecked = characterState.isEyebrowVisible, onCheckedChange = { characterState = characterState.copy(isEyebrowVisible = it) })
                MaleChecklistItem(label = "Beard", isChecked = characterState.isBeardVisible, onCheckedChange = { characterState = characterState.copy(isBeardVisible = it) })
            }
        }
    }
}

@Composable
fun MaleChecklistItem(label: String, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 60.dp)
    ) {
        Checkbox(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFF00C853),
                uncheckedColor = Color.LightGray
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = label, color = Color.Black, fontSize = 18.sp, fontFamily = PoppinsFamily, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 740)
@Composable
fun MaleAvatarScreenPreview() {
    Avatar2Theme {
        Surface(modifier = Modifier.fillMaxSize()) {
            MaleAvatarScreen()
        }
    }
}