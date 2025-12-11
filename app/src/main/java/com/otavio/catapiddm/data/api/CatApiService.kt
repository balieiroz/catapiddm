package com.otavio.catapiddm.data.api

import com.otavio.catapiddm.data.model.CatImage
import retrofit2.http.GET
import retrofit2.http.Query

interface CatApiService {

    @GET("images/search")
    suspend fun getCats(
        @Query("limit") limit: Int = 15
    ): List<CatImage>

}
