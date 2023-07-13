package com.zero.rtpstreamer.di

import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import com.zero.rtpstreamer.sharedprefs.SharedPrefDelegate
import com.zero.rtpstreamer.remote.Api
import com.zero.rtpstreamer.remote.networkutils.NetworkClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RetrofitModule {

    @Singleton
    @Provides
    fun provideRetrofit(sharedPrefDelegate: SharedPrefDelegate) : Retrofit {
        //If need you can add network client helper by providing parameter

        val networkClient = NetworkClient.SafeApiClient(
            60L,
            60L,
            sharedPrefDelegate
        )
        return Retrofit.Builder()
            .baseUrl("BASE_URL") //Todo
            .addConverterFactory(GsonConverterFactory.create())
            .client(networkClient.getOkHttpClient())
            .addCallAdapterFactory(CoroutineCallAdapterFactory())
            .build()
    }

    @Singleton
    @Provides
    fun provideApiService(@Named("Home") retrofit: Retrofit) : Api {
        return retrofit.create(Api::class.java)
    }
}