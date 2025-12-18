package com.trios2025dej.androidapp4.utils

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.trios2025dej.androidapp4.model.Destination

object CityStorage {

    private const val PREFS_NAME = "saved_cities"
    private const val KEY_CITIES = "cities"

    fun saveCities(context: Context, cities: List<Destination>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        val json = Gson().toJson(cities)
        editor.putString(KEY_CITIES, json)
        editor.apply()
    }

    fun loadCities(context: Context): List<Destination> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_CITIES, null) ?: return emptyList()
        val type = object : TypeToken<List<Destination>>() {}.type
        return Gson().fromJson(json, type)
    }
}
