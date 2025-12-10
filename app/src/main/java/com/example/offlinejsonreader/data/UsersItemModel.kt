package com.example.offlinejsonreader.data

import kotlinx.serialization.Serializable

@Serializable
data class UsersItemModel(
    val id: Int? = 0,
    val name: String? = ""
)

