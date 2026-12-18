package com.frig.fischautofarm

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val screen = TextView(this).apply {
            text = "Frig's Cool Fisch Macro Mobile 🎣\n\nApp is running!"
            textSize = 22f
            gravity = Gravity.CENTER
        }

        setContentView(screen)
    }
}
