package com.starrsuper.cyclecamremote

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(18, 20, 18, 20)
        }

        root.addView(TextView(this).apply {
            text = "CYCLECAM"
            textSize = 20f
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
        }, matchWrap())

        root.addView(TextView(this).apply {
            text = "Watch camera remote • prototype"
            textSize = 11f
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 14)
        }, matchWrap())

        addCameraSection(root, "GoPro HERO11", "Planned connection: direct Bluetooth LE")
        addCameraSection(root, "Insta360 X6", "Planned connection: direct camera Wi-Fi")

        root.addView(TextView(this).apply {
            text = "This is the initial app shell. Camera pairing and recording buttons are not active yet; protocol support must be implemented and tested with the actual cameras."
            textSize = 10f
            gravity = Gravity.CENTER
            setPadding(8, 14, 8, 8)
        }, matchWrap())

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun addCameraSection(root: LinearLayout, name: String, detail: String) {
        root.addView(TextView(this).apply {
            text = name
            textSize = 16f
            setTypeface(null, Typeface.BOLD)
            setPadding(0, 12, 0, 2)
        }, matchWrap())

        root.addView(TextView(this).apply {
            text = detail
            textSize = 10f
        }, matchWrap())

        root.addView(Button(this).apply {
            text = "CONNECT — NOT IMPLEMENTED"
            isEnabled = false
            textSize = 10f
        }, matchWrap())
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )
}
