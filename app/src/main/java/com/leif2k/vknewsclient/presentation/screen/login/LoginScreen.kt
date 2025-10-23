package com.leif2k.vknewsclient.presentation.screen.login

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.leif2k.vknewsclient.R
import com.leif2k.vknewsclient.presentation.screen.main.MainActivity
import com.vk.id.AccessToken
import com.vk.id.VKID
import com.vk.id.VKIDAuthFail
import com.vk.id.auth.VKIDAuthUiParams
import com.vk.id.logout.VKIDLogoutCallback
import com.vk.id.logout.VKIDLogoutFail
import com.vk.id.onetap.compose.onetap.OneTap

@Composable
fun LoginScreen(
    onLoginClick: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.wrapContentHeight(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    modifier = Modifier.size(100.dp),
                    painter = painterResource(id = R.drawable.vk_logo),
                    contentDescription = null
                )

                Spacer(modifier = Modifier.height(100.dp))

                OneTap(
                    modifier = Modifier
                        .padding(horizontal = 24.dp),

                    // Callback-метод, который вызывается при успешной авторизации
                    onAuth = { oAuth, token ->
                        Log.d("my_log", "token: ${token.token}")
                        // Здесь можем использовать Токен
                        onLoginClick()
                    },

                    // Callback-метод, который вызывается при неуспешной авторизации
                    onFail = { oAuth, fail ->
                        when (fail) {
                            is VKIDAuthFail.Canceled -> {
                                Log.d("my_log", fail.description)
                            }

                            is VKIDAuthFail.FailedApiCall -> {
                                Log.d("my_log", fail.description)
                            }

                            is VKIDAuthFail.FailedOAuthState -> {
                                Log.d("my_log", fail.description)
                            }

                            is VKIDAuthFail.FailedRedirectActivity -> {
                                Log.d("my_log", fail.description)
                            }

                            is VKIDAuthFail.NoBrowserAvailable -> {
                                Log.d("my_log", fail.description)
                            }

                            else -> {
                                Log.d("my_log", "fail == null")
                            }
                        }
                    },

                    // Параметр, через который в конфигурацию OneTap передаются доступы.
                    // Используется для получения данных пользователя.
                    authParams = VKIDAuthUiParams {
                        scopes = setOf("wall", "friends")
                    }

                )
            }
        }
    }
}
