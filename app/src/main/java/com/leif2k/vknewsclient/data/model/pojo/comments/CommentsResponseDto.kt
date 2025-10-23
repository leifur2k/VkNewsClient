package com.leif2k.vknewsclient.data.model.pojo.comments

import com.google.gson.annotations.SerializedName

data class CommentsResponseDto(
    @SerializedName("response")
    val content: CommentsContentDto
)
