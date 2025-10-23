package com.leif2k.vknewsclient.presentation.screen.newsfeed

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leif2k.vknewsclient.data.mapper.NewsFeedMapper
import com.leif2k.vknewsclient.data.remote.ApiFactory
import com.leif2k.vknewsclient.data.repository.NewsFeedRepository
import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.domain.entity.StatisticItem
import com.vk.id.AccessToken
import com.vk.id.VKID
import com.vk.id.refresh.VKIDRefreshTokenCallback
import com.vk.id.refresh.VKIDRefreshTokenFail
import kotlinx.coroutines.launch

class NewsFeedViewModel : ViewModel() {

    val repository = NewsFeedRepository()

    private val _screenState = MutableLiveData<NewsFeedScreenState>(NewsFeedScreenState.Initial)
    val screenState: LiveData<NewsFeedScreenState> = _screenState


    init {
        _screenState.value = NewsFeedScreenState.Loading
        loadNewsFeed()
    }


    private fun loadNewsFeed() {
        viewModelScope.launch {
            val feedPostList = repository.loadNewsFeed()
            _screenState.value = NewsFeedScreenState.Posts(posts = feedPostList)

        }

    }


    fun loadNextNewsFeed() {
        _screenState.value = NewsFeedScreenState.Posts(
            posts = repository.feedPosts,
            nextDataIsLoading = true
        )
        loadNewsFeed()
    }


    fun changeLikeStatus(feedPost: FeedPost) {
        viewModelScope.launch {
            repository.changeLikeStatus(feedPost)
            _screenState.value = NewsFeedScreenState.Posts(posts = repository.feedPosts)
        }
    }


    // Метод удаляет пост из списка
    fun remove(feedPost: FeedPost) {
        viewModelScope.launch {
            repository.deletePost(feedPost)
            _screenState.value = NewsFeedScreenState.Posts(posts = repository.feedPosts)
        }
    }
}


