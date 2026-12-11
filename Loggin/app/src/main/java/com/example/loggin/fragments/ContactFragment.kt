package com.example.loggin.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.loggin.databinding.FragmentContactBinding

class ContactFragment : Fragment() {

    private var _binding: FragmentContactBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContactBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Llamada -> Intent ACTION_DIAL
        binding.btnCall.setOnClickListener {
            try {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = Uri.parse("tel:+34123456789")
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "No se pudo realizar la llamada", Toast.LENGTH_SHORT).show()
            }
        }

        // 2. WhatsApp -> Intent ACTION_VIEW
        binding.btnWhatsApp.setOnClickListener {
            try {
                val url = "https://wa.me/34123456789"
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse(url)
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "WhatsApp no está instalado", Toast.LENGTH_SHORT).show()
            }
        }

        // 3. Email -> Intent ACTION_SENDTO
        binding.btnEmail.setOnClickListener {
            try {
                val intent = Intent(Intent.ACTION_SENDTO)
                intent.data = Uri.parse("mailto:info@symphonyplayer.com")
                intent.putExtra(Intent.EXTRA_SUBJECT, "Consulta desde la app")
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "No hay app de correo instalada", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}