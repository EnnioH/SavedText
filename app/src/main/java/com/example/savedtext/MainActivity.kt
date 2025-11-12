package com.example.savedtext

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var textInput: EditText
    private lateinit var displayText: TextView
    private lateinit var saveButton: Button
    private lateinit var sharedPreferences: SharedPreferences

    companion object {
        private const val PREFS_NAME = "MyPrefs"
        private const val TEXT_KEY = "savedText"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textInput = findViewById(R.id.textInput)
        displayText = findViewById(R.id.displayText)
        saveButton = findViewById(R.id.saveButton)

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        val savedText = sharedPreferences.getString(TEXT_KEY, "")
        if (!savedText.isNullOrEmpty()) {
            displayText.text = savedText
            textInput.setText(savedText)
        }

        saveButton.setOnClickListener {
            val inputText = textInput.text.toString()
            if (inputText.isNotEmpty()) {
                sharedPreferences.edit().putString(TEXT_KEY, inputText).apply()
                displayText.text = inputText
                textInput.text.clear()
            }
        }
    }
}