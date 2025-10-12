package com.leif2k.vknewsclient.presentation.screen.home

import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.domain.entity.PostComment

sealed class HomeScreenState {

    object Initial : HomeScreenState()

    data class Posts(val posts: List<FeedPost>) : HomeScreenState()

    data class Comments(val feedPost: FeedPost, val comments: List<PostComment>) : HomeScreenState()
}