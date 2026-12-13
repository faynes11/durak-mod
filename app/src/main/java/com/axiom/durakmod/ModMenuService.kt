package com.axiom.durakmod

import android.accessibilityservice.AccessibilityService
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class ModMenuService : AccessibilityService() {
    private lateinit var windowManager: WindowManager
    private lateinit var menuView: LinearLayout
    private lateinit var resultText: TextView

    override fun onServiceConnected() {
        super.onServiceConnected()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        menuView = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xCC000000.toInt())
            setPadding(20, 20, 20, 20)

            val btnScan = Button(context).apply {
                text = "Сканировать"
                setOnClickListener { (application as ModApp).requestScan() }
            }
            addView(btnScan)

            resultText = TextView(context).apply {
                text = "Результат появится тут"
                setTextColor(0xFF00FF00.toInt())
            }
            addView(resultText)

            val btnClose = Button(context).apply {
                text = "Закрыть меню"
                setOnClickListener { toggleMenu() }
            }
            addView(btnClose)
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 30; y = 200
        }
        windowManager.addView(menuView, params)
        (application as ModApp).modMenuService = this
    }

    fun updateResult(text: String) {
        resultText.text = text
    }

    private fun toggleMenu() {
        menuView.visibility = if (menuView.visibility == LinearLayout.VISIBLE) LinearLayout.GONE else LinearLayout.VISIBLE
    }

    override fun onAccessibilityEvent(event: android.view.accessibility.AccessibilityEvent?) {}
    override fun onInterrupt() { windowManager.removeView(menuView) }
}
