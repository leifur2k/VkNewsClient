package com.leif2k.vknewsclient.presentation.screen.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.presentation.getApplicationComponent
import com.leif2k.vknewsclient.presentation.screen.newsfeed.FeedPostsScreen
import com.leif2k.vknewsclient.presentation.screen.newsfeed.NewsFeedScreenState
import com.leif2k.vknewsclient.presentation.screen.newsfeed.NewsFeedViewModel

@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    onCommentClickListener: (FeedPost) -> Unit
) {
    val component = getApplicationComponent()
    val viewModel: NewsFeedViewModel = viewModel(factory = component.getViewModelFactory())
    val screenState = viewModel.screenState.collectAsState(NewsFeedScreenState.Initial)

    NewsFeedScreenContent(
        innerPadding = innerPadding,
        viewModel = viewModel,
        screenState = screenState,
        onCommentClickListener = onCommentClickListener
    )

}

@Composable
private fun NewsFeedScreenContent(
    innerPadding: PaddingValues,
    viewModel: NewsFeedViewModel,
    screenState: State<NewsFeedScreenState>,
    onCommentClickListener: (FeedPost) -> Unit
) {
    when (val currentState = screenState.value) {
        is NewsFeedScreenState.Posts -> {
            FeedPostsScreen(
                viewModel = viewModel,
                innerPadding = innerPadding,
                posts = currentState.posts,
                onCommentClickListener = onCommentClickListener,
                nextDataIsLoading = currentState.nextDataIsLoading
            )
        }

        NewsFeedScreenState.Initial -> {

        }

        NewsFeedScreenState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}