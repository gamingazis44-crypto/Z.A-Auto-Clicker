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
    private var running = false
    private var pointIndex = 0

    override fun onServiceConnected() { super.onServiceConnected(); instance = this }
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() { stopClicks() }

    fun startClicks(targets: List<Point>, interval: Long = 100L) {
        if (targets.isEmpty()) return
        stopClicks(); points = targets.toList(); intervalMs = interval.coerceAtLeast(100L)
        pointIndex = 0; running = true; tapNext()
    }
    fun stopClicks() { running = false; handler.removeCallbacksAndMessages(null) }

    private fun tapNext() {
        if (!running || points.isEmpty()) return
        val p = points[pointIndex]
        val path = Path().apply { moveTo(p.x, p.y) }
        val gesture = GestureDescription.Builder().addStroke(GestureDescription.StrokeDescription(path, 0, 60)).build()
        val accepted = dispatchGesture(gesture, object : GestureResultCallback() {
            override fun onCompleted(gestureDescription: GestureDescription?) { advance() }
            override fun onCancelled(gestureDescription: GestureDescription?) { advance() }
        }, null)
        if (!accepted) handler.postDelayed({ advance() }, intervalMs)
    }
    private fun advance() {
        if (!running) return
        pointIndex = (pointIndex + 1) % points.size
        handler.postDelayed({ tapNext() }, intervalMs)
    }
    override fun onDestroy() { stopClicks(); if (instance === this) instance = null; super.onDestroy() }
    companion object { @Volatile var instance: AutoClickService? = null; private set }
}
