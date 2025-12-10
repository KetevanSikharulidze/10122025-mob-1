package com.example.a10122025_mob_1

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://api.chucknorris.io/"


    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Use Gson to convert JSON
            .build()
    }

    val apiService: ServiceApi by lazy {
        retrofit.create(ServiceApi::class.java)
    }
}