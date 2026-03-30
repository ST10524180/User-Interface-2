package com.example.userinterface2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.userinterface2.ui.theme.UserInterface2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val timeInput = findViewById<EditText>(R.id.editText)
        val checkButton = findViewById<Button>(R.id.button)
        val resultText = findViewById<TextView>(R.id.txtView)
        val resetButton = findViewById<Button>(R.id.btnReset)

        checkButton.setOnClickListener {
            val time = timeInput.text.toString().uppercase()

            if (time == "MORNING") {
                resultText.text = "send a good morning text to a family member "
            } else if (time == "MID-MORNING") {
                resultText.text = "Reach out to a colleague with a quick thank you"
            } else if (time == "AFTERNOON") {
                resultText.text = "Send a quick thinking of you message"
            } else if (time == "DINNER") {
                resultText.text = "Call a friend or relative for a 5-minute catch-up"
            } else if (time == "AFTER DINNER") {
                resultText.text = "Leave a thoughtful comment on a friend's post"
            }

        }
        resetButton.setOnClickListener {
            timeInput.text.clear()
            resultText.text = "Spark social interactions for the time inputted"
        }

        }
    }


