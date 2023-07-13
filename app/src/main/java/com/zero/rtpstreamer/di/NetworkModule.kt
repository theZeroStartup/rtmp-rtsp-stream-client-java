package com.zero.rtpstreamer.di

import android.content.SharedPreferences
import com.zero.rtpstreamer.remote.NetworkCallImpl
import com.zero.rtpstreamer.remote.repository.NetworkCallDelegate
import com.zero.rtpstreamer.remote.repository.NetworkCallDelegateImpl
import com.zero.rtpstreamer.remote.repository.NetworkCallsRepository
import com.zero.rtpstreamer.remote.Api
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Provides
    @Singleton
    fun providesNetworkCallImpl(api: Api): NetworkCallImpl {
        return NetworkCallImpl(api)
    }

    @Provides
    @Singleton
    fun provideNetworkCallDelegate(sharedPreference: SharedPreferences, networkCallImpl: NetworkCallImpl): NetworkCallDelegateImpl {
        return NetworkCallDelegateImpl(sharedPreference, networkCallImpl)
    }

    @Provides
    @Singleton
    fun provideNetworkCallsRepository(networkCallsDelegate: NetworkCallDelegate): NetworkCallsRepository {
        return NetworkCallsRepository(networkCallsDelegate)
    }
}