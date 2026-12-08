
package com.example.jarvis

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

class MainActivity : ComponentActivity() {
    private var tts: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts?.language = Locale("uz")
            }
        }

        setContent {
            var message by remember { mutableStateOf("Assalomu alaykum! Men JARVIS.") }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF071522))
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("J.A.R.V.I.S", color = Color.Cyan, fontSize = 32.sp)
                Spacer(modifier = Modifier.height(30.dp))

                Text(message, color = Color.White, fontSize = 20.sp)

                Spacer(modifier = Modifier.height(30.dp))

                Button(onClick = {
                    message = "Men sizga yordam berishga tayyorman!"
                    tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, "jarvis")
                }) {
                    Text("JARVIS NI ISHGA TUSHIRISH")
                }
            }
        }
    }

    override fun onDestroy() {
        tts?.shutdown()
        super.onDestroy()
    }
}
