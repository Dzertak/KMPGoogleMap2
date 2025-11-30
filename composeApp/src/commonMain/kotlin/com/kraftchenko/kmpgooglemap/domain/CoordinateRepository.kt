package com.kraftchenko.kmpgooglemap.domain

import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import kotlinx.coroutines.flow.Flow

interface CoordinateRepository {
    suspend fun addCoordinate(coordinate: Coordinate)
    suspend fun removeCoordinate(coordinate: Coordinate)
    suspend fun getCoordinates(): List<Coordinate>
    fun observeCoordinates(): Flow<List<Coordinate>>
}