package com.example.freefireespdemo

import android.app.Activity
import android.os.Bundle
import android.graphics.Canvas
import android.graphics.Paint
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Switch

class MainActivity : Activity() {

    private lateinit var demoView: DemoView
    private var boxes = true
    private var names = true
    private var health = true
    private var distance = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
            setBackgroundColor(0xFF101820.toInt())
        }

        val title = TextView(this).apply {
            text = "ESP TRAINING DEMO"
            textSize = 23f
            setTextColor(0xFFFFFFFF.toInt())
        }
        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "Offline simulation • No game connection"
            textSize = 13f
            setTextColor(0xFFAAAAAA.toInt())
        }
        layout.addView(subtitle)

        demoView = DemoView()
        layout.addView(
            demoView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
            )
        )

        addSwitch(layout, "Show boxes") { boxes = it }
        addSwitch(layout, "Show names") { names = it }
        addSwitch(layout, "Show health") { health = it }
        addSwitch(layout, "Show distance") { distance = it }

        setContentView(layout)
    }

    private fun addSwitch(
        layout: LinearLayout,
        label: String,
        changed: (Boolean) -> Unit
    ) {
        val toggle = Switch(this).apply {
            text = label
            isChecked = true
            setTextColor(0xFFFFFFFF.toInt())
            setOnCheckedChangeListener { _, checked ->
                changed(checked)
                demoView.invalidate()
            }
        }
        layout.addView(toggle)
    }

    inner class DemoView : View(this@MainActivity) {

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            canvas.drawColor(0xFF17232D.toInt())

            drawTarget(canvas, 100f, 130f, "TRAINING BOT 1")
            drawTarget(canvas, 230f, 300f, "TRAINING BOT 2")
        }

        private fun drawTarget(
            canvas: Canvas,
            x: Float,
            y: Float,
            name: String
        ) {
            if (boxes) {
                paint.color = 0xFF00E676.toInt()
                paint.style = Paint.Style.STROKE
                paint.strokeWidth = 4f
                canvas.drawRect(x, y, x + 110f, y + 180f, paint)
            }

            paint.style = Paint.Style.FILL
            paint.textSize = 25f

            if (names) {
                paint.color = 0xFFFFFFFF.toInt()
                canvas.drawText(name, x - 10f, y - 15f, paint)
            }

            if (health) {
                paint.color = 0xFFFF5252.toInt()
                canvas.drawRect(x, y - 8f, x + 100f, y - 2f, paint)
            }

            if (distance) {
                paint.color = 0xFFFFD740.toInt()
                paint.textSize = 20f
                canvas.drawText("25 m", x, y + 205f, paint)
            }
        }
    }
}
