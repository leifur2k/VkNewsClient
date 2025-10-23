package com.leif2k.vknewsclient.data.model.pojo

import com.google.gson.annotations.SerializedName

data class NewsFeedContentDto(
    @SerializedName("items")
    val posts: List<PostDto>,

    @SerializedName("groups")
    val groups: List<GroupDto>,

    @SerializedName("next_from")
    val nextFrom: String?
)
