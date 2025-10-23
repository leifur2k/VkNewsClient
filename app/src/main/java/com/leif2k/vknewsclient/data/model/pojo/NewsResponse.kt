package com.leif2k.vknewsclient.data.model.pojo

import com.google.gson.annotations.SerializedName

data class NewsResponse(

    @SerializedName("results")
    val newsList: List<NewsItem>,

    @SerializedName("nextPage")
    val nextPage: String
)