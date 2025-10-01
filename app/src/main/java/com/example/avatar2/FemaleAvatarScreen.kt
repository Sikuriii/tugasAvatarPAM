// Di dalam file FemaleAvatarScreen.kt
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

data class FemaleCharacterState(
    val isFemaleHeadVisible: Boolean = true,
    val isFemaleHairVisible: Boolean = true,
    val isFemaleNoseVisible: Boolean = true,
    val isFemaleEyesVisible: Boolean = true,
    val isFemaleEyebrowVisible: Boolean = true,
    val isFemaleMouthVisible: Boolean = true
)

@Composable
fun FemaleAvatarScreen() {
    var femaleCharacterState by remember { mutableStateOf(FemaleCharacterState()) }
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
                text = "Halo Cewe",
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
                if (femaleCharacterState.isFemaleHeadVisible) Image(
                    painter = painterResource(id = R.drawable.face_0004),
                    contentDescription = "Head",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.matchParentSize()
                )
                if (femaleCharacterState.isFemaleEyesVisible) Image(
                    painter = painterResource(id = R.drawable.face_0003),
                    contentDescription = "Eyes",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = (-5).dp)
                        .scale(0.35f)
                )
                if (femaleCharacterState.isFemaleEyebrowVisible) Image(
                    painter = painterResource(id = R.drawable.face_0001),
                    contentDescription = "Eyebrow",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = (-35).dp)
                        .scale(0.4f)
                )
                if (femaleCharacterState.isFemaleMouthVisible) Image(
                    painter = painterResource(id = R.drawable.face_0000),
                    contentDescription = "Mouth",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = 65.dp)
                        .scale(0.15f)
                )
                if (femaleCharacterState.isFemaleNoseVisible) Image(
                    painter = painterResource(id = R.drawable.face_0002),
                    contentDescription = "Nose",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = 25.dp)
                        .scale(0.1f)
                )
            }
            Column(modifier = Modifier.padding(top = 24.dp)) {
                FemaleChecklistItem(label = "Eyebrow", isChecked = femaleCharacterState.isFemaleEyebrowVisible, onCheckedChange = { femaleCharacterState = femaleCharacterState.copy(isFemaleEyebrowVisible = it) })
                FemaleChecklistItem(label = "Eyes", isChecked = femaleCharacterState.isFemaleEyesVisible, onCheckedChange = { femaleCharacterState = femaleCharacterState.copy(isFemaleEyesVisible = it) })
                FemaleChecklistItem(label = "Nose", isChecked = femaleCharacterState.isFemaleNoseVisible, onCheckedChange = { femaleCharacterState = femaleCharacterState.copy(isFemaleNoseVisible = it) })
                FemaleChecklistItem(label = "Mouth", isChecked = femaleCharacterState.isFemaleMouthVisible, onCheckedChange = { femaleCharacterState = femaleCharacterState.copy(isFemaleMouthVisible = it) })
            }
        }
    }
}

@Composable
fun FemaleChecklistItem(label: String, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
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
fun FemaleAvatarScreenPreview() {
    Avatar2Theme {
        Surface(modifier = Modifier.fillMaxSize()) {
            FemaleAvatarScreen()
        }
    }
}