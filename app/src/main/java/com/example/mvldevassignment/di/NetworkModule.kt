package com.example.mvldevassignment.di

import com.example.mvldevassignment.data.remote.aqi.AqiApi
import com.example.mvldevassignment.data.remote.geocoding.GeocodingApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import com.example.mvldevassignment.BuildConfig

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    @AqiRetrofit
    fun provideAqiRetrofit(): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://api.waqi.info/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideAqiApi(
        @AqiRetrofit retrofit: Retrofit
    ): AqiApi =
        retrofit.create(AqiApi::class.java)

    @Provides
    @Singleton
    @GeocodingRetrofit
    fun provideGeocodingRetrofit(): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://api.bigdatacloud.net/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideGeocodingApi(
        @GeocodingRetrofit retrofit: Retrofit
    ): GeocodingApiService =
        retrofit.create(GeocodingApiService::class.java)

    @Provides
    @Singleton
    @AqiToken
    fun provideAqiToken(): String {
        return BuildConfig.AQI_API_TOKEN
    }

    @Provides
    @Singleton
    @GeocodingApiKey
    fun provideGeocodingApiKey(): String {
        return BuildConfig.GEOCODING_API_KEY
    }
}