package com.za.autoclicker

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private lateinit var pointsInput: EditText
    private lateinit var intervalInput: EditText
    private lateinit var repeatInput: EditText
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(13, 17, 26)
        window.navigationBarColor = Color.rgb(13, 17, 26)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(Color.rgb(13, 17, 26))
        }

        fun text(value: String, size: Float, color: Int = Color.WHITE): TextView =
            TextView(this).apply {
                this.text = value
                textSize = size
                setTextColor(color)
                setPadding(0, 8, 0, 8)
            }

        fun field(hintText: String, value: String): EditText =
            EditText(this).apply {
                hint = hintText
                setSingleLine(true)
                setText(value)
                setTextColor(Color.WHITE)
                setHintTextColor(Color.GRAY)
                setPadding(14, 8, 14, 8)
                backgroundTintList = android.content.res.ColorStateList.valueOf(Color.rgb(80, 150, 255))
            }

        fun button(label: String, action: () -> Unit): Button =
            Button(this).apply {
                text = label
                setOnClickListener { action() }
            }

        root.addView(text("Z.A Auto Clicker", 26f))
        root.addView(text("Universal tap automation • Dark edition", 13f, Color.LTGRAY))
        root.addView(text("Koordinat titik (X,Y)", 14f))
        pointsInput = field("Contoh: 540,1200;700,1200", "540,1200")
        root.addView(pointsInput, LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(text("Pisahkan beberapa titik dengan tanda titik koma. Koordinat dihitung dari pojok kiri atas layar.", 12f, Color.LTGRAY))
        root.addView(text("Interval (milidetik)", 14f))
        intervalInput = field("100", "100")
        root.addView(intervalInput)
        root.addView(text("Jumlah putaran (0 = tanpa batas)", 14f))
        repeatInput = field("0", "0")
        root.addView(repeatInput)

        root.addView(button("1. Aktifkan Accessibility Service") {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        })
        root.addView(button("2. Mulai Auto Click") { startClicking() })
        root.addView(button("Hentikan Auto Click") { AutoClickService.instance?.stopClicks() })
        status = text("Status: menunggu layanan diaktifkan", 13f, Color.rgb(120, 190, 255))
        root.addView(status)

        root.addView(text("Catatan: layanan hanya mengirim tap saat kamu menekan Mulai. Gunakan hanya pada aplikasi dan game yang mengizinkan otomatisasi.", 12f, Color.LTGRAY))
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun startClicking() {
        val service = AutoClickService.instance
        if (service == null) {
            status.text = "Status: aktifkan Accessibility Service terlebih dahulu."
            return
        }
        try {
            val points = pointsInput.text.toString().split(";").map {
                val pair = it.trim().split(",")
                require(pair.size == 2)
                AutoClickService.Point(pair[0].trim().toFloat(), pair[1].trim().toFloat())
            }
            val interval = intervalInput.text.toString().toLong().coerceAtLeast(100L)
            val repeats = repeatInput.text.toString().toInt().coerceAtLeast(0)
            service.startClicks(points, interval, repeats)
            status.text = "Status: berjalan • interval minimum 100 ms"
        } catch (_: Exception) {
            status.text = "Periksa format koordinat, interval, dan jumlah putaran."
        }
    }
}
