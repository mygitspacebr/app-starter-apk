package com.exemplo.appstarter

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this).apply {
            text = "Olá! App Starter — build via GitHub Actions"
            textSize = 24f
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        }

        setContentView(textView)
    }
}
