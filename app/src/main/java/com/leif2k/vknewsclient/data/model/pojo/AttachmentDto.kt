package com.leif2k.vknewsclient.data.model.pojo

import com.google.gson.annotations.SerializedName

data class AttachmentDto(

    @SerializedName("photo")
    val photo: PhotoDto?
)
