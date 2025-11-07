package com.leif2k.vknewsclient.domain.usecase

import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.domain.entity.PostComment
import com.leif2k.vknewsclient.domain.repository.NewsFeedRepository
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class GetCommentsUseCase @Inject constructor(
    private val repository: NewsFeedRepository
) {

    operator fun invoke(feedPost: FeedPost): StateFlow<List<PostComment>> {
        return repository.getComments(feedPost)
    }
}