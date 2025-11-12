package com.example.project5

import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.hypot


class Balloons(private val balloons: MutableList<Balloon>) {

    var attempts: Int = 0
        private set

    fun maxAttempts(): Int = balloons.size + 3
    fun allPopped(): Boolean = balloons.all { it.popped }
    fun list(): List<Balloon> = balloons

    fun pop(px: Float, py: Float): Boolean {
        attempts += 1
        for (b in balloons) {
            if (!b.popped) {
                val dist = hypot(px - b.x, py - b.y)
                if (dist <= b.radius) {
                    b.popped = true
                    return true
                }
            }
        }
        return false
    }

    fun isWin(): Boolean = allPopped() && attempts <= maxAttempts()
    fun isLose(): Boolean = !allPopped() && attempts >= maxAttempts()

    companion object {
        fun fromJsonArray(arr: JSONArray): Balloons {
            val list = mutableListOf<Balloon>()
            for (i in 0 until arr.length()) {
                val o: JSONObject = arr.getJSONObject(i)
                list += Balloon(o.optInt("x"), o.optInt("y"), o.optInt("radius"), false)
            }
            return Balloons(list)
        }
    }
}

data class Balloon(var x: Int, var y: Int, var radius: Int, var popped: Boolean = false)