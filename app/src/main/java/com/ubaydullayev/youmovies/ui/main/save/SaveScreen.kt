package com.ubaydullayev.youmovies.ui.main.save

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.ubaydullayev.youmovies.core.adapter.detail.SavedMovieAdapter
import com.ubaydullayev.youmovies.databinding.ScreenSaveBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SaveScreen : Fragment() {

    private val binding by lazy { ScreenSaveBinding.inflate(layoutInflater) }
    private val adapter = SavedMovieAdapter()
    private val viewModel by viewModels<SaveViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = binding.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // RecyclerView sozlash
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        // Saqlangan filmlarni kuzatish
        viewModel.savedMovies.observe(viewLifecycleOwner) { movies ->
            if (movies.isNullOrEmpty()) {
                binding.recyclerView.visibility = View.GONE
                binding.emptyView.visibility = View.VISIBLE
            } else {
                binding.recyclerView.visibility = View.VISIBLE
                binding.emptyView.visibility = View.GONE
                adapter.submitList(movies) // Adapterga listni yuborish
            }
        }
    }
}
