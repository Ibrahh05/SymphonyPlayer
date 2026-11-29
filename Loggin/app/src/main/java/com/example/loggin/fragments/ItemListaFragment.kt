package com.example.loggin.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loggin.databinding.FragmentItemListaBinding
import com.example.loggin.recycler.MusicAdapter
import com.example.loggin.recycler.MusicItem

class ItemListaFragment : Fragment() {

    private var _binding: FragmentItemListaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentItemListaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val musicList = listOf(
            MusicItem(1, "Bohemian Rhapsody", "Queen", "A Night at the Opera", "5:55"),
            MusicItem(2, "Blinding Lights", "The Weeknd", "After Hours", "3:20"),
            MusicItem(3, "Shape of You", "Ed Sheeran", "Divide", "3:53"),
            MusicItem(4, "Hotel California", "Eagles", "Hotel California", "6:30"),
            MusicItem(5, "Smells Like Teen Spirit", "Nirvana", "Nevermind", "5:01")
        )

        val adapter = MusicAdapter(musicList)
        binding.recyclerViewMusic.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewMusic.adapter = adapter

        binding.fabAdd.setOnClickListener {
            Toast.makeText(requireContext(), "Botón añadir pulsado", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}