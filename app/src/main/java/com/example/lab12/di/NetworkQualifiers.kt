package com.example.lab12.di

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainApiOkHttp

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AnalyticsApiOkHttp

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainApiRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AnalyticsApiRetrofit
