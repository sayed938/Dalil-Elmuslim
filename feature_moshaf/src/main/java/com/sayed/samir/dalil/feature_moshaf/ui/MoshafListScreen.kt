package com.sayed.samir.dalil.feature_moshaf.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.sayed.samir.dalil.core.route.AppRoutes
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.composables.BackIcon
import com.sayed.samir.dalil.core_ui.composables.SuraNameList
import com.sayed.samir.dalil.data.utils.suraList
import com.sayed.samir.dalil.feature_moshaf.viewmodel.MoshafViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoshafListScreen(
    navController: NavController,
    moshafViewModel: MoshafViewModel = hiltViewModel()
) {
    var suraSearchQuery by remember { mutableStateOf("") }
    val filteredList by moshafViewModel.filteredSuraList
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground)
            .padding(5.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = QuranBackground),
            title = {
                TextField(
                    value = moshafViewModel.suraSearchQuery.value,
                    onValueChange = {
                        moshafViewModel.updateSuraQuerySearch(it)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp),
                    placeholder = {
                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = "ابحث عن سورة",
                            fontSize = 16.sp,
                            color = Color.Gray, textAlign = TextAlign.End,
                            fontFamily = FontFamily(Font(MainFont))
                        )
                    },
                    leadingIcon = {
                        if (moshafViewModel.suraSearchQuery.value.isNotEmpty()) {
                            IconButton(
                                onClick = {
                                    moshafViewModel.updateSuraQuerySearch("")
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "مسح",
                                    tint = Color.Gray
                                )
                            }
                        }
                    },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "بحث",
                            tint = QuranSecondary,
                            modifier = Modifier.size(25.dp)
                        )

                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,

                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,

                        cursorColor = QuranSecondary,

                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )
            },
            navigationIcon = {
                BackIcon(Icons.AutoMirrored.Filled.ArrowBack) {
                    navController.popBackStack()
                }
            })
        LazyVerticalGrid(
            columns = GridCells.Fixed(2), contentPadding = PaddingValues(
                horizontal = 5.dp, vertical = 8.dp
            ), modifier = Modifier.fillMaxSize()
        ) {
            items(
                items = filteredList,
                key = { it.first },
                contentType = { "sura" }) { sura ->
                SuraNameList(
                    sura.second,
                    sura.first
                ) {
                    navController.navigate(AppRoutes.SuraReadingScreen.route + "/${sura.first}")
                }
            }
        }
    }
}

@Composable
@Preview
fun PreviewMoshafListScreen() {
    MoshafListScreen(rememberNavController())
}