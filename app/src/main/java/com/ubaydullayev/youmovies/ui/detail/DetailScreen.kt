package com.ubaydullayev.youmovies.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import coil.load
import com.ubaydullayev.youmovies.R
import com.ubaydullayev.youmovies.core.adapter.detail.CastAdapter
import com.ubaydullayev.youmovies.core.adapter.detail.GenreAdapter
import com.ubaydullayev.youmovies.databinding.ScreenDetailBinding
import com.ubaydullayev.youmovies.ui.main.save.SaveViewModel
import com.ubaydullayev.youmovies.ui.main.save.SavedMoviesEntity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailScreen : Fragment() {

    private val binding by lazy { ScreenDetailBinding.inflate(layoutInflater) }
    private val viewModel by viewModels<DetailViewModel>()
    private val viewModelActors by viewModels<ActorsViewModel>()
    private val saveViewModel by viewModels<SaveViewModel>()
    private val detailViewModel: DetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val movieId = requireArguments().getInt("movie_id")

        detailViewModel.getMovieVideo(movieId)

        detailViewModel.movieVideoKey.observe(viewLifecycleOwner) { key ->
            binding.buttonPlayMovie.setOnClickListener {
                if (!key.isNullOrEmpty()) {
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.youtube.com/watch?v=$key")
                    )
                    startActivity(intent)
                } else {
                    Toast.makeText(requireContext(), "Video mavjud emas", Toast.LENGTH_SHORT).show()
                }
            }
        }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Orqaga qaytish tugmasi
        binding.icBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        // Movie ID olish
        val movieId = arguments?.getInt("movie_id") ?: return

        // API chaqirish
        viewModel.fetchMovieDetail(movieId)
        viewModelActors.fetchMovieCredits(movieId)

        // Adapters
        val genreAdapter = GenreAdapter()
        binding.genreDetailView.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )
        binding.genreDetailView.adapter = genreAdapter

        val castAdapter = CastAdapter()
        binding.castRcyDetail.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )
        binding.castRcyDetail.adapter = castAdapter

        // Movie ma’lumotlarini kuzatish
        viewModel.movieDetail.observe(viewLifecycleOwner) { movie ->
            movie?.let {
                binding.titleDetail.text = it.title
                binding.detailPic.load("https://image.tmdb.org/t/p/original${it.backdropPath}")
                binding.summerytxtDetail.text = it.overview
                binding.yearDetail.text = it.releaseDate?.substring(0, 4)
                binding.imdbDetail.text = "⭐ ${it.voteAverage}"

                genreAdapter.setData(it.genres)
            }
        }

        // Cast ma’lumotlarini kuzatish
        viewModelActors.movieCredits.observe(viewLifecycleOwner) { casts ->
            castAdapter.setData(casts)
        }

        // Saqlangan yoki yo‘qligini tekshirish
        saveViewModel.isSaved(movieId).observe(viewLifecycleOwner) { saved ->
            Log.d("SaveCheck", "Movie $movieId saved = $saved")
            binding.saveDetail.setImageResource(
                if (saved) R.drawable.full_detail_saved else R.drawable.detail_save
            )
        }

        // Save/Unsave bosilganda
        binding.saveDetail.setOnClickListener {
            val movie = viewModel.movieDetail.value ?: return@setOnClickListener
            val savedMovie = SavedMoviesEntity(
                id = movie.id,
                title = movie.title,
                posterPath = movie.posterPath,
                voteAverage = movie.voteAverage,
                releaseDate = movie.releaseDate,
                textOverride = movie.overview
            )
            val isSaved = saveViewModel.isSaved.value ?: false
            if (!isSaved) {
                saveViewModel.saveMovie(savedMovie)
            } else {
                saveViewModel.deleteMovie(savedMovie)
            }

            saveViewModel.isSaved(movie.id).value?.let { saved ->
                if (saved) {
                    Log.d("SaveAction", "Movie ${movie.id} deleted")
                    saveViewModel.deleteMovie(savedMovie)
                } else {
                    Log.d("SaveAction", "Movie ${movie.id} saved")
                    saveViewModel.saveMovie(savedMovie)
                }
            }
        }
    }
}


