
package com.example.jarvis

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.RecognizerIntent
import android.content.Intent
import android.widget.*
import android.view.Gravity
import android.graphics.Color
import androidx.activity.ComponentActivity
import java.util.Locale

class MainActivity : ComponentActivity() {
    private lateinit var tts: TextToSpeech
    private lateinit var output: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this) {
            tts.language = Locale("uz", "UZ")
        }

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.BLACK)

        val title = TextView(this)
        title.text = "J.A.R.V.I.S"
        title.textSize = 32f
        title.setTextColor(Color.CYAN)
        title.gravity = Gravity.CENTER

        output = TextView(this)
        output.text = "Assalomu alaykum! Men JARVIS."
        output.setTextColor(Color.WHITE)
        output.textSize = 18f

        val button = Button(this)
        button.text = "GAPIRISH 🎤"

        button.setOnClickListener {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
            intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "uz-UZ")
            try {
                startActivityForResult(intent, 100)
            } catch (e: Exception) {
                output.text = "Ovoz xizmati mavjud emas"
            }
        }

        layout.addView(title)
        layout.addView(output)
        layout.addView(button)
        setContentView(layout)
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            val command = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )?.firstOrNull()?.lowercase() ?: ""

            when {
                "salom" in command -> speak("Assalomu alaykum!")
                "isming" in command -> speak("Mening ismim JARVIS.")
                "rahmat" in command -> speak("Arzimaydi.")
                else -> speak("Buyrug'ingizni tushunmadim.")
            }
        }
    }

    private fun speak(message: String) {
        output.text = message
        tts.speak(message, TextToSpeech.QUEUE_FLUSH, null, "jarvis")
    }

    override fun onDestroy() {
        tts.shutdown()
        super.onDestroy()
    }
}
