package com.example.a10122025_mob_1

import DataModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("jokes/random")
    suspend fun getJokes(): Response<DataModel>
}