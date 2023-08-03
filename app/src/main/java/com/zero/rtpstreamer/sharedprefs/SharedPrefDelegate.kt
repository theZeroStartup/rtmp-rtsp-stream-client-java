package com.zero.rtpstreamer.sharedprefs

interface SharedPrefDelegate {

    fun saveZoom(zoom: Float)
    fun getZoom(): Float

    fun saveBaseUrl(url: String)

    fun getBaseUrl(): String
}