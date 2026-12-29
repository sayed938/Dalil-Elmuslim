package com.sayed.samir.dalil.feature_hadith.ui

import android.util.Log
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.composables.BackIcon
import com.sayed.samir.dalil.feature_hadith.ui.composables.HadithItem
import com.sayed.samir.dalil.feature_hadith.viewmodel.HadithDetailsViewModel
import com.sayed.samir.dalil.feature_hadith.viewmodel.state.HadithDetailsState
import io.github.zainkhalid91.loaders.CometSpinner
import kotlinx.coroutines.flow.distinctUntilChanged

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HadithDetailsScreen(
    navController: NavController,
    detailsViewModel: HadithDetailsViewModel = hiltViewModel()
) {
    val hadithDetailsState by detailsViewModel.hadithDetails.collectAsState()
    val chapterName by detailsViewModel.chapterName.collectAsState()
    val pagesNumber by detailsViewModel.pagesNumber.collectAsState()
    val hadithData by detailsViewModel.hadithDetailsData.collectAsState()
    val pagerState = rememberPagerState(
        pageCount = { pagesNumber }
    )
    var loaderVisible by remember { mutableStateOf(false) }
    LaunchedEffect(hadithDetailsState) {
        when (hadithDetailsState) {
            is HadithDetailsState.Loading -> {
                loaderVisible = true
            }

            is HadithDetailsState.Success -> {
                detailsViewModel.setHadithData((hadithDetailsState as HadithDetailsState.Success).details.hadiths)
                loaderVisible = false

            }

            is HadithDetailsState.Failed -> {
                Log.d("sayed_hadith", (hadithDetailsState as HadithDetailsState.Failed).error)
                loaderVisible = false
            }

            else -> {

            }
        }

    }
    LaunchedEffect(pagerState) {
        snapshotFlow {
            pagerState.settledPage
        }
            .distinctUntilChanged()
            .collect { page ->

                if (page > 0) {
                    loaderVisible = true
                    detailsViewModel.getHadithByPage(page + 1)
                }
            }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
            title = {
                Text(
                    text = chapterName,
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
        Box(contentAlignment = Alignment.Center) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .background(
                        QuranBackground
                    )
                    .padding(vertical = 10.dp, horizontal = 5.dp),
                reverseLayout = true, key = { index -> index }
            ) { page ->
                val currentHadithPage = hadithData.getOrNull(page)
                if (currentHadithPage != null) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(1),
                        modifier = Modifier.background(QuranBackground)
                    ) {
                        items(hadithData[page].data) {
                            HadithItem(
                                QuranSecondary,
                                if (it.status.equals("Sahih")) true else false,
                                "${it.hadithNumber}. ${it.headingArabic}",
                                it.hadithArabic
                            )
                        }
                    }
                }
                androidx.compose.animation.AnimatedVisibility(
                    visible = loaderVisible,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){

                        CometSpinner(color = QuranSecondary, size = 64.dp)
                    }
                }
            }

        }
    }
}

@Preview
@Composable
fun PreviewHadithItem() {
    HadithDetailsScreen(rememberNavController())
}