package com.example.musickingdom

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.recyclerview.widget.RecyclerView

// ButtonAdapter.kt
class ButtonAdapter(
    private val items: List<ButtonItemSonglist>,
    private val onClick: (ButtonItemSonglist) -> Unit
) : RecyclerView.Adapter<ButtonAdapter.ButtonViewHolder>() {

    class ButtonViewHolder(val button: Button) : RecyclerView.ViewHolder(button)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ButtonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_button, parent, false) as Button
        return ButtonViewHolder(view)
    }

    override fun onBindViewHolder(holder: ButtonViewHolder, position: Int) {
        val item = items[position]
        holder.button.text = item.title
        holder.button.setOnClickListener { onClick(item) }
    }

    override fun getItemCount() = items.size
}


//CLASS FOR BUTTONS OF SONGS THAT INCLUDE NAME * ARTIST
class SongButtonAdapter(
    private val items: List<ButtonItemSong>,
    private val onClick: (ButtonItemSong) -> Unit
) : RecyclerView.Adapter<SongButtonAdapter.ButtonViewHolder>() {

    inner class ButtonViewHolder(val button: Button) : RecyclerView.ViewHolder(button)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ButtonViewHolder {
        val button = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_song_button, parent, false) as Button
        return ButtonViewHolder(button)
    }

    override fun onBindViewHolder(holder: ButtonViewHolder, position: Int) {
        val item = items[position]
        holder.button.text = "${item.song} - ${item.artist}"
        holder.button.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size
}