package com.sayed.samir.dalil.azkar_feature.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.sayed.samir.dalil.azkar_feature.viewmodel.ZekrViewModel
import com.sayed.samir.dalil.core.route.AppRoutes
import com.sayed.samir.dalil.core_ui.EnterHome
import com.sayed.samir.dalil.core_ui.ExitHome
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.Morning
import com.sayed.samir.dalil.core_ui.Night
import com.sayed.samir.dalil.core_ui.Pray
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranBook
import com.sayed.samir.dalil.core_ui.QuranGold
import com.sayed.samir.dalil.core_ui.QuranListen
import com.sayed.samir.dalil.core_ui.QuranPrimary
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.Sleep
import com.sayed.samir.dalil.core_ui.WakeUp
import com.sayed.samir.dalil.core_ui.composables.BackIcon
import com.sayed.samir.dalil.core_ui.composables.HeightSpacer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AzkarMainScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TopAppBar(
            modifier = Modifier.statusBarsPadding(),
            colors = TopAppBarDefaults.topAppBarColors(containerColor = QuranBackground),
            title = {
                Text(
                    text = "الأذكـــــار",
                    fontFamily = FontFamily(Font(MainFont)),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center, fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            },
            navigationIcon = {
                BackIcon(Icons.AutoMirrored.Filled.ArrowBack) {
                    navController.popBackStack()
                }
            }
        )
        HeightSpacer(10)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AzkarCard(
                "الصباح", Morning, Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {
                navController.navigate(AppRoutes.AzkarDetailsScreen.route + "/${1}")

            }
            AzkarCard(
                "المساء", Night, Modifier
                    .weight(1f)
                    .height(150.dp)
            ) {
                navController.navigate(AppRoutes.AzkarDetailsScreen.route + "/${2}")
            }
            AzkarCard(
                "بعد الصلاة", Pray, Modifier
                    .weight(1f)
                    .height(135.dp)
            ) {
                navController.navigate(AppRoutes.AzkarDetailsScreen.route + "/${3}")

            }
        }
        HeightSpacer(10)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            AzkarCard(
                "النوم", Sleep, Modifier
                    .weight(1f)
                    .height(150.dp)
            ) {
                navController.navigate(AppRoutes.AzkarDetailsScreen.route + "/${4}")

            }
            AzkarCard(
                "الاستيقاظ", WakeUp, Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {
                navController.navigate(AppRoutes.AzkarDetailsScreen.route + "/${5}")
            }
            AzkarCard(
                "دخول المنزل", EnterHome, Modifier
                    .weight(1f)
                    .height(140.dp)
            ) {
                navController.navigate(AppRoutes.AzkarDetailsScreen.route + "/${6}")

            }
        }
        HeightSpacer(10)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            AzkarCard(
                "الخروج من المنزل", ExitHome, Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {
                navController.navigate(AppRoutes.AzkarDetailsScreen.route + "/${7}")

            }
        }

    }
}

@Composable
fun AzkarCard(name: String, icon: Int, modifier: Modifier, onCLick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(15.dp),
        modifier = modifier.padding(horizontal = 3.dp)
            .background(shape = RoundedCornerShape(15.dp), color = Color.Transparent)
            .clip(
                RoundedCornerShape(15.dp)
            ).clickable { onCLick() }
        ,
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ), elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = "",
                modifier = Modifier.size(50.dp), tint = Color.Unspecified
            )
            HeightSpacer(4)
            Text(
                text = name,
                fontSize = 20.sp, minLines = 1, maxLines = 2,
                fontFamily = FontFamily(Font(MainFont)),
                color = QuranSecondary, fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
@Preview
fun AzkarPreview() {
    AzkarMainScreen(rememberNavController())
}