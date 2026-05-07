package com.example.musickingdom

import android.content.Intent
import android.os.Bundle
import android.view.ContextThemeWrapper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

class Songlists : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_songlists)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val songlistNames = mutableListOf<ButtonItemSonglist>()

        val jsonStr = readRawResource(R.raw.song_data_app)
        val jsonObject= JSONObject(jsonStr)
        val keys = jsonObject.keys()
        while (keys.hasNext()) {
            val songlistName = keys.next()
            songlistNames.add(ButtonItemSonglist(songlistName))
        }

        var adapter = ButtonAdapter(songlistNames) { clickedItem  ->
            Toast.makeText(this, "Clicked list: ${clickedItem.title}", Toast.LENGTH_SHORT).show()
            // Navigate to the list's songs if needed
            val intent = Intent(this@Songlists, Songlist::class.java)
            intent.putExtra("Songlist", clickedItem.title)
            startActivity(intent)
        }
        val recyclerView = findViewById<RecyclerView>(R.id.buttonRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        findViewById<ImageView>(R.id.headerIcon).setOnClickListener {
            val intent = Intent(this, Homepage::class.java)
            startActivity(intent)
        }
    }

    private fun readRawResource(resourceId: Int): String {
        val inputStream = resources.openRawResource(resourceId)
        val reader = BufferedReader(InputStreamReader(inputStream))
        return reader.readText()

    }


}