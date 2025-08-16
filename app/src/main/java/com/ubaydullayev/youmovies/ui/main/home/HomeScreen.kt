package com.ubaydullayev.youmovies.ui.main.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.R.*
import androidx.navigation.fragment.findNavController
import com.denzcoskun.imageslider.ImageSlider
import com.ubaydullayev.youmovies.R
import com.ubaydullayev.youmovies.core.adapter.MultiAdapter
import com.ubaydullayev.youmovies.core.models.BaseModel
import com.ubaydullayev.youmovies.databinding.ScreenHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class HomeScreen : Fragment() {

    private val binding by lazy {
        ScreenHomeBinding.inflate(layoutInflater)
    }
    private val adapter by lazy { MultiAdapter() }
    private val viewModel by viewModels<HomeViewModel>()
    private val baseData = ArrayList<BaseModel>()

    private var one = false
    private var two = false
    private var three = false
    private var four = false


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return binding.root
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding.rootRecyclerView.adapter = adapter
        viewModel.getTrending()
        viewModel.getNowPlaying()
        viewModel.getNowUpcoming()
        viewModel.getImageSlider()

        loadActions()

        observe()
    }

    private fun loadActions() {
        adapter.onClickSlider = { movieId ->
            val bundle = Bundle().apply {
                putInt("movie_id", movieId)
            }
            findNavController().navigate(
                com.ubaydullayev.youmovies.R.id.action_homeScreen_to_detailScreen,
                bundle
            )

        }

        adapter.onClickTrending = {
            adapter.onClickTrending = { movieId ->
                val bundle = Bundle().apply {
                    putInt("movie_id", movieId)
                }
                findNavController().navigate(
                    com.ubaydullayev.youmovies.R.id.action_homeScreen_to_detailScreen,
                    bundle
                )
            }
        }
        adapter.onClickNowPlaying = { movieId ->
            val bundle = Bundle().apply {
                putInt("movie_id", movieId)
            }
            findNavController().navigate(
                com.ubaydullayev.youmovies.R.id.action_homeScreen_to_detailScreen,
                bundle
            )

        }
        adapter.onClickUpcoming = { movieId ->
            val bundle = Bundle().apply {
                putInt("movie_id", movieId)
            }
            findNavController().navigate(
                com.ubaydullayev.youmovies.R.id.action_homeScreen_to_detailScreen,
                bundle
            )

        }
    }

    fun setDataToAdapter() {
        if (one && two && three && four) {
            adapter.setData(baseData)
        }
    }

    private fun observe() {
        viewModel.successTrending.observe(this) {
            baseData.add(it)
            one = true
            setDataToAdapter()
        }

        viewModel.successNowPlaying.observe(this) {
            baseData.add(it)
            two = true
            setDataToAdapter()
        }

        viewModel.successUpcoming.observe(this) {
            baseData.add(it)
            three = true
            setDataToAdapter()
        }

        viewModel.successImageSlider.observe(this) {
            baseData.add(it)
            four = true
            setDataToAdapter()

        }
    }
}