package com.ubaydullayev.youmovies.ui.main.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.ubaydullayev.youmovies.core.adapter.search.SearchAdapter
import com.ubaydullayev.youmovies.databinding.ScreenSearchBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SearchScreen: Fragment() {

    private lateinit var binding: ScreenSearchBinding
    private lateinit var adapter: SearchAdapter

    private val viewModel: SearchViewModel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = ScreenSearchBinding.inflate(inflater,container,false)

        adapter
        return binding.root
    }
}