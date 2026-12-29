package com.sayed.samir.dalil.core_ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sayed.samir.dalil.core_ui.QuranGold
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.SuraNameFont

@Composable
fun SuraNameList(name: String, index: Int, onClick: () -> Unit) {
    var color by remember { mutableStateOf(Color.Black) }
    var cardColor by remember {
        mutableStateOf(
            Brush.horizontalGradient(
                colors = listOf(
                    QuranGold,
                    QuranSecondary,
                    QuranSecondary
                )
            )
        )
    }

    Card(
        colors = CardDefaults.cardColors(Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .padding( 8.dp)
            .clickable { onClick() }, elevation = CardDefaults.cardElevation(10.dp)

    ) {
        Row(
            modifier = Modifier.background(Color.White),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "﴾${index}﴿",
                fontSize = 18.sp,
                color = color,
                modifier = Modifier
                    .padding(5.dp),
                fontFamily = FontFamily(Font(SuraNameFont))
            )
            Row(
                modifier = Modifier
                    .fillMaxSize(), horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "سورة $name",
                    fontSize = 22.sp,
                    color = QuranSecondary,
                    modifier = Modifier.padding(end = 5.dp), textAlign = TextAlign.End,
                    fontFamily = FontFamily(Font(SuraNameFont))
                )
            }
        }

    }
}