package com.frig.fischautofarm

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {

    private lateinit var windowManager: WindowManager
    private var panel: LinearLayout? = null

    override fun onCreate() {
        super.onCreate()

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 16, 20, 16)
            setBackgroundColor(0xFF252525.toInt())
        }

        val title = TextView(this).apply {
            text = "Frig's Fisch Macro 🎣"
            textSize = 16f
            setTextColor(0xFFFFFFFF.toInt())
        }

        val status = TextView(this).apply {
            text = "Status: Ready"
            setTextColor(0xFFFFFFFF.toInt())
        }

        val start = Button(this).apply {
            text = "START"
            setOnClickListener {
                status.text = "Status: Started (Demo)"
            }
        }

        val stop = Button(this).apply {
            text = "STOP"
            setOnClickListener {
                stopSelf()
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(start)
        layout.addView(stop)

        panel = layout

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 30
            y = 150
        }

        windowManager.addView(layout, params)
    }

    override fun onDestroy() {
        panel?.let {
            windowManager.removeView(it)
        }
        panel = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
