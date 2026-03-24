package com.example.lab12.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.Cache
import okhttp3.CacheControl
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object BuildTypeNetworkModule {

    @Provides
    @Singleton
    fun provideHttpCache(@ApplicationContext context: Context): Cache {
        return Cache(context.cacheDir, 10L * 1024L * 1024L)
    }

    @Provides
    @Singleton
    fun provideCacheControlInterceptor(): Interceptor {
        return Interceptor { chain ->
            val cacheControl = CacheControl.Builder()
                .maxAge(5, TimeUnit.MINUTES)
                .build()
            val request = chain.request().newBuilder()
                .cacheControl(cacheControl)
                .build()
            chain.proceed(request)
        }
    }

    @Provides
    @Singleton
    @MainApiOkHttp
    fun provideMainApiOkHttpClient(
        cache: Cache,
        cacheControlInterceptor: Interceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .cache(cache)
            .addInterceptor(cacheControlInterceptor)
            .build()
    }

    @Provides
    @Singleton
    @AnalyticsApiOkHttp
    fun provideAnalyticsOkHttpClient(
        cache: Cache,
        cacheControlInterceptor: Interceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .cache(cache)
            .addInterceptor(cacheControlInterceptor)
            .build()
    }
}
