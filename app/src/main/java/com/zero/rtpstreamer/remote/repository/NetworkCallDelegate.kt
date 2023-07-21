package com.zero.rtpstreamer.remote.repository

import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody
import okhttp3.ResponseBody

interface NetworkCallDelegate {
    fun uploadFrame(image: MultipartBody.Part): Flow<ResponseBody?>
}