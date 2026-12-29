package com.sayed.samir.dalil.core_ui.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.sayed.samir.dalil.core_ui.QuranBackground
import com.sayed.samir.dalil.core_ui.QuranSecondary

@Composable
fun DialogLoader(msg: String,progressNumL:Int, onDismiss: () -> Unit) {
    Dialog(
        onDismissRequest = onDismiss
    ) {
        Card(
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(color = QuranSecondary)

                Spacer(Modifier.height(16.dp))

                Text(
                    msg, modifier = Modifier.fillMaxWidth(),
                    fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(8.dp))
                Text(
                    " من 114"+progressNumL
                )
                Text(
                    "يرجى الانتظار"
                )
            }
        }
    }
}

@Composable
fun DialogError(msg: String, onClick: () -> Unit) {
    Dialog(
        onDismissRequest = {}
    ) {
        Card(
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                //CircularProgressIndicator(color = QuranSecondary)

                //Spacer(Modifier.height(16.dp))

                Text(
                    msg,
                    fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = { onClick() },
                    modifier = Modifier.wrapContentSize(),
                    colors = ButtonDefaults.buttonColors(containerColor = QuranBackground)
                ) {
                    Text(text = "اعادة المحاولة", color = QuranSecondary)
                }
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}