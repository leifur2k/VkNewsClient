package com.leif2k.vknewsclient.presentation.screen.comments

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentsTopBar(
    postId: Int,
    onBackClick: () -> Unit
) {
    TopAppBar(
        //modifier = Modifier.border(1.dp, Color.Red),
        title = {
            Text(text = "Comments for FeedPost Id: $postId")
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null
                )
            }
        }
    )
}