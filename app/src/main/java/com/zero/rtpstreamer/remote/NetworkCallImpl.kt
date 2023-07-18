package com.zero.rtpstreamer.remote

import com.zero.rtpstreamer.remote.networkutils.ApiResult
import com.zero.rtpstreamer.remote.networkutils.safeApiCall
import kotlinx.coroutines.Dispatchers
import okhttp3.MultipartBody
import okhttp3.ResponseBody

class NetworkCallImpl(private val api: Api) {

    suspend fun uploadFrame(image: MultipartBody.Part): ResponseBody? {
        val result = safeApiCall(Dispatchers.IO){
            api.uploadFrame(image)
        }

        return when(result){
            is ApiResult.Success -> {
                result.body
            }
            is ApiResult.Error -> {
                null
            }
        }
    }
}