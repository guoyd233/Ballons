package com.example.project5

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray

class GameActivity : AppCompatActivity() {

    private lateinit var model: Balloons
    private lateinit var gameView: GameView
    private var isGameOver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        // get ballon data
        val jsonText = intent.getStringExtra(MainActivity.BALLOONS_DATA) ?: "[]"
        model = Balloons.fromJsonArray(JSONArray(jsonText))

        gameView = GameView(this, model) { checkWin() }
        setContentView(gameView)
    }

    private fun checkWin() {
        if (isGameOver) return
        when {
            model.isWin() -> {
                isGameOver = true
                Toast.makeText(this, "YOU WON", Toast.LENGTH_SHORT).show()
            }
            model.isLose() -> {
                isGameOver = true
                Toast.makeText(this, "YOU LOST", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
