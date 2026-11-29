package com.example.loggin.recycler

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.loggin.R

class MusicAdapter(private var musicList: List<MusicItem>) : RecyclerView.Adapter<MusicAdapter.MusicViewHolder>() {

    class MusicViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tv_title)
        val artistAlbum: TextView = view.findViewById(R.id.tv_artist_album)
        val duration: TextView = view.findViewById(R.id.tv_duration)

        fun bind(musicItem: MusicItem) {
            title.text = musicItem.title
            artistAlbum.text = "${musicItem.artist} • ${musicItem.album}"
            duration.text = musicItem.duration
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MusicViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_music, parent, false)
        return MusicViewHolder(view)
    }

    override fun onBindViewHolder(holder: MusicViewHolder, position: Int) {
        val currentItem = musicList[position]
        holder.bind(currentItem)
    }

    override fun getItemCount(): Int {
        return musicList.size
    }
}