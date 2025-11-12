package com.example.project5

import android.util.Log
import org.json.JSONArray
import java.net.URL
import java.util.Scanner

class ServerTaskList : Thread {

    private lateinit var activity : MainActivity

    constructor( activity : MainActivity ) {
        this.activity = activity
    }

    override fun run() {
        try {
            val url = URL(MainActivity.URL_LIST)
            val iStream = url.openStream()
            val scan = Scanner(iStream)
            val sb = StringBuilder()

            while (scan.hasNext()) sb.append(scan.nextLine())
            scan.close()

            val raw = sb.toString().trim()
            val out = mutableListOf<String>()
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                out += arr.getString(i)
            }

            activity.runOnUiThread { activity.onListLoaded(out) }
        } catch (e: Exception) {
            Log.w( "MainActivity", "e: " + e.message )
        }
    }
}
