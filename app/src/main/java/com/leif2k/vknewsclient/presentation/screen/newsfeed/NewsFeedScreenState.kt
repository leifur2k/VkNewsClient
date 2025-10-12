package com.leif2k.vknewsclient.presentation.screen.newsfeed

import com.leif2k.vknewsclient.domain.entity.FeedPost

sealed class NewsFeedScreenState {

    object Initial : NewsFeedScreenState()

    data class Posts(
        val posts: List<FeedPost>
    ) : NewsFeedScreenState()
}