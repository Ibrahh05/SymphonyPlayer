package com.example.loggin.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.findNavController
import com.example.loggin.R
import com.example.loggin.databinding.FragmentRecuperarContrasenaBinding
import com.example.loggin.viewmodels.RecuperarContrasenaUiEvent
import com.example.loggin.viewmodels.RecuperarContrasenaViewModel
import kotlinx.coroutines.launch

class RecuperarContrasenaFragment : Fragment() {

    private var _binding: FragmentRecuperarContrasenaBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RecuperarContrasenaViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecuperarContrasenaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.uiState.collect { state ->
                        binding.tilEmailRecuperar.error = state.emailError?.let { getString(it) }
                        binding.btnEnviar.isEnabled = state.isEnviarEnabled && !state.isLoading
                    }
                }

                launch {
                    viewModel.uiEvent.collect { event ->
                        when (event) {
                            is RecuperarContrasenaUiEvent.NavigateBackToLogin -> {
                                Toast.makeText(requireContext(), getString(R.string.recuperacion_enviada), Toast.LENGTH_SHORT).show()
                                view.findNavController().navigateUp()
                            }
                            is RecuperarContrasenaUiEvent.ShowError -> {
                                Toast.makeText(requireContext(), getString(event.messageResId), Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
            }
        }

        binding.emailRecuperar.doOnTextChanged { text, _, _, _ ->
            viewModel.onEmailChanged(text.toString())
        }

        binding.btnEnviar.setOnClickListener {
            viewModel.onEnviarClicked()
        }

        binding.btnVolverRecuperar.setOnClickListener {
            view.findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
