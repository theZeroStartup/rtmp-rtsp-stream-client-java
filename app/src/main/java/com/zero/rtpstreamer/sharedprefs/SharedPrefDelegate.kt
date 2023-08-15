package com.zero.rtpstreamer.sharedprefs

interface SharedPrefDelegate {

    fun saveFocus(focusDistance: Float)

    fun getFocus(): Float
    fun saveZoom(zoom: Float)
    fun getZoom(): Float

    fun saveBaseUrl(url: String)

    fun getBaseUrl(): String
}