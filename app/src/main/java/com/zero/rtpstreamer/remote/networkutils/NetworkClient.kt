package com.zero.rtpstreamer.remote.networkutils


import android.util.Log
import com.zero.rtpstreamer.sharedprefs.SharedPrefDelegate
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit

sealed class NetworkClient (
    private val connectionTimeoutSeconds: Long,
    private val readTimeoutSeconds: Long,
    sharedPrefDelegate: SharedPrefDelegate
) {
    class SafeApiClient(
        connectionTimeoutSeconds: Long,
        readTimeoutSeconds: Long,
        sharedPrefDelegate: SharedPrefDelegate
        ) : NetworkClient(connectionTimeoutSeconds, readTimeoutSeconds, sharedPrefDelegate)

    private val sessionManager: String = "sharedPrefDelegate.token"

    protected val httpClientBuilder: OkHttpClient.Builder by lazy {
        OkHttpClient.Builder().apply {
            connectTimeout(connectionTimeoutSeconds, TimeUnit.SECONDS)
            readTimeout(readTimeoutSeconds, TimeUnit.SECONDS)
            retryOnConnectionFailure(true)
            addInterceptor(loggingInterceptor)
            addInterceptor(networkInterceptor)
        }
    }

    private val loggingInterceptor: HttpLoggingInterceptor = HttpLoggingInterceptor().apply {
        setLevel(HttpLoggingInterceptor.Level.BODY)
        redactHeader("Authorization")
        redactHeader("Cache")
    }

    private val networkInterceptor: Interceptor = Interceptor { chain ->
        val requestBuilder: Request.Builder = chain.request().newBuilder()
        requestBuilder.header("Content-Type", "application/json; charset=UTF-8")
        requestBuilder.addHeader("Connection","close")
        requestBuilder.addHeader("x-api-key", "Api key") //Todo
        requestBuilder.addHeader("authorizationToken", "token")
        Log.d("TAGData", "intercept: $sessionManager")
        chain.proceed(requestBuilder.build())
    }

    fun getOkHttpClient(): OkHttpClient {
        return httpClientBuilder.build()
    }

}