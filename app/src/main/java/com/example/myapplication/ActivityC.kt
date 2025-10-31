package com.example.myapplication

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ActivityC : AppCompatActivity() {
    private var receivedColor: String? = null
    companion object {
        const val EXTRA_COLOR = "EXTRA_COLOR"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)

        setContentView(R.layout.activity_c)

        val buttonOpenActivityA = findViewById<Button>(R.id.buttonOpenActivityA)
        val layoutC = findViewById<LinearLayout>(R.id.activityCLayout)
        val textViewColor = findViewById<TextView>(R.id.textViewColorC)
        receivedColor = intent.getStringExtra(EXTRA_COLOR)

        if (savedInstanceState != null) {
            receivedColor = savedInstanceState.getString("receivedColor")
        }

        if (receivedColor != null) {
            newBackgroundColor(layoutC, "#FFFF00")
            textViewColor.text = "Color: #FFFF00"
        }

        buttonOpenActivityA.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP

            if (receivedColor != null) {
                intent.putExtra(EXTRA_COLOR, receivedColor)
            }
            startActivity(intent)
            finish()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        if (receivedColor != null) {
            outState.putString("receivedColor", receivedColor)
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