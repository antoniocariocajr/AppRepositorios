package com.example.apprepositorios

import com.google.gson.annotations.SerializedName

data class Repo(
    val name: String,
    val description: String?,
    @SerializedName("stargazers_count")
    val stars: Int,
    val owner: Owner,
    @SerializedName("html_url")
    val htmlUrl: String
)

data class Owner(
    @SerializedName("avatar_url")
    val avatarUrl: String
)