package com.leif2k.vknewsclient.data.model.pojo

import com.google.gson.annotations.SerializedName

data class GroupDto(

    @SerializedName("id")
    val id: Long,

    @SerializedName("name")
    val name: String,

    @SerializedName("photo_200")
    val imageUrl: String
)
