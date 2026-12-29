package com.sayed.samir.dalil.feature_listening.ui

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.media3.session.MediaController
import androidx.navigation.NavController
import com.google.common.util.concurrent.ListenableFuture
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.SuraNameFont
import com.sayed.samir.dalil.core_ui.composables.AudioProgressBar
import com.sayed.samir.dalil.core_ui.composables.BackIcon
import com.sayed.samir.dalil.core_ui.composables.HeightSpacer
import com.sayed.samir.dalil.data.utils.suraList
import com.sayed.samir.dalil.feature.ListenState
import com.sayed.samir.dalil.feature_listening.viewmodel.ListenViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeningScreen(
    navController: NavController, media: ListenableFuture<MediaController>,
    listenVM: ListenViewModel = hiltViewModel()
) {
    val suraNum by listenVM.playedSura.collectAsStateWithLifecycle()
    val startSura by listenVM.suraNum.collectAsStateWithLifecycle()
    val readerName by listenVM.readerName.collectAsStateWithLifecycle()
    val serverLink by listenVM.suraServer.collectAsStateWithLifecycle()
    val playAndResumeStatus by listenVM.playStatus.collectAsState()
    val context = LocalContext.current
    var skipNextColor by remember { mutableStateOf(Color.LightGray) }
    var skipPreviousColor by remember { mutableStateOf(Color.LightGray) }
    var suraServerNum by remember { mutableStateOf("") }
    var playStatus by remember { mutableStateOf(true) }
    var playIcon by remember { mutableStateOf(Icons.Default.Pause) }
    LaunchedEffect(Unit) {
        if (startSura < 115) {
            listenVM.connectPlayer()
            suraServerNum = if (startSura in 10..<100) {
                "0$startSura.mp3"
            } else if (startSura < 10) {
                "00$startSura.mp3"
            } else {
                "$startSura.mp3"
            }
            listenVM.playSurah(
                startSura,serverLink + suraServerNum
            )
        }
    }
    LaunchedEffect(playAndResumeStatus) {
        if (suraNum > 1) skipPreviousColor = Color.DarkGray
        if (suraNum < 114) skipNextColor = Color.DarkGray
    }
    LaunchedEffect(playStatus) {
        playIcon = Icons.Default.Pause
        when (playAndResumeStatus) {
            is ListenState.Start -> {
                listenVM.playSurah(startSura,serverLink + suraServerNum)
                playIcon = Icons.Default.Pause
            }

            is ListenState.Resume -> {
                Log.d("sayed:status", "resume")
                listenVM.resume()
                playStatus = true
                playIcon = Icons.Default.Pause
            }

            is ListenState.Play -> {
                listenVM.resume()
                playIcon = Icons.Default.Pause
            }

            is ListenState.Pause -> {
                Log.d("sayed:status", "pause")
                listenVM.pause()
                playStatus = false
                playIcon = Icons.Default.PlayArrow
            }

            else -> {
                listenVM.resume()
                playIcon = Icons.Default.Pause
            }
        }


    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QuranBackground)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopAppBar(
            modifier = Modifier.statusBarsPadding(),
            colors = TopAppBarDefaults.topAppBarColors(containerColor = QuranBackground),
            title = {},
            navigationIcon = {
                BackIcon(Icons.AutoMirrored.Filled.ArrowBack) {
                    navController.popBackStack()
                }
            }
        )
        Icon(
            imageVector = Icons.Default.Headphones,
            tint = QuranSecondary,
            modifier = Modifier.size(50.dp),
            contentDescription = "backToHome"
        )
        HeightSpacer(90)
        Box(
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Text(
                    text = "الشيخ",
                    fontSize = 20.sp,
                    color = Color.Black,
                    fontFamily = FontFamily(Font(MainFont))
                )

                Text(
                    text = readerName,
                    fontSize = 18.sp,
                    color = Color.Black,
                    fontFamily = FontFamily(Font(MainFont))
                )

                HeightSpacer(10)
                Text(
                    text = suraList[suraNum]!!,
                    fontSize = 25.sp,
                    color = Color.Black,
                    fontFamily = FontFamily(Font(SuraNameFont))
                )
                HeightSpacer(40)
                media.get()?.let{ player ->
                    AudioProgressBar(player)
                }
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
                                if (suraNum > 1) {
                                    listenVM.skipPrevious(suraNum)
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
                                        listenVM.resume()
                                        playIcon = Icons.Default.Pause
                                        playStatus = true
                                    } else {
                                        listenVM.pause()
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
                                if (suraNum < 114) {
                                    listenVM.skipNext(suraNum)
                                }
                            },
                        contentDescription = "backToHome"
                    )

                }
            }
        }
        HeightSpacer(15)
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 5.dp, vertical = 8.dp)
            ) {
                val first = if (suraNum != 115) suraNum else 114
                val list = mutableListOf(
                    suraNum
                )
                if (suraNum + 1 <= 114)
                    list.add(suraNum + 1)
                if (suraNum + 2 <= 114)
                    list.add(suraNum + 2)
                if (suraNum + 3 <= 114)
                    list.add(suraNum + 3)
                if (suraNum + 4 <= 114)
                    list.add(suraNum + 4)

                items(
                    list
                ) { index ->
                    Log.d("sayed_first", first.toString())
                    SuraName(suraList[index]!!, index, first)
                }
            }
        }
    }
}

@Composable
fun SuraName(name: String, index: Int, first: Int) {
    var color by remember { mutableStateOf(Color.Black) }
    var cardColor by remember {
        mutableStateOf(
            Brush.horizontalGradient(
                colors = listOf(
                    QuranBackground,
                    QuranSecondary,
                    QuranSecondary
                )
            )
        )
    }

    if (index != first) {
        cardColor = Brush.horizontalGradient(listOf<Color>(Color.Gray, Color.Gray))
    }
    Card(
        colors = CardDefaults.cardColors(Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .height(45.dp)
            .padding(top = 8.dp),

        ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(cardColor),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "سورة $name",
                fontSize = 16.sp,
                color = color,
                modifier = Modifier.padding(end = 5.dp),
                fontFamily = FontFamily(Font(SuraNameFont))
            )
        }
    }
}

@Preview
@Composable
fun PreviewListeningScreen() {
}