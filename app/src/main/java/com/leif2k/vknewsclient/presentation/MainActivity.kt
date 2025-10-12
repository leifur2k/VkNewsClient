package com.leif2k.vknewsclient.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.leif2k.vknewsclient.presentation.theme.VkNewsClientTheme
import com.leif2k.vknewsclient.presentation.screen.main.AppMainScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            VkNewsClientTheme {
                AppMainScreen()
            }
        }

    }

}