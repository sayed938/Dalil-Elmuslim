package com.sayed.samir.dalil.feature_moshaf.ui

import android.util.Log
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranGold
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.QuranSurface
import com.sayed.samir.dalil.core_ui.QuranText
import com.sayed.samir.dalil.core_ui.composables.BackIcon
import com.sayed.samir.dalil.core_ui.composables.DialogError
import com.sayed.samir.dalil.core_ui.composables.DialogLoader
import com.sayed.samir.dalil.data.utils.suraList
import com.sayed.samir.dalil.domain.local.model.SuraLocalData
import com.sayed.samir.dalil.domain.remote.models.Ayahs
import com.sayed.samir.dalil.feature_moshaf.viewmodel.SuraReadingViewModel
import com.sayed.samir.dalil.feature_moshaf.viewmodel.states.SuraState
import kotlin.text.replace

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuraReadingScreen(
    navController: NavController,
    suraViewModel: SuraReadingViewModel = hiltViewModel()
) {
    val suraState by suraViewModel.suraState.collectAsStateWithLifecycle()
    val pagesCount by suraViewModel.pagesCount.collectAsStateWithLifecycle()
    val initialPage by suraViewModel.initialPage.collectAsStateWithLifecycle()
    val suraName by suraViewModel.suraName.collectAsStateWithLifecycle()
    val juzName by suraViewModel.juzName.collectAsStateWithLifecycle()
    val hizb by suraViewModel.hizb.collectAsStateWithLifecycle()
    val loadMsg by suraViewModel.loadMsg.collectAsStateWithLifecycle()
    val pageNumber by suraViewModel.pageNumber.collectAsStateWithLifecycle()
    val progressNumber by suraViewModel.progressNum.collectAsStateWithLifecycle()
    val loadFlag by suraViewModel.loadFlag.collectAsStateWithLifecycle()
    val errorFlag by suraViewModel.errorFlag.collectAsStateWithLifecycle()
    val suraNum by suraViewModel.suraNumber.collectAsStateWithLifecycle()
    LaunchedEffect(suraState) {
        when (suraState) {
            is SuraState.Loading -> {
                suraViewModel.updateLoadFlag(true)
                suraViewModel.updateLoadMsg((suraState as SuraState.Loading).loadData)
            }

            is SuraState.Success -> {
                suraViewModel.updateSuraData((suraState as SuraState.Success).suraData)
                suraViewModel.updateLoadFlag(false)
            }

            is SuraState.Failure -> {
                suraViewModel.updateLoadMsg((suraState as SuraState.Failure).suraError)
                suraViewModel.updateLoadFlag(false)
                suraViewModel.updateErrorFlag(true)
                Log.d("sayed_error", (suraState as SuraState.Failure).suraError)
            }

            else -> {

            }
        }
    }
    val pagerState = rememberPagerState(pageCount = { pagesCount }, initialPage = initialPage)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground)
            .padding(5.dp)
            .navigationBarsPadding()
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = QuranBackground),
            title = {
            },
            navigationIcon = {
                BackIcon(Icons.AutoMirrored.Filled.ArrowBack) {
                    navController.popBackStack()
                }
            })

        androidx.compose.animation.AnimatedVisibility(
            visible = loadFlag,
            enter = fadeIn(),
            exit = fadeOut(animationSpec = tween(100))
        ) {
            Box() {
                DialogLoader(loadMsg, progressNumber) { }
            }
        }
        androidx.compose.animation.AnimatedVisibility(
            visible = errorFlag,
            enter = fadeIn(),
            exit = fadeOut(animationSpec = tween(100))
        ) {
            Box() {
                DialogError(loadMsg) {
                }
            }
        }
        QuranPager(suraViewModel.suraText.value, suraNum)
    }
}

@Composable
fun QuranPager(
    ayat: List<SuraLocalData>, selectedSuraNum: Int
) {
    // تقسيم الآيات حسب رقم الصفحة
    val pages = remember(ayat) {
        ayat.groupBy { it.pageNumber }
            .toSortedMap()
            .values
            .toList()
    }

    val pagerState = rememberPagerState(
        pageCount = { pages.size }
    )
    LaunchedEffect(selectedSuraNum, pages) {

        val targetIndex = pages.indexOfFirst { page ->
            page.any { ayah ->
                ayah.suraNumber == selectedSuraNum
            }
        }

        if (targetIndex >= 0) {
            pagerState.scrollToPage(targetIndex)
        }
    }
    HorizontalPager(
        state = pagerState, modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(
                QuranBackground
            )
            .padding(vertical = 10.dp, horizontal = 5.dp), reverseLayout = true,

        key = { index ->
            pages[index].first().pageNumber
        }
    ) { page ->
        val currentPage = pages[page]
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(QuranSurface)
                .border(
                    width = 1.dp,
                    color = QuranGold.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "حزب ${currentPage.first().hizbQuarter}",
                    fontSize = 18.sp,
                    color = Color.Black,
                    fontFamily = FontFamily(
                        Font(MainFont)
                    )
                )
                Text(
                    text = currentPage.first().suraName,
                    fontSize = 20.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(
                        Font(MainFont)
                    )
                )
                Text(
                    text = "الجزء ${currentPage.first().juza}",
                    fontSize = 18.sp,
                    color = Color.Black,
                    fontFamily = FontFamily(
                        Font(MainFont)
                    )
                )
            }
            Text(
                text = buildAnnotatedString {
                    currentPage.forEach { ayah ->
                        var txt = ayah.ayah
                        if (ayah.numberOfAyahs == ayah.ayahNumber) {
                            txt = ayah.ayah.replace(
                                "\n",
                                ""
                            ).replace("\r", "").trim()
                        }
                        append(txt)
                        append(" ")
                        append("﴿${ayah.ayahNumber}﴾")
                        if (ayah.numberOfAyahs == ayah.ayahNumber && ayah.suraNumber != 114 && ayah.pageNumber == ayat[ayah.suraId + 1].pageNumber) {
                            append("\nـــــــــــــــــــــ\n")
                            append("**** سورة " + suraList[ayah.suraNumber + 1] + " ****" + "\n")
                            append("ـــــــــــــــــــــ\n")
                        }
                        append(" ")

                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                fontFamily = FontFamily(Font(MainFont)),
                fontSize = 25.sp,
                lineHeight = 48.sp,
                color = QuranText,
                style = TextStyle(
                    textDirection = TextDirection.Rtl,
                    textAlign = TextAlign.Center
                ),
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = currentPage.first().pageNumber.toString(),
                modifier = Modifier
                    .fillMaxWidth(),
                fontFamily = FontFamily(Font(MainFont)),
                fontSize = 20.sp,
                color = QuranText,
                textAlign = TextAlign.Center
            )
        }

    }
    /*   HorizontalPager(
           state = pagerState,
           modifier = Modifier
               .fillMaxSize()
               .background(QuranBackground),
           reverseLayout = true,
           key = { index -> pages[index].first().pageNumber }
       ) { pageIndex ->

           val currentPage = pages[pageIndex]

           Column(
               modifier = Modifier
                   .fillMaxSize()
                   .padding(horizontal = 20.dp, vertical = 24.dp),
               horizontalAlignment = Alignment.CenterHorizontally,
               verticalArrangement = Arrangement.SpaceBetween
           ) {

               // رقم الصفحة
               Text(
                   text = "صفحة ${currentPage.first().pageNumber}",
                   color = QuranSecondary,
                   fontSize = 16.sp
               )

               // نص الآيات
               Text(
                   text = buildAnnotatedString {
                       currentPage.forEach { ayah ->
                           append(ayah.ayah)
                           append(" ")

                           append("۞")
                           append(" ")
                       }
                   },
                   modifier = Modifier
                       .fillMaxWidth()
                       ,
                   fontFamily = FontFamily(Font(MainFont)),
                   fontSize = 24.sp,
                   lineHeight = 45.sp,
                   color = QuranText,
                   textAlign = TextAlign.Justify
               )

               // رقم الجزء
               Text(
                   text = "الجزء ${currentPage.first().juza}",
                   color = QuranSecondary,
                   fontSize = 14.sp
               )
           }
       }*/
}
