package com.zero.rtpstreamer.sharedprefs

import android.net.Uri
import com.zero.rtpstreamer.sharedprefs.SharedPrefDelegate
import com.zero.rtpstreamer.sharedprefs.SharedPreferenceUtils


class SharedPrefDelegateImpl(private val authSharedPrefs: SharedPreferenceUtils):
    SharedPrefDelegate {

    companion object{
        const val BASE_URL = "base_url"
        const val ZOOM = "zoom"
        const val FOCUS = "focus"
    }

    override fun saveFocus(focusDistance: Float) {
        authSharedPrefs.saveFloat(FOCUS, focusDistance)
    }

    override fun getFocus(): Float {
        return authSharedPrefs.getFloat(FOCUS, 1.0F)
    }
    override fun saveZoom(zoom: Float) {
        authSharedPrefs.saveFloat(ZOOM, zoom)
    }

    override fun getZoom(): Float {
        return authSharedPrefs.getFloat(ZOOM, 1.0F)
    }

    override fun saveBaseUrl(url: String) {
        authSharedPrefs.saveString(BASE_URL, url)
    }

    override fun getBaseUrl(): String {
        return authSharedPrefs.getString(BASE_URL, "")
    }


}