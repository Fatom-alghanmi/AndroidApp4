package com.trios2025dej.androidapp4.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Destination(
    val name: String,
    val country: String,
    val imageResId: Int,
    var isFavorite: Boolean = false,
    val description: String = "",
    val funFact: String = ""
) : Parcelable
