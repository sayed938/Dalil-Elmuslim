package com.sayed.samir.dalil.feature_hadith.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.sayed.samir.dalil.core.route.AppRoutes
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranGold
import com.sayed.samir.dalil.core_ui.composables.BackIcon
import com.sayed.samir.dalil.data.utils.HadithBooksData
import com.sayed.samir.dalil.data.utils.hadithBooksData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HadithBooksScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground)
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
            title = {
                Text(
                    text = "الأَحــَادِيث",
                    fontFamily = FontFamily(Font(MainFont)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp),
                    textAlign = TextAlign.Center, fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

            },
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Transparent),
            navigationIcon = {
                BackIcon(
                    Icons.Default.ArrowBack
                ) {
                    navController.popBackStack()
                }

            })
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier.background(QuranBackground)
        ) {
            items(hadithBooksData) {
                HadithBookCustom(it.bookName, it.writerName) {
                    navController.navigate(AppRoutes.HadithChaptersScreen.route + "/${it.id}")
                }
            }
        }
    }
}

@Composable
fun HadithBookCustom(bookName: String, writerName: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 6.dp, vertical = 4.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(9.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center, modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = bookName,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontFamily = FontFamily(
                    Font((MainFont))
                ), fontSize = 19.sp,
                color = Color.Black, fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "($writerName)",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontFamily = FontFamily(
                    Font((MainFont))
                ), fontSize = 15.sp,
                color = QuranGold
            )
        }
    }
}

@Composable
@Preview
fun PreviewHadithBook() {
    HadithBooksScreen(rememberNavController())
}