package com.za.autoclicker

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent

class AutoClickService : AccessibilityService() {
    data class Point(val x: Float, val y: Float)

    private val handler = Handler(Looper.getMainLooper())
    private var points: List<Point> = emptyList()
    private var intervalMs = 100L
    private var maxRounds = 0
    private var rounds = 0
    private var pointIndex = 0
    private var running = false

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) { }
    override fun onInterrupt() { stopClicks() }

    fun startClicks(newPoints: List<Point>, interval: Long, repeats: Int) {
        if (newPoints.isEmpty()) return
        stopClicks()
        points = newPoints
        intervalMs = interval.coerceAtLeast(100L)
        maxRounds = repeats
        rounds = 0
        pointIndex = 0
        running = true
        performNextTap()
    }

    fun stopClicks() {
        running = false
        handler.removeCallbacksAndMessages(null)
    }

    private fun performNextTap() {
        if (!running || points.isEmpty()) return
        val p = points[pointIndex]
        val path = Path().apply { moveTo(p.x, p.y) }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 60))
            .build()

        val accepted = dispatchGesture(gesture, object : GestureResultCallback() {
            override fun onCompleted(gestureDescription: GestureDescription?) {
                advance()
            }
            override fun onCancelled(gestureDescription: GestureDescription?) {
                advance()
            }
        }, null)

        if (!accepted) handler.postDelayed({ advance() }, intervalMs)
    }

    private fun advance() {
        if (!running) return
        pointIndex++
        if (pointIndex >= points.size) {
            pointIndex = 0
            rounds++
            if (maxRounds > 0 && rounds >= maxRounds) {
                stopClicks()
                return
            }
        }
        handler.postDelayed({ performNextTap() }, intervalMs)
    }

    override fun onDestroy() {
        stopClicks()
        if (instance === this) instance = null
        super.onDestroy()
    }

    companion object {
        @Volatile var instance: AutoClickService? = null
            private set
    }
}
