package com.sayed.samir.dalil.feature_hadith.ui

import android.util.Log
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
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
import com.sayed.samir.dalil.core.route.AppRoutes
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranPrimary
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.composables.BackIcon
import com.sayed.samir.dalil.feature_hadith.viewmodel.HadithViewModel
import com.sayed.samir.dalil.feature_hadith.viewmodel.state.BooksState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HadithChapterScreen(
    navController: NavController,
    chapterViewModel: HadithViewModel = hiltViewModel()
) {
    val chapterState by chapterViewModel.hadithBooksState.collectAsState()
    var chapterTypeSearch by remember { mutableStateOf("") }
    var chaptersVisible by remember { mutableStateOf(false) }
    when (chapterState) {
        is BooksState.Loading -> {
            chaptersVisible = false
        }

        is BooksState.Success -> {
            chapterViewModel.setBooksData((chapterState as BooksState.Success).books.chapters)
            chaptersVisible = true
        }

        is BooksState.Failed -> {
            Log.d("sayed_chapter", (chapterState as BooksState.Failed).error)
            chaptersVisible = true
        }

        else -> {}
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
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 5.dp, vertical = 8.dp),
                    value = chapterTypeSearch,
                    onValueChange = { chapterTypeSearch = it },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "search"
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = QuranSecondary,
                        focusedBorderColor = QuranPrimary,
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Gray
                    ),
                    textStyle = TextStyle(
                        fontFamily = FontFamily(Font(MainFont)),
                        textAlign = TextAlign.End,
                        fontSize = 15.sp,
                    ),
                    placeholder = {
                        Text(
                            "بحث عن الكتاب مثل الصَّلَاةِاو الْكُسُوفِ",
                            color = Color.LightGray,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.End
                        )
                    }
                )
            },
            modifier = Modifier
                .fillMaxWidth(),
            navigationIcon = {
                BackIcon(
                    Icons.Default.ArrowBack
                ) {
                    navController.popBackStack()
                }
            },
        )
        androidx.compose.animation.AnimatedVisibility(
            visible = !chaptersVisible,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut()
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier
                    .weight(1f)
                    .background(QuranBackground)
            ) {
                items(40) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                            .padding(horizontal = 3.dp, vertical = 3.dp)
                            .clip(RoundedCornerShape(15.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(15.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center, modifier = Modifier
                                .weight(1f)
                                .padding(3.dp)
                        ) {
                            ShimmerItem(
                                modifier = Modifier.fillMaxSize(),
                                shape = RoundedCornerShape(15.dp)
                            )
                        }
                    }
                }
            }
        }
        androidx.compose.animation.AnimatedVisibility(
            visible = chaptersVisible,
            enter = fadeIn(tween(1000)) + expandVertically(tween { 1000F }),
            exit = fadeOut()
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier
                    .weight(1f)
                    .background(QuranBackground)
            ) {
                items(chapterViewModel.updateList(chapterTypeSearch)) {
                    HadithChapterCustom(it.chapterArabic) {
                        navController.navigate(AppRoutes.HadithDetailsScreen.route + "/${it.chapterArabic}/${it.chapterNumber}/${it.bookSlug}")
                    }
                }
            }
        }

    }
}

@Composable
fun HadithChapterCustom(chapterName: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .padding(horizontal = 3.dp, vertical = 3.dp)
            .clip(RoundedCornerShape(15.dp))
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(9.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(15.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center, modifier = Modifier
                .weight(1f)
                .padding(3.dp)
        ) {
            Text(
                text = chapterName,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                textAlign = TextAlign.Center,
                fontFamily = FontFamily(
                    Font((MainFont))
                ), fontSize = 16.sp,
                color = Color.Black, fontWeight = FontWeight.SemiBold, maxLines = 2
            )
        }
    }
}

@Composable
fun ShimmerItem(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(8.dp)
) {
    val brush = rememberShimmerBrush()

    Box(
        modifier = modifier
            .background(
                brush = brush,
                shape = shape
            )
    )
}

@Composable
fun rememberShimmerBrush(): Brush {
    val transition = rememberInfiniteTransition(label = "shimmer")

    val translateAnim by transition.animateFloat(
        initialValue = -300f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1200,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_animation"
    )

    return Brush.linearGradient(
        colors = listOf(
            Color(0xFFE0E0E0),
            Color(0xFFF5F5F5),
            Color(0xFFE0E0E0)
        ),
        start = Offset(translateAnim, 0f),
        end = Offset(translateAnim + 300f, 300f)
    )
}

@Composable
@Preview
fun PreviewHadithChapter() {
    HadithChapterScreen(rememberNavController())
}