package com.leif2k.vknewsclient.presentation.screen.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.leif2k.vknewsclient.presentation.screen.main.MainViewModel
import com.vk.id.VKID

@Composable
fun ProfileScreen(
    innerPadding: PaddingValues
) {
    val viewModel: ProfileViewModel = viewModel()

    Column(
        modifier = Modifier
            .padding(innerPadding)
    ) {
        Text(text = "ProfileScreen")
        Button(
            onClick = {
                viewModel.logout()
            }
        ) {
            Text(text = "Logout")
        }
    }
}