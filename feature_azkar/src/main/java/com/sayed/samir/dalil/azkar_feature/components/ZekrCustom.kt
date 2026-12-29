package com.sayed.samir.dalil.azkar_feature.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Minimize
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranGold
import com.sayed.samir.dalil.core_ui.QuranSecondary
import com.sayed.samir.dalil.core_ui.composables.HeightSpacer
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun ZekrCustom(title: String, zekr: String, key: Int, repeatNum: Int) {
    var dhekrRepeater by rememberSaveable { mutableStateOf(0) }
    var doneTextColor by remember { mutableStateOf(Color.Transparent) }
    var doneBoxColor by remember { mutableStateOf(Color.Transparent) }
    var doneCheckColor by remember { mutableStateOf(Color.LightGray) }
    var maximizeClickable by remember { mutableStateOf(true) }
    var doneState by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(dhekrRepeater) {
        if (dhekrRepeater == repeatNum) {
            doneState = true
            doneCheckColor = Color.White
            doneBoxColor = QuranSecondary
            doneTextColor = Color.White
            maximizeClickable = false
        }
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Transparent)
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent), border = BorderStroke(
            1.dp,
            QuranGold
        )
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            androidx.compose.animation.AnimatedVisibility(
                doneState,
                modifier = Modifier.matchParentSize()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Transparent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        tint = Color(0xFFE3EBD8),
                        contentDescription = "", modifier = Modifier.fillMaxSize()
                    )
                }
            }
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 7.dp, end = 5.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(top = 7.dp, start = 5.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Card(
                            shape = CircleShape,
                            modifier = Modifier.wrapContentWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE3EBD8))
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.padding(horizontal = 3.dp)
                            ) {
                                Text(
                                    text = "يكرر ${repeatNum}  مره ",
                                    textAlign = TextAlign.Center,
                                    color = Color.Black, fontWeight = FontWeight.SemiBold
                                )
                                Icon(
                                    imageVector = Icons.Default.Repeat,
                                    contentDescription = "repeat"
                                )
                            }

                        }
                    }

                    Text(
                        text = title,
                        fontFamily = FontFamily(Font(MainFont)),
                        fontSize = 20.sp, modifier = Modifier.padding(end = 5.dp)
                    )
                    Card(
                        shape = CircleShape,
                        modifier = Modifier
                            .size(40.dp)
                            .padding(top = 7.dp, end = 5.dp),
                        colors = CardDefaults.cardColors(containerColor = QuranGold)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$key",
                                textAlign = TextAlign.Center,
                                color = Color.Black, fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
                Text(
                    text = zekr,
                    fontFamily = FontFamily(Font(MainFont)),
                    lineHeight = 48.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 7.dp, vertical = 5.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 19.sp
                )
            }
        }
            HeightSpacer(3)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 3.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Card(border = BorderStroke(1.dp, Color.Gray)) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .background(doneBoxColor)
                            .padding(horizontal = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "true",
                            tint = doneCheckColor
                        )
                        Text("تم", color = doneTextColor, fontSize = 15.sp)
                    }
                }
                Card(
                    modifier = Modifier.background(Color.Transparent),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Card(
                            shape = CircleShape,
                            modifier = Modifier
                                .size(40.dp).clip(CircleShape)
                                .clickable {
                                    if (dhekrRepeater > 0) {
                                        dhekrRepeater--
                                        doneState = false
                                        maximizeClickable=true
                                    }
                                },
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE3EBD8))
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Remove,
                                    contentDescription = "minimize",
                                    tint = QuranSecondary
                                )
                            }

                        }
                        Text(
                            "$repeatNum / $dhekrRepeater",
                            color = QuranGold,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 7.dp)
                        )
                        Card(
                            shape = CircleShape,
                            modifier = Modifier
                                .size(40.dp).clip(CircleShape)
                                .clickable(enabled = maximizeClickable) {
                                    dhekrRepeater++
                                },
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE3EBD8))
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "maximize",
                                    tint = QuranSecondary
                                )
                            }
                        }
                    }
                }
                Card(
                    modifier = Modifier
                        .background(Color.Transparent)
                        .clickable {
                            dhekrRepeater = 0
                            doneCheckColor = Color.LightGray
                            doneBoxColor = Color.Transparent
                            doneTextColor = Color.Transparent
                            maximizeClickable = true
                        },
                    colors = CardDefaults.cardColors(containerColor = QuranSecondary)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.padding(horizontal = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Repeat,
                            contentDescription = "true",
                            tint = Color.White
                        )
                        Text("اعادة", color = Color.White, fontSize = 15.sp)
                }
            }
        }
    }

}