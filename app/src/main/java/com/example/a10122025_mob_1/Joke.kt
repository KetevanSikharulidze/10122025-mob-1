package com.example.a10122025_mob_1

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Joke(
    // We don't need 'categories' so we can omit it, or include it as List<String>?
    // Assuming you want the main parts:

    @SerializedName("id")
    val id: String,

    @SerializedName("icon_url")
    val iconUrl: String,

    @SerializedName("url")
    val url: String,

    @SerializedName("value")
    val value: String, // This holds the actual joke text

    @SerializedName("created_at")
    val createdAt: String, // You could convert this to a proper Date object later if needed

    @SerializedName("updated_at")
    val updatedAt: String,

    @SerializedName("categories")
    val categories: List<String> = emptyList() // The JSON array is empty []
)