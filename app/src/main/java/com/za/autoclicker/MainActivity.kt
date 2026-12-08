package com.za.autoclicker

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(12, 16, 25)
        window.navigationBarColor = Color.rgb(12, 16, 25)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 36, 24, 24)
            setBackgroundColor(Color.rgb(12, 16, 25))
        }
        root.addView(TextView(this).apply { text = "Z.A Auto Clicker"; textSize = 27f; setTextColor(Color.WHITE) })
        root.addView(TextView(this).apply { text = "Universal Auto Tap • Floating Panel v2.0"; textSize = 13f; setTextColor(Color.LTGRAY); setPadding(0, 8, 0, 24) })
        fun addButton(label: String, action: () -> Unit) { root.addView(Button(this).apply { text = label; setOnClickListener { action() } }) }
        addButton("1. Aktifkan Accessibility") { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        addButton("2. Izinkan tampil di atas aplikasi") {
            if (!Settings.canDrawOverlays(this)) startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
        }
        addButton("3. Tampilkan jendela mengambang") {
            if (Settings.canDrawOverlays(this)) { startService(Intent(this, OverlayService::class.java)); finish() }
            else startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
        }
        root.addView(TextView(this).apply {
            text = "Cara pakai: tampilkan panel mengambang, pilih titik pada layar, lalu tekan MULAI. Ulangi pemilihan untuk menambah beberapa titik."
            textSize = 13f; setTextColor(Color.LTGRAY); setPadding(0, 20, 0, 0)
        })
        setContentView(root)
    }
}
