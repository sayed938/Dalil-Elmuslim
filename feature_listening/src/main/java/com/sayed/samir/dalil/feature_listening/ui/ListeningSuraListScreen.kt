package com.sayed.samir.dalil.feature_listening.ui

import android.net.Uri
import android.util.Log
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.media3.session.MediaController
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.google.common.util.concurrent.ListenableFuture
import com.sayed.samir.dalil.core.route.AppRoutes
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranGold
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.QuranSurface
import com.sayed.samir.dalil.core_ui.SuraNameFont
import com.sayed.samir.dalil.core_ui.composables.AudioProgressBar
import com.sayed.samir.dalil.core_ui.composables.BackIcon
import com.sayed.samir.dalil.core_ui.composables.DialogError
import com.sayed.samir.dalil.core_ui.composables.DialogLoader
import com.sayed.samir.dalil.core_ui.composables.HeightSpacer
import com.sayed.samir.dalil.core_ui.composables.SuraNameList
import com.sayed.samir.dalil.data.utils.suraList
import com.sayed.samir.dalil.feature.ListenState
import com.sayed.samir.dalil.feature_listening.viewmodel.SuraViewModel
import com.sayed.samir.dalil.feature_listening.viewmodel.state.ReaderState
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeningSuraListScreen(
    navController: NavController, media: ListenableFuture<MediaController>,
    suraViewModel: SuraViewModel = hiltViewModel()
) {
    var playStatus by remember { mutableStateOf(true) }

    val readerState by suraViewModel.readerState.collectAsState()
    val suraPlayed by suraViewModel.suraPlayed.collectAsState()
    val readerPlayed by suraViewModel.readerPlayed.collectAsState()
    val suraNumber by suraViewModel.suraNum.collectAsState()
    val context = LocalContext.current
    var loadingReaderVisible by remember { mutableStateOf(false) }
    var loadingReaderFailVisible by remember { mutableStateOf(false) }
    var playIcon by remember { mutableStateOf(Icons.Default.Pause) }
    var readerVisible by remember { mutableStateOf(false) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        suraViewModel.connectPlayer()
    }
    val playAndResumeStatus by suraViewModel.playStatus.collectAsState()
    LaunchedEffect(playAndResumeStatus) {
        playIcon = Icons.Default.Pause
        when (playAndResumeStatus) {
            is ListenState.Resume -> {
                Log.d("sayed:status", "resume")
                suraViewModel.resume()
                playStatus = true
                playIcon = Icons.Default.Pause
            }

            is ListenState.Play -> {
                Log.d("sayed:status", "play")
                suraViewModel.resume()
            }

            is ListenState.Pause -> {
                Log.d("sayed:status", "pause")
                suraViewModel.pause()
                playStatus = false
                playIcon = Icons.Default.PlayArrow
            }

            else -> {
                Log.d("sayed:status", playAndResumeStatus.toString())

                suraViewModel.resume()
                playIcon = Icons.Default.Pause
            }
        }
    }
    when (readerState) {
        ReaderState.Loading -> {
            loadingReaderVisible = true
        }

        is ReaderState.Success -> {
            suraViewModel.insertReaders((readerState as ReaderState.Success).reader)
            loadingReaderVisible = false
            loadingReaderFailVisible = false
        }

        is ReaderState.OnFailure -> {
            loadingReaderVisible = false
            loadingReaderFailVisible = true
        }

        else -> {

        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground)
            .padding(8.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = QuranBackground),
            title = {
                TextField(
                    value = suraViewModel.suraSearchQuery.value,
                    onValueChange = {
                        suraViewModel.updateSuraQuerySearch(it)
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
                        if (suraViewModel.suraSearchQuery.value.isNotEmpty()) {
                            IconButton(
                                onClick = {
                                    suraViewModel.updateSuraQuerySearch("")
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
        androidx.compose.animation.AnimatedVisibility(
            visible = loadingReaderFailVisible,
            enter = fadeIn(),
            exit = fadeOut(animationSpec = tween(100))
        ) {
            DialogError("مشكلة في الاتصال") {
                suraViewModel.getAllReaders()
            }
        }
        androidx.compose.animation.AnimatedVisibility(
            visible = loadingReaderVisible,
            enter = fadeIn(),
            exit = fadeOut(animationSpec = tween(100))
        ) {
            DialogLoader("", 0) {

            }
        }
        androidx.compose.animation.AnimatedVisibility(
            visible = readerVisible,
            enter = fadeIn(),
            exit = fadeOut(animationSpec = tween(100))
        ) {
            Dialog(
                onDismissRequest = { readerVisible = false }
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp, vertical = 30.dp),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            IconButton(
                                onClick = { readerVisible = false },
                                colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                BackIcon(Icons.AutoMirrored.Filled.ArrowBack) {

                                }
                            }
                            Text(
                                text = "اختر القارئ",
                                fontSize = 18.sp, fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center
                            )
                        }
                        HeightSpacer(5)
                        OutlinedTextField(
                            value = suraViewModel.readerSearchQuery.value,
                            onValueChange = {
                                suraViewModel.updateReaderQuerySearch(it)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .wrapContentHeight()
                                .padding(start = 5.dp),

                            placeholder = {
                                Text(
                                    text = "ابحث عن القارئ",
                                    modifier = Modifier.fillMaxWidth(),
                                    fontSize = 16.sp,
                                    color = Color.Gray,
                                    textAlign = TextAlign.Right,
                                    fontFamily = FontFamily(Font(MainFont)),
                                    maxLines = 1
                                )
                            },

                            leadingIcon = {
                                if (suraViewModel.readerSearchQuery.value.isNotEmpty()) {
                                    IconButton(
                                        onClick = {
                                            suraViewModel.updateReaderQuerySearch("")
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

                        HeightSpacer(5)

                        LazyColumn(
                            modifier = Modifier.fillMaxWidth(),
                            contentPadding = PaddingValues(horizontal = 5.dp, vertical = 8.dp)
                        ) {
                            items(suraViewModel.updateReadersList().size) { index ->
                                ReaderNameList(
                                    suraViewModel.updateReadersList()[index].name,
                                    index
                                ) {
                                    val encodedReaderName =
                                        Uri.encode(suraViewModel.updateReadersList()[index].name)
                                    val encodedBaseUrl =
                                        Uri.encode(suraViewModel.updateReadersList()[index].moshaf[0].server)

                                    navController.navigate(AppRoutes.ListeningScreen.route + "/${suraNumber}/${encodedReaderName}/${encodedBaseUrl}")
                                }
                            }
                        }
                    }
                }
            }
        }
        Box(contentAlignment = Alignment.BottomCenter) {
            val padd = if (playAndResumeStatus == ListenState.Resume) 8 else 8
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(
                    start = 5.dp,
                    end = 5.dp,
                    top = 8.dp,
                    bottom = padd.dp
                )
            ) {
                items(suraViewModel.updateSuraList().size) { value ->
                    SuraNameList(
                        suraViewModel.updateSuraList()[value],
                        suraList.filterValues { it == suraViewModel.updateSuraList()[value] }.keys.firstOrNull()!!
                    ) {
                        suraViewModel.updateSuraNum(suraList.filterValues { it == suraViewModel.updateSuraList()[value] }.keys.firstOrNull()!!)
                        readerVisible = true
                    }
                }
            }
            androidx.compose.animation.AnimatedVisibility(
                visible = playAndResumeStatus == ListenState.Resume || playAndResumeStatus == ListenState.Pause || playAndResumeStatus == ListenState.Play,
                enter = fadeIn(),
                exit = fadeOut(animationSpec = tween(100))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(bottom = 25.dp, start = 10.dp, end = 10.dp)
                        .offset {
                            IntOffset(
                                offsetX.roundToInt(),
                                offsetY.roundToInt()
                            )
                        }
                        .pointerInput(Unit) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()

                                offsetX += dragAmount.x
                                offsetY += dragAmount.y
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = QuranGold),
                        shape = RoundedCornerShape(15.dp)
                    ) {
                        Column() {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = readerPlayed,
                                    fontSize = 18.sp,
                                    color = QuranSecondary
                                )

                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = suraList[suraPlayed]!!,
                                    fontSize = 18.sp,
                                    color = QuranSecondary, fontFamily = FontFamily(Font(MainFont))
                                )

                            }
                            HeightSpacer(2)
                            media.get()?.let { player ->
                                AudioProgressBar(player)
                            }
                            HeightSpacer(2)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {

                                Icon(
                                    imageVector = Icons.Default.SkipPrevious,
                                    tint = Color.Gray,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clickable {
                                            if (suraPlayed > 1) {
                                                suraViewModel.skipPrevious()
                                            }
                                        },
                                    contentDescription = "backToHome"
                                )

                                Card(
                                    shape = CircleShape,
                                    modifier = Modifier.clip(CircleShape),
                                    colors = CardDefaults.cardColors(containerColor = QuranSecondary)

                                ) {
                                    Icon(
                                        imageVector = playIcon,
                                        tint = QuranBackground,
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clickable {
                                                if (!playStatus) {
                                                    suraViewModel.resume()
                                                    playIcon = Icons.Default.Pause
                                                    playStatus = true
                                                } else {
                                                    suraViewModel.pause()
                                                    playIcon = Icons.Default.PlayArrow
                                                    playStatus = false
                                                }

                                            },
                                        contentDescription = "backToHome"
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.SkipNext,
                                    tint = Color.Gray,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clickable {
                                            if (suraPlayed < 114) {
                                                suraViewModel.skipNext()
                                            }
                                        },
                                    contentDescription = "backToHome"
                                )

                            }
                        }
                    }

                }
            }
            Spacer(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(2.dp)
                    .padding(vertical = 3.dp)
                    .background(Color.White)
            )
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 60.dp, vertical = 15.dp)
                    .background(shape = RoundedCornerShape(15.dp), color = QuranGold)
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalArrangement = Arrangement.Center
                ) {
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxSize(), colors = CardDefaults.cardColors(Color.Transparent)

                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "القراءات",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }
                    }

                    item {
                        Card(
                            modifier = Modifier.fillMaxSize(), colors = CardDefaults.cardColors(Color.Transparent)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    text = "عشوائي",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }
                    }

                }
            }
        }
    }
}


@Composable
fun ReaderNameList(name: String, index: Int, onClick: () -> Unit) {
    var color by remember { mutableStateOf(Color.Black) }
    var cardColor by remember {
        mutableStateOf(
            Brush.horizontalGradient(
                colors = listOf(
                    QuranGold,
                    QuranGold,
                    QuranGold
                )
            )
        )
    }

    Card(
        colors = CardDefaults.cardColors(Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .padding(top = 8.dp)
            .clickable { onClick() },

        ) {
        Row(
            modifier = Modifier.background(cardColor),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                modifier = Modifier
                    .fillMaxSize(), horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "القارئ/${name}",
                    fontSize = 17.sp,
                    color = color,
                    modifier = Modifier.padding(end = 5.dp), textAlign = TextAlign.End,
                    fontFamily = FontFamily(Font(SuraNameFont))
                )
                Text(
                    text = "${index + 1}",
                    fontSize = 18.sp,
                    color = color,
                    modifier = Modifier
                        .padding(5.dp),
                    fontFamily = FontFamily(Font(SuraNameFont))
                )
            }
        }

    }
}

@Preview
@Composable
fun PreviewSuraList() {
    ListeningSuraListScreen(
        rememberNavController(),
        listOf<MediaController>() as ListenableFuture<MediaController>
    )
}