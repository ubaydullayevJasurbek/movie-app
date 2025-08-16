package com.ubaydullayev.youmovies.core.models

abstract class BaseModel {

    companion object {

        const val TYPE_IMAGE_SLIDER = 0
        const val TYPE_TRENDING = 1
        const val TYPE_NOW_PLAYING = 2
        const val TYPE_UPCOMING = 3


    }

    abstract fun getType(): Int
}