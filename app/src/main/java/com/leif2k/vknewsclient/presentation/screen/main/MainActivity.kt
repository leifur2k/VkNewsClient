package com.leif2k.vknewsclient.presentation.screen.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.leif2k.vknewsclient.presentation.NewsFeedApplication
import com.leif2k.vknewsclient.presentation.ViewModelFactory
import com.leif2k.vknewsclient.domain.entity.AuthState
import com.leif2k.vknewsclient.presentation.getApplicationComponent
import com.leif2k.vknewsclient.presentation.screen.login.LoginScreen
import com.leif2k.vknewsclient.presentation.theme.VkNewsClientTheme
import javax.inject.Inject
import kotlin.getValue

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val component = getApplicationComponent()
            val viewModel: MainViewModel = viewModel(factory = component.getViewModelFactory())
            val authState = viewModel.authState.collectAsState(AuthState.Initial)

            VkNewsClientTheme {
                when (authState.value) {
                    is AuthState.Authorized -> {
                        AppMainScreen()
                    }

                    is AuthState.NotAuthorized -> {
                        LoginScreen(
                            onLoginClick = {
                                viewModel.performAuthResult()
                            }
                        )
                    }

                    else -> {

                    }
                }
            }

        }

    }
}