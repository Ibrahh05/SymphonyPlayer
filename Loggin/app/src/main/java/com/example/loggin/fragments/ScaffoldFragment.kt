package com.example.loggin.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.core.view.GravityCompat
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import com.example.loggin.R
import com.example.loggin.databinding.FragmentScaffoldBinding

class ScaffoldFragment : Fragment() {

    private var _binding: FragmentScaffoldBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScaffoldBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Infla los botones de la barra superior (Lupa y Ordenar)
        binding.topAppBar.inflateMenu(R.menu.top_app_bar_menu)

        // Abrir el menú lateral al pulsar el botón hamburguesa
        binding.topAppBar.setNavigationOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }

        // Cargar TabFragment por defecto en la parte central
        if (savedInstanceState == null) {
            loadChildFragment(TabFragment())
        }

        // 1. Manejo del menú inferior (BottomNavigationView)
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.tabFragment -> {
                    showSearchAndSortOptions(true)
                    loadChildFragment(TabFragment())
                    true
                }
                R.id.contactFragment -> {
                    showSearchAndSortOptions(false)
                    loadChildFragment(ContactFragment())
                    true
                }
                R.id.preferencesFragment -> {
                    showSearchAndSortOptions(false)
                    loadChildFragment(PreferencesFragment())
                    true
                }
                else -> false
            }
        }

        // 2. Manejo del menú lateral (DrawerMenu)
        binding.navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.tabFragment -> {
                    binding.bottomNavigation.selectedItemId = R.id.tabFragment
                }
                R.id.contactFragment -> {
                    binding.bottomNavigation.selectedItemId = R.id.contactFragment
                }
                R.id.preferencesFragment -> {
                    binding.bottomNavigation.selectedItemId = R.id.preferencesFragment
                }
                R.id.nav_logout -> {
                    // Acción de Cerrar Sesión: regresa al Login
                    Toast.makeText(requireContext(), "Sesión cerrada", Toast.LENGTH_SHORT).show()
                    requireView().findNavController().navigate(R.id.action_scaffoldFragment_to_logginFragment)
                }
            }
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // 3. Escuchar clics de la Lupa y Ordenar arriba
        binding.topAppBar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_search -> {
                    Toast.makeText(requireContext(), "Buscar pulsado", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.action_sort -> {
                    Toast.makeText(requireContext(), "Ordenar pulsado", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }

    private fun loadChildFragment(fragment: Fragment) {
        childFragmentManager.beginTransaction()
            .replace(R.id.scaffoldContent, fragment)
            .commit()
    }

    private fun showSearchAndSortOptions(visible: Boolean) {
        binding.topAppBar.menu.findItem(R.id.action_search)?.isVisible = visible
        binding.topAppBar.menu.findItem(R.id.action_sort)?.isVisible = visible
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}