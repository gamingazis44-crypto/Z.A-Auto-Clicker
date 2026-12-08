package com.za.autoclicker

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {
    private lateinit var wm: WindowManager
    private var bubble: View? = null
    private var panel: LinearLayout? = null
    private var picker: View? = null
    private val targets = mutableListOf<AutoClickService.Point>()
    private val markers = mutableListOf<View>()

    override fun onCreate() {
        super.onCreate()
        startAsForeground()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        showBubble()
    }

    private fun startAsForeground() {
        val id = "za_auto_clicker"
        if (Build.VERSION.SDK_INT >= 26) {
            getSystemService(NotificationManager::class.java)
                .createNotificationChannel(NotificationChannel(id, "Z.A Auto Clicker", NotificationManager.IMPORTANCE_LOW))
        }
        val n = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(this, id).setContentTitle("Z.A Auto Clicker aktif")
                .setContentText("Panel mengambang siap digunakan")
                .setSmallIcon(android.R.drawable.ic_media_play).build()
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(this).setContentTitle("Z.A Auto Clicker aktif")
                .setContentText("Panel mengambang siap digunakan")
                .setSmallIcon(android.R.drawable.ic_media_play).build()
        }
        startForeground(42, n)
    }

    private fun params(w: Int, h: Int, flags: Int) = WindowManager.LayoutParams(
        w, h,
        if (Build.VERSION.SDK_INT >= 26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE,
        flags, PixelFormat.TRANSLUCENT
    )

    private fun showBubble() {
        if (bubble != null) return
        val b = TextView(this).apply {
            text = "Z.A"; textSize = 14f; setTextColor(Color.WHITE)
            gravity = Gravity.CENTER; setBackgroundColor(Color.rgb(35, 105, 210))
            setPadding(18, 14, 18, 14)
            contentDescription = "Buka atau sembunyikan panel Z.A"
        }
        val lp = params(-2, -2, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE).apply {
            gravity = Gravity.TOP or Gravity.START; x = 18; y = 180
        }
        b.setOnTouchListener(object : View.OnTouchListener {
            var sx = 0f; var sy = 0f; var bx = 0; var by = 0; var moved = false
            override fun onTouch(v: View, e: MotionEvent): Boolean {
                when (e.action) {
                    MotionEvent.ACTION_DOWN -> { sx=e.rawX; sy=e.rawY; bx=lp.x; by=lp.y; moved=false; return true }
                    MotionEvent.ACTION_MOVE -> {
                        val dx=(e.rawX-sx).toInt(); val dy=(e.rawY-sy).toInt()
                        if (kotlin.math.abs(dx)+kotlin.math.abs(dy)>8) moved=true
                        lp.x=bx+dx; lp.y=by+dy; wm.updateViewLayout(b,lp); return true
                    }
                    MotionEvent.ACTION_UP -> {
                        if (!moved) { if (panel == null) showPanel() else hidePanel() }
                        return true
                    }
                }
                return false
            }
        })
        bubble=b
        wm.addView(b,lp)
    }

    private fun showPanel() {
        if (panel != null) return
        val box = LinearLayout(this).apply {
            orientation=LinearLayout.VERTICAL; setPadding(14,12,14,12)
            setBackgroundColor(Color.rgb(24,29,42))
        }
        val count = TextView(this).apply {
            text="Titik dipilih: ${targets.size}"; textSize=14f
            setTextColor(Color.WHITE); tag="count"
        }
        box.addView(TextView(this).apply {
            text="Z.A Auto Clicker"; textSize=18f; setTextColor(Color.WHITE)
        })
        box.addView(count)
        fun add(label: String, action: () -> Unit) {
            box.addView(Button(this).apply { text=label; setOnClickListener { action() } })
        }
        add("PILIH / TAMBAH TITIK") { beginPick() }
        add("MULAI") { AutoClickService.instance?.startClicks(targets,100L) }
        add("STOP") { AutoClickService.instance?.stopClicks() }
        add("HAPUS SEMUA TITIK") { targets.clear(); clearMarkers(); updateCount() }
        add("SEMBUNYIKAN PANEL") { hidePanel() }
        add("KELUAR / TUTUP MELAYANG") {
            AutoClickService.instance?.stopClicks()
            stopSelf()
        }
        val lp=params(-2,-2,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE).apply {
            gravity=Gravity.TOP or Gravity.END; x=12; y=180
        }
        panel=box
        wm.addView(box,lp)
    }

    private fun updateCount() {
        val box=panel ?: return
        for (i in 0 until box.childCount) {
            val v=box.getChildAt(i)
            if (v.tag=="count" && v is TextView) v.text="Titik dipilih: ${targets.size}"
        }
    }

    private fun hidePanel() {
        panel?.let { try { wm.removeView(it) } catch (_: Exception) {} }
        panel=null
    }

    private fun beginPick() {
        hidePanel()
        val select=TextView(this).apply {
            text="PILIH LOKASI KLIK\nKetuk layar pada posisi yang diinginkan"
            textSize=18f; setTextColor(Color.WHITE); gravity=Gravity.CENTER
            setBackgroundColor(0x55000000)
            setOnTouchListener { _, event ->
                if (event.action==MotionEvent.ACTION_UP) {
                    val x=event.rawX; val y=event.rawY
                    targets.add(AutoClickService.Point(x,y))
                    addCrosshair(x,y,targets.size)
                    picker?.let { try { wm.removeView(it) } catch (_: Exception) {} }
                    picker=null
                    showPanel(); updateCount()
                    true
                } else true
            }
        }
        val lp=params(-1,-1,WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN).apply {
            gravity=Gravity.TOP or Gravity.START
        }
        picker=select
        wm.addView(select,lp)
    }

    private fun addCrosshair(x: Float, y: Float, index: Int) {
        val size=56
        val marker=CrosshairView(index)
        val lp=params(size,size,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
            WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
        ).apply {
            gravity=Gravity.TOP or Gravity.START
            this.x=(x-size/2f).toInt()
            this.y=(y-size/2f).toInt()
        }
        markers.add(marker)
        wm.addView(marker,lp)
    }

    private fun clearMarkers() {
        markers.forEach { try { wm.removeView(it) } catch (_: Exception) {} }
        markers.clear()
    }

    private inner class CrosshairView(private val number: Int) : View(this@OverlayService) {
        private val ring=Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color=Color.rgb(35,190,255); style=Paint.Style.STROKE; strokeWidth=3.5f
        }
        private val dot=Paint(Paint.ANTI_ALIAS_FLAG).apply { color=Color.WHITE; style=Paint.Style.FILL }
        private val label=Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color=Color.WHITE; textSize=17f; textAlign=Paint.Align.CENTER; isFakeBoldText=true
        }
        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val cx=width/2f; val cy=height/2f
            canvas.drawCircle(cx,cy,12f,ring)
            canvas.drawLine(cx-25,cy,cx-7,cy,ring)
            canvas.drawLine(cx+7,cy,cx+25,cy,ring)
            canvas.drawLine(cx,cy-25,cx,cy-7,ring)
            canvas.drawLine(cx,cy+7,cx,cy+25,ring)
            canvas.drawCircle(cx,cy,3.5f,dot)
            canvas.drawText(number.toString(),cx,cy-16f,label)
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int)=START_NOT_STICKY
    override fun onBind(intent: Intent?): IBinder?=null

    override fun onDestroy() {
        AutoClickService.instance?.stopClicks()
        listOfNotNull(picker,panel,bubble).forEach {
            try { wm.removeView(it) } catch (_: Exception) {}
        }
        clearMarkers()
        picker=null; panel=null; bubble=null
        super.onDestroy()
    }
}
