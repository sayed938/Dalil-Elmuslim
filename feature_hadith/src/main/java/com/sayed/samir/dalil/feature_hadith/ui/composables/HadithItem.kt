package com.sayed.samir.dalil.feature_hadith.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sayed.samir.dalil.core_ui.MainFont
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranGold
import com.sayed.samir.dalil.core_ui.QuranSecondary

@Composable
fun HadithItem(cardColor: Color, sahih: Boolean, header: String?, body: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.background(
            QuranBackground
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(7.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                colors = CardDefaults.cardColors(cardColor),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {
                if (sahih)
                    Text(
                        text = "صحيح",
                        fontSize = 16.sp,
                        color = Color.Black,
                        modifier = Modifier.padding(5.dp),
                        textAlign = TextAlign.Center
                    )
            }
            /* header?.let {
                 Text(
                     text = it,
                     fontSize = 18.sp,
                     color = Color.Black,
                     textAlign = TextAlign.Center,
                     fontWeight = FontWeight.Bold, style = TextStyle(
                         textDirection = TextDirection.Rtl
                     ),
                     fontFamily = FontFamily(Font(MainFont))
                 )
             }*/


        }
        Text(
            text = body, fontSize = 17.sp,
            color = Color.Black,
            style = TextStyle(
                textDirection = TextDirection.Rtl
            ),
            fontFamily = FontFamily(Font(MainFont)), modifier = Modifier.padding(horizontal = 4.dp)
        )

    }
    Spacer(modifier = Modifier
        .fillMaxWidth().height(2.dp)
        .padding(horizontal = 8.dp, vertical = 5.dp).background(QuranGold))
}

@Preview
@Composable
fun PreviewHadithItem() {
    HadithItem(
        QuranSecondary,
        true,
        "1. مَا جَاءَ لاَ تُقْبَلُ صَلاَةٌ بِغَيْرِ طُهُورٍ",
        "حَدَّثَنَا قُتَيْبَةُ بْنُ سَعِيدٍ، حَدَّثَنَا أَبُو عَوَانَةَ، عَنْ سِمَاكِ بْنِ حَرْبٍ. ح وحَدَّثَنَا هَنَّادٌ، حَدَّثَنَا وَكِيعٌ، عَنْ إِسْرَائِيلَ، عَنْ سِمَاكٍ، عَنْ مُصْعَبِ بْنِ سَعْدٍ، عَنْ ابْنِ عُمَرَ، عَنِ النَّبِيِّ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ، \u200F\u200F\u200F\u200F\u200F\u200Fقَالَ:\u200F\u200F\u200F\u200F لَا تُقْبَلُ صَلَاةٌ بِغَيْرِ طُهُورٍ وَلَا صَدَقَةٌ مِنْ غُلُولٍ . قَالَ هَنَّادٌ فِي حَدِيثِهِ:\u200F\u200F\u200F\u200F إِلَّا بِطُهُورٍ . قَالَ أَبُو عِيسَى:\u200F\u200F\u200F\u200F هَذَا الْحَدِيثُ أَصَحُّ شَيْءٍ فِي هَذَا الْبَابِ وَأَحْسَنُ،\u200F\u200F\u200F\u200F وَفِي الْبَاب عَنْ أَبِي الْمَلِيحِ، \u200F\u200F\u200F\u200F\u200F\u200Fعَنْ أَبِيهِ،\u200F\u200F\u200F\u200F وَأَبِي هُرَيْرَةَ،\u200F\u200F\u200F\u200F وَأَنَسٍ،\u200F\u200F\u200F\u200F وَأَبُو الْمَلِيحِ بْنُ أُسَامَةَ اسْمُهُ عَامِرٌ، \u200F\u200F\u200F\u200F\u200F\u200Fوَيُقَالُ:\u200F\u200F\u200F\u200F زَيْدُ بْنُ أُسَامَةَ بْنِ عُمَيْرٍ الْهُذَلِيُّ.ٍ"
    )
}