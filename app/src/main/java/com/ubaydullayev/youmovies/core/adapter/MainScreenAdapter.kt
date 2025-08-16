package com.ubaydullayev.youmovies.core.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.ubaydullayev.youmovies.ui.main.home.HomeScreen
import com.ubaydullayev.youmovies.ui.main.profile.ProfileScreen
import com.ubaydullayev.youmovies.ui.main.save.SaveScreen
import com.ubaydullayev.youmovies.ui.main.search.SearchScreen

class MainScreenAdapter(fm: FragmentManager,lc: Lifecycle): FragmentStateAdapter(fm,lc) {
    override fun createFragment(position: Int): Fragment {
        return when(position){
            0 -> HomeScreen()
            1 -> SaveScreen()
            2 -> SearchScreen()
            else -> ProfileScreen()
        }
    }

    override fun getItemCount(): Int {
        return 4
    }
}