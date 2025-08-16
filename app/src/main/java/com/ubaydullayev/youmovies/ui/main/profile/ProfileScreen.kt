package com.ubaydullayev.youmovies.ui.main.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.ubaydullayev.youmovies.databinding.ScreenProfileBinding

class ProfileScreen: Fragment() {

    private val binding by lazy { ScreenProfileBinding.inflate(layoutInflater) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return binding.root
    }
}