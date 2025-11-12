package com.example.project5

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray

class MainActivity : AppCompatActivity() {

    private lateinit var tv: AutoCompleteTextView
    private var suggestions: List<String> = emptyList()
    private var adapter: ArrayAdapter<String>? = null
    private var listLoaded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tv = findViewById(R.id.autoComplete)

        // get words
        ServerTaskList(this).start()

        // play the game
        tv.setOnItemClickListener { parent, _, position, _ ->
            val selected = parent.getItemAtPosition(position).toString()
            ServerTaskGame(this, selected).start()
        }
    }

    // server task list
    fun onListLoaded(list: List<String>?) {
        if (list.isNullOrEmpty()) {
            return
        }
        suggestions = list
        adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, suggestions)
        tv.setAdapter(adapter)
        tv.threshold = 1
        listLoaded = true
    }

    // server task game
    fun onBalloonsLoaded(jsonArray: JSONArray?) {
        if (jsonArray == null) {
            return
        }
        // log each ballon data
        for (i in 0 until jsonArray.length()) {
            val b = jsonArray.getJSONObject(i)
            Log.w("MainActivity", "Balloon: ${b.optInt("x")}; ${b.optInt("y")}; ${b.optInt("radius")}")
        }

        // start the game
        val intent = Intent(this, GameActivity::class.java)
        intent.putExtra(BALLOONS_DATA, jsonArray.toString())
        startActivity(intent)
    }

    companion object {
        const val BALLOONS_DATA = "BALLOONS_DATA"
        const val URL_LIST = "https://cmsc436-2301.cs.umd.edu/project5/project5Json.php"
        const val URL_BALLOONS = "https://cmsc436-2301.cs.umd.edu/project5/project5Balloons.php"
    }
}
