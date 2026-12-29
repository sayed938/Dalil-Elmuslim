package com.sayed.samir.dalil.feature_home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranBook
import com.sayed.samir.dalil.core_ui.QuranGold
import com.sayed.samir.dalil.core_ui.QuranPrimary
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.composables.HeightSpacer

@Composable
fun MainCard(
    cardText: String,vector: Int,
    modifier: Modifier, onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(15.dp),
        modifier = modifier.background(shape = RoundedCornerShape(15.dp), color = Color.Transparent).clip(
            RoundedCornerShape(15.dp)).clip(RoundedCornerShape(15.dp)).clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ), elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = cardText,
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(MainFont)),
                color = QuranGold, fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth().padding(5.dp)
            )
            HeightSpacer(5)
            Icon(
                painter = painterResource(vector) ,
                contentDescription = "",
                modifier = Modifier.size(80.dp), tint = Color.Unspecified
            )
        }
    }

}

@Composable
@Preview
fun PreviewMainCard() {
    MainCard("المحصف", QuranBook,Modifier) {}
}