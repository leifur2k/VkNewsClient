package com.leif2k.vknewsclient.data.repository

import android.util.Log
import com.leif2k.vknewsclient.data.mapper.NewsFeedMapper
import com.leif2k.vknewsclient.data.remote.ApiFactory
import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.domain.entity.PostComment
import com.leif2k.vknewsclient.domain.entity.StatisticItem
import com.leif2k.vknewsclient.domain.entity.StatisticType
import com.vk.id.AccessToken
import com.vk.id.VKID
import com.vk.id.refresh.VKIDRefreshTokenCallback
import com.vk.id.refresh.VKIDRefreshTokenFail

class NewsFeedRepository() {

    private val apiService = ApiFactory.apiService
    private val mapper = NewsFeedMapper()

    private val _feedPosts = mutableListOf<FeedPost>()
    val feedPosts: List<FeedPost>
        get() = _feedPosts.toList()

    private var nextFrom: String? = null


    suspend fun loadNewsFeed(): List<FeedPost> {
        val startFrom = nextFrom
        val token = getValidAccessToken()

        if (startFrom == null && feedPosts.isNotEmpty()) return feedPosts

        val response = if (startFrom == null) {
            apiService.loadNewsFeed(token)
        } else {
            apiService.loadNewsFeed(token, startFrom)
        }

        nextFrom = response.newsFeedContent.nextFrom
        val feedPostList = mapper.mapResponseToPosts(response)
        _feedPosts.addAll(feedPostList)
        return feedPosts
    }


    suspend fun deletePost(feedPost: FeedPost) {
        apiService.ignorePost(
            accessToken = getValidAccessToken(),
            ownerId = feedPost.communityId,
            postId = feedPost.id
        )
        _feedPosts.remove(feedPost)
    }


    suspend fun getComments(feedPost: FeedPost): List<PostComment> {
        val comments = apiService.getComments(
            accessToken = getValidAccessToken(),
            ownerId = feedPost.communityId,
            postId = feedPost.id
        )
        return mapper.mapResponseToComments(comments)
    }



    suspend fun changeLikeStatus(feedPost: FeedPost) {
        val response = if (feedPost.isLiked) {
            apiService.deleteLike(
                token = getValidAccessToken(),
                ownerId = feedPost.communityId,
                postId = feedPost.id
            )
        } else {
            apiService.addLike(
                token = getValidAccessToken(),
                ownerId = feedPost.communityId,
                postId = feedPost.id
            )
        }
        val newLikesCount = response.likes.count
        val newStatistics = feedPost.statistics.toMutableList().apply {
            removeIf { it.type == StatisticType.LIKES }
            add(StatisticItem(type = StatisticType.LIKES, newLikesCount))
        }
        val newPost = feedPost.copy(statistics = newStatistics, isLiked = !feedPost.isLiked)
        val postIndex = _feedPosts.indexOf(feedPost)
        _feedPosts[postIndex] = newPost
    }


    private suspend fun getValidAccessToken(): String {
        val currentAccessToken = VKID.instance.accessToken
        var newToken = ""

        if (currentAccessToken == null) {
            throw NullPointerException("data/NewsFeedRepository/currentAccessToken is null")
        }

        if (System.currentTimeMillis() < currentAccessToken.expireTime) {
            return currentAccessToken.token
        }

        VKID.instance.refreshToken(
            callback = object : VKIDRefreshTokenCallback {
                override fun onSuccess(token: AccessToken) {
                    newToken = token.token
                    Log.d("my_log", "data/NewsFeedRepository/Токен пользователя Обновлен")
                    Log.d("my_log", token.token)
                }

                override fun onFail(fail: VKIDRefreshTokenFail) {
                    Log.d("my_log", "data/NewsFeedRepository/Токен пользователя НЕ Обновлен")
                    Log.d("my_log", fail.description)
                }
            }
        )

        if (newToken.isNotEmpty()) {
            return newToken
        } else {
            throw IllegalArgumentException("data/NewsFeedRepository/newToken is Empty")
        }
    }
}
