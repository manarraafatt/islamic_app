package com.example.islamic_app.presentation

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.islamic_app.R

class TasbeehActivity : AppCompatActivity() {
    var counter = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tasbeeh)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val zekrText = findViewById<TextView>(R.id.zekrText)
        val counterText = findViewById<TextView>(R.id.counterText)
        val button = findViewById<Button>(R.id.tasbeehButton)
        val resetButton = findViewById<Button>(R.id.resetButton)

        val zekr = intent.getStringExtra("zekr") ?: "سبحان الله"

        zekrText.text = zekr

        counterText.text = counter.toString()

        button.setOnClickListener {
            counter++

            if(counter == 33){
                counterText.text = "33 ✔"
            } else if (counter > 100) {
                counter = 0
                counterText.text = counter.toString()
            } else {
                counterText.text = counter.toString()
            }
        }

        resetButton.setOnClickListener {
            counter = 0
            counterText.text = counter.toString()
        }
    }
}