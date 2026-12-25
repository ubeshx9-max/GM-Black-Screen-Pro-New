package com.gmblackscreen.pro

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(0xFF151515.toInt())
        }

        val title = TextView(this).apply {
            text = "GM BLACK SCREEN PRO"
            textSize = 24f
            setTextColor(0xFFFF9800.toInt())
        }

        val button = Button(this).apply {
            text = "START BLACK SCREEN"
            setOnClickListener {
                window.decorView.systemUiVisibility =
                    View.SYSTEM_UI_FLAG_FULLSCREEN or
                    View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            }
        }

        layout.addView(title)
        layout.addView(button)
        setContentView(layout)
    }
}
