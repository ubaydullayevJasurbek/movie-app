package com.ubaydullayev.youmovies.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.ubaydullayev.youmovies.R
import com.ubaydullayev.youmovies.core.adapter.MainScreenAdapter
import com.ubaydullayev.youmovies.databinding.ScreenMainBinding

class MainScreen : Fragment() {

    private var _binding: ScreenMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ScreenMainBinding.inflate(inflater, container, false)

        val adapter = MainScreenAdapter(childFragmentManager, lifecycle)
        binding.viewPager.adapter = adapter
        binding.viewPager.isUserInputEnabled = false
       binding.chipNavigationBottom.setItemSelected(R.id.home_btn)

        binding.chipNavigationBottom.setOnItemSelectedListener {
            when (it) {
                R.id.home_btn -> binding.viewPager.setCurrentItem(0, false)
                R.id.save_btn -> binding.viewPager.setCurrentItem(1, false)
                R.id.search_btn -> binding.viewPager.setCurrentItem(2, false)
                R.id.profile_btn -> binding.viewPager.setCurrentItem(3, false)
            }
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
