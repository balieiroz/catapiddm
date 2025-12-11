package com.otavio.catapiddm.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://api.thecatapi.com/v1/"

    lateinit var api: CatApiService
        private set

    fun init() {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        api = retrofit.create(CatApiService::class.java)
    }
}
