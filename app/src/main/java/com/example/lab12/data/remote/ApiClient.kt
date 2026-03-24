package com.example.lab12.data.remote

import com.example.lab12.di.MainApiOkHttp
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiClient @AssistedInject constructor(
    @Assisted private val baseUrl: String,
    @MainApiOkHttp private val okHttpClient: OkHttpClient
) {

    fun createRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @AssistedFactory
    interface Factory {
        fun create(baseUrl: String): ApiClient
    }
}
