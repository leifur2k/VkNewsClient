package com.leif2k.vknewsclient.presentation.screen.favourites

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun FavouriteScreen(
    innerPadding: PaddingValues
) {
    Column(modifier = Modifier.padding(innerPadding)) {
        Text(text = "FavouriteScreen")
    }
}