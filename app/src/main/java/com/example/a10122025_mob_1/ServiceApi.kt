package com.example.a10122025_mob_1

import retrofit2.http.GET

interface ServiceApi {

    @GET("jokes/random")
    suspend fun getRandomJoke(): Joke

}