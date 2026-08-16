package com.example.mvldevassignment.di

import com.example.mvldevassignment.data.repository.BookingRepositoryImpl
import com.example.mvldevassignment.data.repository.DeviceLocationProviderImpl
import com.example.mvldevassignment.data.repository.HistoryRepositoryImpl
import com.example.mvldevassignment.data.repository.LocationRepositoryImpl
import com.example.mvldevassignment.domain.repository.BookingRepository
import com.example.mvldevassignment.domain.repository.DeviceLocationProvider
import com.example.mvldevassignment.domain.repository.HistoryRepository
import com.example.mvldevassignment.domain.repository.LocationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindHistoryRepository(
        impl: HistoryRepositoryImpl
    ): HistoryRepository

    @Binds
    @Singleton
    abstract fun bindBookingRepository(
        implementation: BookingRepositoryImpl
    ): BookingRepository

    @Binds
    @Singleton
    abstract fun bindLocationRepository(
        implementation: LocationRepositoryImpl
    ): LocationRepository

    @Binds
    abstract fun bindDeviceLocationProvider(
        implementation: DeviceLocationProviderImpl
    ): DeviceLocationProvider
}