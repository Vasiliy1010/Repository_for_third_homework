package com.example.myapplication

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class ActivityB : AppCompatActivity() {
    private var receivedColor: String? = null

    companion object {
        const val EXTRA_COLOR = "EXTRA_COLOR"
        const val REQUEST_CODE_ACTIVITY_C = 2
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)

        setContentView(R.layout.activity_b)

        val buttonOpenActivityC = findViewById<Button>(R.id.buttonOpenActivityC)
        val layoutB = findViewById<LinearLayout>(R.id.activityBLayout)
        val textViewColor = findViewById<TextView>(R.id.textViewColor)

        receivedColor = intent.getStringExtra(EXTRA_COLOR)

        if (savedInstanceState != null) {
            receivedColor = savedInstanceState.getString("receivedColor")
        }

        if (receivedColor != null) {
            newBackgroundColor(layoutB, receivedColor)
            textViewColor.text = "Color: $receivedColor"
        }

        buttonOpenActivityC.setOnClickListener {
            val intent = Intent(this, ActivityC::class.java)
            if (receivedColor != null) {
                intent.putExtra(EXTRA_COLOR, receivedColor)
            }
            startActivityForResult(intent, REQUEST_CODE_ACTIVITY_C)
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