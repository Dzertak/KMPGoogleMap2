package com.kraftchenko.kmpgooglemap.domain.model

data class Coordinate(
    val id: Long = 0,
    val latitude: Double,
    val longitude: Double,
    val title: String? = null,
    val description: String? = null,
)
