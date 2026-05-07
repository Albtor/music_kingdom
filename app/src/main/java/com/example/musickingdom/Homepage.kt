package com.example.musickingdom

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Homepage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_homepage)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar: Toolbar = findViewById(R.id.main_toolbar)
        setSupportActionBar(toolbar)

        // Optional: Set title or menu manually
        supportActionBar?.title = "My App Title"

        val buttonLists = findViewById<Button>(R.id.btn_lists)
        val buttonSongs = findViewById<Button>(R.id.btn_songs)
        val buttonRandom = findViewById<Button>(R.id.btn_random)
        val buttonBattle = findViewById<Button>(R.id.btn_guitarbattle)

        buttonLists.setOnClickListener {
            val intent = Intent(this, Songlists::class.java)
            startActivity(intent)
        }

        buttonSongs.setOnClickListener {
            val intent = Intent(this, Songlist::class.java)
            intent.putExtra("Key", true)
            startActivity(intent)
        }

        buttonRandom.setOnClickListener {
            val intent = Intent(this, Song::class.java)
            intent.putExtra("Key", "Random")
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.headerIcon).setOnClickListener {
//            val intent = Intent(this, Homepage::class.java)
//            startActivity(intent)
            showToolbarMenu(toolbar)
        }

        buttonBattle.setOnClickListener {
            showImagePopup()
        }


    }

    private fun showToolbarMenu(view: View) {
        val popup = PopupMenu(this, view)
        popup.menuInflater.inflate(R.menu.main_menu, popup.menu)
        popup.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.menu_settings -> {
                    Toast.makeText(this, "Manage your account soon", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.menu_account -> {
                    Toast.makeText(this, "Coming soon!", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.menu_about -> {
                    Toast.makeText(this, "Tattoo Music & Co", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.menu_donate -> {
                    Toast.makeText(this, "Gimme Bitcoins", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }

        popup.show()
    }

    private fun showImagePopup() {
        val dialogView = layoutInflater.inflate(R.layout.popup_image, null)

        val alertDialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        alertDialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        alertDialog.show()
    }
}