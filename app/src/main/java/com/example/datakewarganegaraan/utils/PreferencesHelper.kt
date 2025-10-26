package com.example.datakewarganegaraan.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.datakewarganegaraan.models.WargaNegara
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class PreferencesHelper(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val PREFS_NAME = "warga_negara_prefs"
        private const val KEY_WARGA_LIST = "warga_list"
    }

    fun saveWargaList(wargaList: List<WargaNegara>) {
        val json = gson.toJson(wargaList)
        sharedPreferences.edit().putString(KEY_WARGA_LIST, json).apply()
    }

    fun getWargaList(): MutableList<WargaNegara> {
        val json = sharedPreferences.getString(KEY_WARGA_LIST, null)
        return if (json != null) {
            val type = object : TypeToken<MutableList<WargaNegara>>() {}.type
            gson.fromJson(json, type)
        } else {
            mutableListOf()
        }
    }

    fun addWarga(warga: WargaNegara) {
        val currentList = getWargaList()
        currentList.add(warga)
        saveWargaList(currentList)
    }

    fun clearAllData() {
        sharedPreferences.edit().clear().apply()
    }
}