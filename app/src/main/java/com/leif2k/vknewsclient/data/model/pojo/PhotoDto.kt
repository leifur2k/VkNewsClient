package com.leif2k.vknewsclient.data.model.pojo

import com.google.gson.annotations.SerializedName

data class PhotoDto(

    @SerializedName("sizes")
    val photoUrls: List<PhotoUrlDto>
)
