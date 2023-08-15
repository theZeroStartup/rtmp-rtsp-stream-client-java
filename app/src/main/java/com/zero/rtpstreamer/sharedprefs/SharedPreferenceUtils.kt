package com.zero.rtpstreamer.sharedprefs

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class SharedPreferenceUtils(
    fileName: String = "Streamer",
    applicationContext: Context
) {

    private val sharedPreferences: SharedPreferences = applicationContext.getSharedPreferences(fileName, Context.MODE_PRIVATE)

    fun containsKey(key: String): Boolean = sharedPreferences.contains(key)
    fun getBoolean(key: String, defaultValue: Boolean): Boolean = sharedPreferences.getBoolean(key, defaultValue)
    fun getInt(key: String, defaultValue: Int): Int = sharedPreferences.getInt(key, defaultValue)
    fun getLong(key: String, defaultValue: Long): Long = sharedPreferences.getLong(key, defaultValue)
    fun getFloat(key: String, defaultValue: Float): Float = sharedPreferences.getFloat(key, defaultValue)
    fun getString(key: String, defaultValue: String): String = sharedPreferences.getString(key, defaultValue) ?: ""

    fun saveBoolean(key: String, value: Boolean) = sharedPreferences.edit().putBoolean(key, value).apply()
    fun saveInt(key: String, value: Int) = sharedPreferences.edit().putInt(key, value).apply()
    fun saveLong(key: String, value: Long) = sharedPreferences.edit().putLong(key, value).apply()
    fun saveFloat(key: String, value: Float) = sharedPreferences.edit().putFloat(key, value).apply()
    fun saveString(key: String, value: String) = sharedPreferences.edit().putString(key, value).apply()

    fun deleteValue(key: String) = sharedPreferences.edit().remove(key).apply()

    fun clear() = sharedPreferences.edit().clear().apply()

}