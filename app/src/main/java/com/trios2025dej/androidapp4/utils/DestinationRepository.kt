package com.trios2025dej.androidapp4.utils

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.trios2025dej.androidapp4.R
import com.trios2025dej.androidapp4.model.Destination

object DestinationRepository {

    private const val PREFS_NAME = "cities_prefs"
    private const val KEY_CITIES = "cities_list"

    private lateinit var context: Context
    private val gson = Gson()

    // Default cities (used on first launch only)
    val destinations = mutableListOf(
        Destination(
            name = "Paris",
            country = "France",
            imageResId = R.drawable.paris,
            description = "City of love, art, and fashion.",
            funFact = "Eiffel Tower was built in 1889."
        ),
        Destination(
            name = "Tokyo",
            country = "Japan",
            imageResId = R.drawable.tokyo,
            description = "Vibrant mix of tradition and technology.",
            funFact = "Tokyo hosted the 2020 Summer Olympics."
        ),
        Destination(
            name = "Toronto",
            country = "Canada",
            imageResId = R.drawable.toronto,
            description = "Diverse city with iconic landmarks.",
            funFact = "Home to the tallest free-standing structure in the Western Hemisphere."
        ),
        Destination(
            name = "Cairo",
            country = "Egypt",
            imageResId = R.drawable.cairo,
            description = "Home to ancient pyramids and rich history.",
            funFact = "Cairo is the largest city in the Arab world."
        )
    )

    // 🔹 MUST be called from MainActivity
    fun init(context: Context) {
        this.context = context.applicationContext
        loadCities()
        loadFavorites()
    }

    // ✅ SAVE cities
    fun saveCities() {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = gson.toJson(destinations)
        prefs.edit().putString(KEY_CITIES, json).apply()
    }

    // ✅ LOAD cities
     fun loadCities() {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_CITIES, null) ?: return

        val type = object : TypeToken<MutableList<Destination>>() {}.type
        val savedList: MutableList<Destination> = gson.fromJson(json, type)

        destinations.clear()
        destinations.addAll(savedList)
    }

    // ⭐ FAVORITES (already working)
    fun loadFavorites() {
        val favIds = FavoriteManager.loadFavorites()
        destinations.forEach { it.isFavorite = it.name in favIds }
    }

    fun saveFavorites() {
        val favIds = destinations.filter { it.isFavorite }.map { it.name }.toSet()
        FavoriteManager.saveFavorites(favIds)
    }

    fun getFavorites(): List<Destination> =
        destinations.filter { it.isFavorite }
}
