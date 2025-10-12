package com.leif2k.vknewsclient.presentation.screen.comments

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.domain.entity.PostComment

class CommentsViewModel(
    feedPost: FeedPost
) : ViewModel() {

    // Создаем LiveData as State. Это будет единый Стейт для экрана Комментариев
    private val _screenState = MutableLiveData<CommentsScreenState>(CommentsScreenState.Initial)
    val screenState: LiveData<CommentsScreenState> = _screenState


    // При создании объекта ViewModel будет вызван метод loadComments()
    init {
        loadComments(feedPost)
    }


    // Создает список комментариев и ложит его в стейт
    fun loadComments(feedPost: FeedPost) {
        val comments = mutableListOf<PostComment>().apply {
            repeat(10) {
                add(PostComment(id = it))
            }
        }
        _screenState.value = CommentsScreenState.Comments(
            feedPost = feedPost,
            comments = comments
        )
    }
}