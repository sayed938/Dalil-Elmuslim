package com.sayed.samir.dalil.feature_home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.RememberMe
import androidx.compose.material.icons.filled.ScreenRotationAlt
import androidx.compose.material.icons.filled.Speaker
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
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
import com.sayed.samir.dalil.core_ui.Hadith
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranBook
import com.sayed.samir.dalil.core_ui.QuranListen
import com.sayed.samir.dalil.core_ui.QuranPrimary
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.Stories
import com.sayed.samir.dalil.core_ui.Tasbih
import com.sayed.samir.dalil.core_ui.Tazkir
import com.sayed.samir.dalil.core_ui.composables.HeightSpacer
import com.sayed.samir.dalil.feature_home.components.MainCard

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground)
            .padding(8.dp)
            .navigationBarsPadding(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = RoundedCornerShape(15.dp),
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(horizontal = 10.dp, vertical = 25.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(
                            QuranPrimary, QuranSecondary
                        )
                    ), shape = RoundedCornerShape(15.dp)
                ), colors = CardDefaults.cardColors(
                containerColor = Color.Transparent
            )
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "صباحا",
                        fontSize = 18.sp,
                        fontFamily = FontFamily(Font(MainFont)),
                        color = QuranBackground,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "11:15:51",
                        fontSize = 25.sp,
                        fontFamily = FontFamily(Font(MainFont)),
                        color = QuranBackground,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center
                    )
                }

                HeightSpacer(5)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row {
                        Text(
                            text = "مساءا",
                            fontSize = 20.sp,
                            fontFamily = FontFamily(Font(MainFont)),
                            color = QuranBackground,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "12:55",
                            fontSize = 20.sp,
                            fontFamily = FontFamily(Font(MainFont)),
                            color = QuranBackground,
                            textAlign = TextAlign.Center
                        )
                    }

                    Text(
                        text = "صلاة الظهر",
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(MainFont)),
                        color = QuranBackground,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MainCard(
                "المصحف", QuranBook, Modifier
                    .weight(1f)
                    .height(155.dp)
            ) {
                navController.navigate(AppRoutes.MoshafListScreen.route)

            }
            MainCard(
                "الاستماع", QuranListen, Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {
                navController.navigate(AppRoutes.ListeningSuraListScreen.route)
            }
        }
        HeightSpacer(10)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MainCard(
                "الحديث", Hadith, Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {
                navController.navigate(AppRoutes.HadithBooksScreen.route)
            }
            MainCard(
                "الاذكار", Tasbih, Modifier
                    .weight(1f)
                    .height(155.dp)
            ) {
                navController.navigate(AppRoutes.AzkarMainScreen.route)
            }
        }
        HeightSpacer(10)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MainCard(
                "التذكير", Tazkir, Modifier
                    .weight(1f)
                    .height(155.dp)
            ) {

            }
            MainCard(
                "القصص", Stories, Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {

            }
        }

    }

}

@Composable
@Preview
fun PreviewHome() {
    HomeScreen(rememberNavController())
}