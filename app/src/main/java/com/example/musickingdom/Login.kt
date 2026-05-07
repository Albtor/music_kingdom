package com.example.musickingdom

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Assume a login button is clicked and login is successful
        val loginButton = findViewById<Button>(R.id.btn_login)
        loginButton.setOnClickListener {
            getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                .edit()
                .putBoolean("logged_in", true)
                .apply()

            startActivity(Intent(this, Homepage::class.java))
            finish()
        }
    }
}