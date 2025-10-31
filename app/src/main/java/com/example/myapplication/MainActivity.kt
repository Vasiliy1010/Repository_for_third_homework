package com.example.myapplication

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class MainActivity : AppCompatActivity() {
    private var currentColor: String? = null

    companion object {
        const val EXTRA_COLOR = "EXTRA_COLOR"
        const val REQUEST_CODE_ACTIVITY_B = 1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE or
                    WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON or
                    WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                    WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
        )

        setContentView(R.layout.activity_main)

        val mainLayout = findViewById<LinearLayout>(R.id.mainLayout)
        val editTextColor = findViewById<EditText>(R.id.editTextColor)
        val buttonGenerateColor = findViewById<Button>(R.id.buttonGenerateColor)
        val buttonOpenActivityB = findViewById<Button>(R.id.buttonOpenActivityB)

        if (savedInstanceState != null) {
            val color = savedInstanceState.getString("Current Color")
            if (color != null) {
                currentColor = color
                newBackgroundColor(mainLayout, color)
                editTextColor.setText(color)
            }
        }

        buttonGenerateColor.setOnClickListener {
            val randomColor = generateRandomColor()
            editTextColor.setText(randomColor)
            currentColor = randomColor
            newBackgroundColor(mainLayout, currentColor)
        }

        buttonOpenActivityB.setOnClickListener {
            val colorText = editTextColor.text.toString().trim()

            if (validColor(colorText)) {
                val intent = Intent(this, ActivityB::class.java)
                intent.putExtra(EXTRA_COLOR, colorText)

                if (colorText.isNotEmpty()) {
                    intent.putExtra(EXTRA_COLOR, colorText)
                }

                startActivityForResult(intent, REQUEST_CODE_ACTIVITY_B)

            }
            else {
                Toast.makeText(this, "Введите корректный цвет", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun generateRandomColor(): String {
        val colorList = listOf("#FF6B6B", "#45B7D1", "#00FF00")
        val random = Random()
        val randomIndex = random.nextInt(colorList.size)
        return colorList[randomIndex]
    }

    private fun validColor(colorString: String): Boolean {
        if (colorString.isEmpty()){
            return true
        }
        try {
            Color.parseColor(colorString)
            return true
        } catch (e: IllegalArgumentException) {
            return false
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        val color = intent.getStringExtra(EXTRA_COLOR)
        if (color != null) {
            val editTextColor = findViewById<EditText>(R.id.editTextColor)
            val mainLayout = findViewById<LinearLayout>(R.id.mainLayout)
            editTextColor.setText(color)
            currentColor = color
            newBackgroundColor(mainLayout, color)
        }
    }
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        if (currentColor != null){
            outState.putString("Current Color", currentColor)
        }
    }

    private fun newBackgroundColor(layout: LinearLayout, colorString: String?) {
        try {
            val color = Color.parseColor(colorString)
            layout.setBackgroundColor(color)
        } catch (e: IllegalArgumentException) {

        }
    }
}