package com.leif2k.vknewsclient.data.model.pojo

import com.google.gson.annotations.SerializedName

data class NewsFeedResponseDto(

    @SerializedName("response")
    val newsFeedContent: NewsFeedContentDto
)
