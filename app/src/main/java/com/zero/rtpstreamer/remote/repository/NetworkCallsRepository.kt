package com.zero.rtpstreamer.remote.repository

import com.zero.rtpstreamer.remote.repository.NetworkCallDelegate

class NetworkCallsRepository (private val networkCallsDelegate: NetworkCallDelegate) :
    NetworkCallDelegate by networkCallsDelegate