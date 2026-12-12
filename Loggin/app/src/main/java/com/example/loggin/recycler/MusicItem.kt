package com.example.loggin.recycler

data class MusicItem(
    val id: Int,
    val title: String,
    val artist: String,
    val album: String,
    val duration: String,
    var isFavorite: Boolean = false
)
