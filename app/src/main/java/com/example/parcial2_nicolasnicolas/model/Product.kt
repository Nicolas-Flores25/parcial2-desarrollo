package com.example.parcial2_nicolasnicolas.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val name: String,
    val price: Double,
    val description: String
) : Parcelable
