package com.sayed.samir.dalil.azkar_feature.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.sayed.samir.dalil.azkar_feature.components.ZekrCustom
import com.sayed.samir.dalil.azkar_feature.viewmodel.ZekrViewModel
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.composables.BackIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AzkarDetailsScreen(navController: NavController, zekrViewmodel: ZekrViewModel = hiltViewModel()) {
    val azkarList by zekrViewmodel.zekrDetails.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground)
            .padding(3.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopAppBar(
            modifier = Modifier.statusBarsPadding(),
            colors = TopAppBarDefaults.topAppBarColors(containerColor = QuranBackground),
            title = {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                       zekrViewmodel.zekrName.value,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center, fontFamily = FontFamily(Font(MainFont))
                    )
                }

            }, navigationIcon = {
                BackIcon(Icons.AutoMirrored.Filled.ArrowBack) {
                    navController.popBackStack()
                }
            })
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier
                .weight(1f), contentPadding = PaddingValues(horizontal = 3.dp, vertical = 3.dp)
        ) {
            items(azkarList.size) {
                ZekrCustom(
                    azkarList[it].title,
                    azkarList[it].text,
                    it + 1,
                    azkarList[it].repeatCount
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewDetails() {
    AzkarDetailsScreen(rememberNavController())
}