package com.otavio.catapiddm.data.repository

import com.otavio.catapiddm.data.api.RetrofitClient

class CatRepository {

    suspend fun loadCats() = RetrofitClient.api.getCats()

}
