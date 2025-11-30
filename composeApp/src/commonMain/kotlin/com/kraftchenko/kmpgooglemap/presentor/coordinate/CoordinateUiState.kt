package com.kraftchenko.kmpgooglemap.presentor.coordinate

import com.kraftchenko.kmpgooglemap.domain.model.Coordinate

data class CoordinateUiState(
    val coordinates: List<Coordinate> = emptyList(),
    val latitudeInput: String = "",
    val longitudeInput: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
