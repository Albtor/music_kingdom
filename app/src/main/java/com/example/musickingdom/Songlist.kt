package com.example.musickingdom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.musickingdom.Songlists
import com.example.musickingdom.databinding.ActivitySonglistBinding
import org.json.JSONObject

class Songlist : AppCompatActivity() {

    data class Song(val name: String, val artist: String)  // <- move here
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_songlist)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<ImageView>(R.id.headerIcon).setOnClickListener {
            val intent = Intent(this, Homepage::class.java)
            startActivity(intent)
        }

        val allSongs = intent.getBooleanExtra("Key", false)
        val songlistName = intent.getStringExtra("Songlist")

//        val container = findViewById<LinearLayout>(R.id.container)
        // Read JSON from raw resource
//        val inputStream = resources.openRawResource(R.raw.song_data_app)
//        val jsonText = inputStream.bufferedReader().use { it.readText() }
//        val jsonObject = JSONObject(jsonText)
//
//        val songList = mutableListOf<Song>()
//
//        if (allSongs){
//            val keys = jsonObject.keys()
//            while (keys.hasNext()) {
//                val category = keys.next()
//                val songArray = jsonObject.getJSONArray(category)
//                for (i in 0 until songArray.length()) {
//                    val songJson = songArray.getJSONObject(i)
//                    val name = songJson.getString("name")
//                    val artist = songJson.getString("artist")
//                    songList.add(Song(name, artist))
//                }
//            }
//        } else {
//            val songArray = jsonObject.getJSONArray(songlistName ?: return)
//            for (i in 0 until songArray.length()) {
//                val item = songArray.getJSONObject(i)
//                val name = item.getString("name")
//                val artist = item.getString("artist")
//                songList.add(Song(name, artist))
//            }
//        }
//
//        Toast.makeText(this, "Loaded ${songList.size} songs", Toast.LENGTH_SHORT).show()
//       // Dynamically create buttons for each song
//        songList.forEach { song ->
//            val button = Button(this).apply {
//                text = "${song.name} - ${song.artist}"
//                setOnClickListener {
////                    Toast.makeText(this@Songlist, "EAT IT !!!!", Toast.LENGTH_SHORT).show()
//                    // You can handle click here, e.g., open details or play song
////                    showImagePopup()
//                    val intent = Intent(this@Songlist, Song::class.java)
//                    intent.putExtra("Key", text.toString())
////                    intent.putExtra("song_name", song.name)
////                    intent.putExtra("artist_name", song.artist)
//                    startActivity(intent)
//                }
//            }
////            container.addView(button)
//        }

        val recyclerView = findViewById<RecyclerView>(R.id.songRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        val songList = mutableListOf<ButtonItemSong>()
        val inputStream = resources.openRawResource(R.raw.song_data_app)
        val jsonText = inputStream.bufferedReader().use { it.readText() }
        val jsonObject = JSONObject(jsonText)

        if (allSongs){
            val keys = jsonObject.keys()
            while (keys.hasNext()) {
                val category = keys.next()
                val songArray = jsonObject.getJSONArray(category)
                for (i in 0 until songArray.length()) {
                    val songJson = songArray.getJSONObject(i)
                    val name = songJson.getString("name")
                    val artist = songJson.getString("artist")
                    songList.add(ButtonItemSong(name, artist))
                }
            }
        } else {
            val songArray = jsonObject.getJSONArray(songlistName ?: return)
            for (i in 0 until songArray.length()) {
                val item = songArray.getJSONObject(i)
                val name = item.getString("name")
                val artist = item.getString("artist")
                songList.add(ButtonItemSong(name, artist))
            }
        }

        val adapter = SongButtonAdapter(songList) { song ->
            Toast.makeText(this, "${song.song} - ${song.artist}", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Song::class.java)
            intent.putExtra("Song", "${song.song}")
            intent.putExtra("Artist", "${song.artist}")
            startActivity(intent)
        }
        recyclerView.adapter = adapter
    }



}
