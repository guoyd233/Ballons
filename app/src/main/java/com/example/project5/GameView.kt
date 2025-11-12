package com.example.project5

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.view.MotionEvent
import android.view.View

class GameView(context: Context, private val model: Balloons, private val onStateChange: () -> Unit) : View(context) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = 0xFF0000FF.toInt()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        for (b in model.list()) {
            if (!b.popped) {
                canvas.drawCircle(b.x.toFloat(), b.y.toFloat(), b.radius.toFloat(), paint)
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_UP) {
            // call model
            model.pop(event.x, event.y)

            // redraw screen
            onStateChange.invoke()
            invalidate()
        }
        return true
    }
}
