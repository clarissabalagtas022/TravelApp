package com.example.myapplication

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Trip(
    val id: String? = null,
    val name: String? = null,
    val location: String? = null,
    val description: String? = null,
    val startDate: String? = null,
    val endDate: String? = null,
    val budget: String? = null,
    val status: String? = null,
    val interests: List<String>? = null
)
