@file:Suppress("UNUSED_EXPRESSION")

package com.ubaydullayev.youmovies.core.di

import androidx.lifecycle.MutableLiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

inline fun <S, reified E> viewModelSetter(
    successLiveData: MutableLiveData<S>,
    errorLiveData: MutableLiveData<E>,
    crossinline data: suspend () -> ResultWrapper<S?, E>
) {
    CoroutineScope(Dispatchers.IO).launch {
        val apiData = data.invoke()
        when (apiData) {
            is ResultWrapper.ErrorResponse -> errorLiveData.postValue(apiData.error)
            is ResultWrapper.NetworkError -> null
            is ResultWrapper.Success -> successLiveData.postValue(apiData.response)
        }
    }
}