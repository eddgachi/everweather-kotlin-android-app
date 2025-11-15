package com.example.everweather.di

import android.content.Context
import com.example.everweather.data.service.LocationService
import com.example.everweather.data.service.LocationServiceImpl
import com.example.everweather.data.source.LocalDataSource
import com.example.everweather.data.source.RemoteDataSource
import com.example.everweather.data.source.local.LocalDataSourceImpl
import com.example.everweather.data.source.local.WeatherDatabase
import com.example.everweather.data.source.remote.RemoteDataSourceImpl
import com.example.everweather.data.source.remote.WeatherApi
import com.example.everweather.data.repository.WeatherRepository
import com.example.everweather.data.repository.WeatherRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideWeatherDatabase(@ApplicationContext context: Context): WeatherDatabase {
        return androidx.room.Room.databaseBuilder(
            context,
            WeatherDatabase::class.java,
            WeatherDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideLocalDataSource(database: WeatherDatabase): LocalDataSource {
        return LocalDataSourceImpl(database.weatherDao())
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideWeatherApi(okHttpClient: OkHttpClient): WeatherApi {
        return Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/") // Use string directly
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRemoteDataSource(weatherApi: WeatherApi): RemoteDataSource {
        return RemoteDataSourceImpl(weatherApi)
    }

    @Provides
    @Singleton
    fun provideLocationService(@ApplicationContext context: Context): LocationService {
        return LocationServiceImpl(context)
    }

    @Provides
    @Singleton
    fun provideWeatherRepository(
        localDataSource: LocalDataSource,
        remoteDataSource: RemoteDataSource,
        locationService: LocationService
    ): WeatherRepository {
        return WeatherRepositoryImpl(localDataSource, remoteDataSource, locationService)
    }
}