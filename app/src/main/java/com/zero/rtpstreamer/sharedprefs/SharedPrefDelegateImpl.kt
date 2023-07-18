package com.zero.rtpstreamer.sharedprefs

import android.net.Uri
import com.zero.rtpstreamer.sharedprefs.SharedPrefDelegate
import com.zero.rtpstreamer.sharedprefs.SharedPreferenceUtils


class SharedPrefDelegateImpl(private val authSharedPrefs: SharedPreferenceUtils):
    SharedPrefDelegate {

    companion object{
        const val BASE_URL = "base_url"
    }
    override fun saveBaseUrl(url: String) {
        authSharedPrefs.saveString(BASE_URL, url)
    }

    override fun getBaseUrl(): String {
        return authSharedPrefs.getString(BASE_URL, "")
    }


}