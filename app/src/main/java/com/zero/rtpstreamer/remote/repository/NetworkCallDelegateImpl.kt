package com.zero.rtpstreamer.remote.repository

import android.content.SharedPreferences
import com.zero.rtpstreamer.remote.NetworkCallImpl


class NetworkCallDelegateImpl (
    private val sharedPreferences: SharedPreferences,
    private val networkCallImpl: NetworkCallImpl
) : NetworkCallDelegate {

}