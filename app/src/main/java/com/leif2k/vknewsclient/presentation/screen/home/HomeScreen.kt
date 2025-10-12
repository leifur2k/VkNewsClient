package com.leif2k.vknewsclient.presentation.screen.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.presentation.screen.newsfeed.FeedPostsScreen
import com.leif2k.vknewsclient.presentation.screen.newsfeed.NewsFeedScreenState
import com.leif2k.vknewsclient.presentation.screen.newsfeed.NewsFeedViewModel

@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    onCommentClickListener: (FeedPost) -> Unit
) {
    val viewModel: NewsFeedViewModel = viewModel()
    val screenState = viewModel.screenState.observeAsState(NewsFeedScreenState.Initial)

    when (val currentState = screenState.value) {
        is NewsFeedScreenState.Posts -> {
            FeedPostsScreen(
                viewModel = viewModel,
                innerPadding = innerPadding,
                posts = currentState.posts,
                onCommentClickListener = onCommentClickListener
            )
        }

        NewsFeedScreenState.Initial -> {

        }
    }
}