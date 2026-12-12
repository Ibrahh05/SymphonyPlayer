package com.example.loggin.recycler

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.loggin.R

class MusicAdapter(private val originalList: List<MusicItem>) : RecyclerView.Adapter<MusicAdapter.MusicViewHolder>() {

    private var filteredList: MutableList<MusicItem> = originalList.toMutableList()
    private var isAscending: Boolean = true

    class MusicViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tv_title)
        val artistAlbum: TextView = view.findViewById(R.id.tv_artist_album)
        val duration: TextView = view.findViewById(R.id.tv_duration)
        val ivFavorite: ImageView = view.findViewById(R.id.iv_favorite)

        fun bind(musicItem: MusicItem) {
            title.text = musicItem.title
            artistAlbum.text = "${musicItem.artist} • ${musicItem.album}"
            duration.text = musicItem.duration

            updateFavoriteIcon(musicItem.isFavorite)

            ivFavorite.setOnClickListener {
                musicItem.isFavorite = !musicItem.isFavorite
                updateFavoriteIcon(musicItem.isFavorite)
            }
        }

        private fun updateFavoriteIcon(isFavorite: Boolean) {
            if (isFavorite) {
                ivFavorite.setImageResource(android.R.drawable.btn_star_big_on)
            } else {
                ivFavorite.setImageResource(android.R.drawable.btn_star_big_off)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MusicViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_music, parent, false)
        return MusicViewHolder(view)
    }

    override fun onBindViewHolder(holder: MusicViewHolder, position: Int) {
        val currentItem = filteredList[position]
        holder.bind(currentItem)
    }

    override fun getItemCount(): Int {
        return filteredList.size
    }

    fun filter(query: String) {
        filteredList = if (query.isEmpty()) {
            originalList.toMutableList()
        } else {
            originalList.filter {
                it.title.contains(query, ignoreCase = true) || it.artist.contains(query, ignoreCase = true)
            }.toMutableList()
        }
        notifyDataSetChanged()
    }

    fun toggleSort(): Boolean {
        isAscending = !isAscending
        if (isAscending) {
            filteredList.sortBy { it.title.lowercase() }
        } else {
            filteredList.sortByDescending { it.title.lowercase() }
        }
        notifyDataSetChanged()
        return isAscending
    }
}
