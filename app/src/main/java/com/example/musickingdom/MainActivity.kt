package com.example.musickingdom

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.os.postDelayed
import com.example.musickingdom.ui.theme.MusicKingdomTheme


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash) // your splash layout

        // Simulate loading or do checks
        Handler(Looper.getMainLooper()).postDelayed({
            val isLoggedIn = checkLoginStatus()

            if (isLoggedIn) {
                startActivity(Intent(this, Homepage::class.java))
            } else {
                startActivity(Intent(this, Login::class.java))
            }

            finish() // Close SplashActivity
        }, 1100) // Delay to show splash (2s)
    }

    private fun checkLoginStatus(): Boolean {
        // Replace with real logic (e.g., check shared preferences, auth token)
//            val prefs = getSharedPreferences("MyAppPrefs", MODE_PRIVATE)
//            return prefs.getBoolean("loggedIn", false)
//        }
        return true
    }
}