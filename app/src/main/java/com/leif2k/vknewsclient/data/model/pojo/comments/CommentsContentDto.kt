package com.leif2k.vknewsclient.data.model.pojo.comments

import com.google.gson.annotations.SerializedName

data class CommentsContentDto(
    @SerializedName("items")
    val comments: List<CommentDto>,

    @SerializedName("profiles")
    val profiles: List<ProfileDto>
)