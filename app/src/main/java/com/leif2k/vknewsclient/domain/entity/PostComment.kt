package com.leif2k.vknewsclient.domain.entity

import com.leif2k.vknewsclient.R

data class PostComment(
    val id: Long,
    val authorName: String,
    val authorAvatarUrl: String,
    val commentText: String,
    val publicationDate: String
)