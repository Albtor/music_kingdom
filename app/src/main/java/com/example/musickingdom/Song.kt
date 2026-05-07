package com.example.musickingdom

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.tooling.preview.Preview

class Song : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {   // wrap your UI in MaterialTheme for colors and typography
                SongScreen()
            }
        }

//        val songName = intent.getStringExtra("song_name")
//        Toast.makeText(this, songName, Toast.LENGTH_SHORT).show()
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Preview(showBackground = true)
    @Composable
    fun SongScreen() {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("My Songbook") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())  // make content scrollable
                    .fillMaxSize()
            ) {
                Text(
                    text = "Wonderwall",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "by Oasis",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Divider()

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = """
                    [Verse 1]
                    Em7        G             Dsus4      A7sus4
                    Today is gonna be the day that they're gonna throw it back to you
                    Em7        G             Dsus4      A7sus4
                    By now you should've somehow realized what you gotta do
                    Em7     G      Dsus4           A7sus4
                    I don't believe that anybody feels the way I do
                    C       Dsus4      A7sus4
                    About you now
                    
                    [Chorus]
                    C       Dsus4      A7sus4
                    Because maybe, you're gonna be the one that saves me
                    C       Dsus4      A7sus4
                    And after all, you're my wonderwall
                    """.trimIndent(),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}