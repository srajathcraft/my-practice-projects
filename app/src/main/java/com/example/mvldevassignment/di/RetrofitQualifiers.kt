package com.example.mvldevassignment.di

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AqiToken

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AqiRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GeocodingRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GeocodingApiKey