package com.zero.rtpstreamer.openglexample

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.zero.rtpstreamer.remote.repository.NetworkCallsRepository
import com.zero.rtpstreamer.sharedprefs.SharedPrefDelegate
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import javax.inject.Inject

@HiltViewModel
class OpenGlViewModel @Inject constructor(
    app: Application,
    private val dataSource: SharedPrefDelegate,
    private val networkCallsRepository: NetworkCallsRepository
) : AndroidViewModel(app){

    val apiSuccessResponse: MutableLiveData<ResponseBody?> = MutableLiveData()
    val apiFailureResponse: MutableLiveData<String> = MutableLiveData()

    fun uploadFrame(image: MultipartBody.Part) {
        if (dataSource.getBaseUrl().isNotEmpty()) {
            viewModelScope.launch {
                networkCallsRepository.uploadFrame(image).flowOn(Dispatchers.IO)
                    .catch { e ->
                        Log.d("TAG", "view-model: $e")
                        apiFailureResponse.postValue(e.localizedMessage)
                    }
                    .collect { response ->
                        apiSuccessResponse.postValue(response)
                    }
            }
        }
    }

    fun saveFocus(focusDistance: Float){
        dataSource.saveFocus(focusDistance)
    }

    fun getFocus(): Float {
        return dataSource.getFocus()
    }

    fun saveZoom(zoom: Float){
        dataSource.saveZoom(zoom)
    }

    fun getZoom(): Float {
        return dataSource.getZoom()
    }


    fun saveUrl(url: String) {
        dataSource.saveBaseUrl(url)
    }

    fun getUrl(): String {
        return dataSource.getBaseUrl()
    }
}
