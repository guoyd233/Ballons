package com.example.project5

import android.util.Log
import org.json.JSONArray
import java.net.URLEncoder
import java.net.URL
import java.util.Scanner

class ServerTaskGame(
    private val activity: MainActivity,
    private val word: String
) : Thread() {

    override fun run() {
        try {
            val param = URLEncoder.encode(word, "UTF-8")
            val fullUrl = "${MainActivity.URL_BALLOONS}?GAME=$param"
            val url = URL(fullUrl)

            val iStream = url.openStream()
            val scan = Scanner(iStream)
            val sb = StringBuilder()
            while (scan.hasNext()) sb.append(scan.nextLine())
            scan.close()
            val raw = sb.toString().trim()

            val arr = JSONArray(raw)
            activity.runOnUiThread { activity.onBalloonsLoaded(arr) }
        } catch (e: Exception) {
            Log.w( "MainActivity", "e: " + e.message )
        }
    }
}
