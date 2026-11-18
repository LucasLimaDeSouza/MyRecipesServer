package com.br.application.payloads.response

import com.google.gson.annotations.SerializedName

data class SimpleResponse(
    @SerializedName("success")
    val successful: Boolean,
    @SerializedName("message")
    val message: String,
)