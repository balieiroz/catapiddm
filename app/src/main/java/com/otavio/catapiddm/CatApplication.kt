package com.otavio.catapiddm

import android.app.Application
import com.otavio.catapiddm.data.api.RetrofitClient

class CatApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Inicializa o Retrofit para toda a aplicação
        RetrofitClient.init()


    }
}

