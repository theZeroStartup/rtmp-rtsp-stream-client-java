package com.zero.rtpstreamer.sharedprefs


interface SharedPrefDelegate {

    fun saveBaseUrl(url: String)
    fun getBaseUrl(): String
}