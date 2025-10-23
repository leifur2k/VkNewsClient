package com.leif2k.vknewsclient.presentation.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vk.id.VKID
import com.vk.id.logout.VKIDLogoutCallback
import com.vk.id.logout.VKIDLogoutFail
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    fun logout() {
        viewModelScope.launch {
            VKID.instance.logout(
                callback = object : VKIDLogoutCallback {
                    override fun onSuccess() {
                        TODO("Not yet implemented")
                    }

                    override fun onFail(fail: VKIDLogoutFail) {
                        TODO("Not yet implemented")
                    }

                }

            )
        }
    }
}