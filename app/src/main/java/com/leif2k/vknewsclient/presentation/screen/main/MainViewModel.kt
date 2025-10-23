package com.leif2k.vknewsclient.presentation.screen.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.vk.id.VKID

class MainViewModel : ViewModel() {

    private val _authState = MutableLiveData<AuthState>(AuthState.Initial)
    val authState: LiveData<AuthState> = _authState

    init {
        performAuthResult()
    }

    fun performAuthResult() {
        _authState.value = if (VKID.instance.accessToken != null) AuthState.Authorized else AuthState.NotAuthorized
    }
}