package com.leif2k.vknewsclient.presentation.screen.comments

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leif2k.vknewsclient.data.repository.NewsFeedRepository
import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.domain.entity.PostComment
import kotlinx.coroutines.launch

class CommentsViewModel(
    feedPost: FeedPost
) : ViewModel() {

    val repository = NewsFeedRepository()


    private val _screenState = MutableLiveData<CommentsScreenState>(CommentsScreenState.Initial)
    val screenState: LiveData<CommentsScreenState> = _screenState


    init {
        loadComments(feedPost)
    }


    private fun loadComments(feedPost: FeedPost) {
        viewModelScope.launch {
            val comments = repository.getComments(feedPost)
            _screenState.value = CommentsScreenState.Comments(
                feedPost = feedPost,
                comments = comments
            )
        }
    }

}