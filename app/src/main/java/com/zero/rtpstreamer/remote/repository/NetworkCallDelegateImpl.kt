package com.zero.rtpstreamer.remote.repository

import android.content.SharedPreferences
import com.zero.rtpstreamer.remote.NetworkCallImpl
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.MultipartBody
import okhttp3.ResponseBody


class NetworkCallDelegateImpl (
    private val sharedPreferences: SharedPreferences,
    private val networkCallImpl: NetworkCallImpl
) : NetworkCallDelegate {

    override fun uploadFrame(image: MultipartBody.Part): Flow<ResponseBody?> = flow {
        emit(networkCallImpl.uploadFrame(image))
    }

}