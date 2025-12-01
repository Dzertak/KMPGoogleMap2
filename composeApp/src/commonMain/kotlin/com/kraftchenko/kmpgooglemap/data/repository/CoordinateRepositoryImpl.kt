package com.kraftchenko.kmpgooglemap.data.repository

import com.kraftchenko.kmpgooglemap.data.local.database.dao.CoordinateDao
import com.kraftchenko.kmpgooglemap.domain.CoordinateRepository
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import com.kraftchenko.kmpgooglemap.utils.toDomain
import com.kraftchenko.kmpgooglemap.utils.toEntity
import com.rickclephas.kmp.nativecoroutines.NativeCoroutines
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CoordinateRepositoryImpl(
    private val coordinateDao: CoordinateDao
) : CoordinateRepository {

    override suspend fun addCoordinate(coordinate: Coordinate) {
        coordinateDao.addCoordinates(coordinate.toEntity())
    }

    override suspend fun removeCoordinate(coordinate: Coordinate) {
        coordinateDao.deleteCoordinate(coordinate.toEntity())
    }

    override suspend fun getCoordinates(): List<Coordinate> {
        return coordinateDao.getAllCoordinates().map { it.toDomain() }
    }

    
    override fun observeCoordinates(): Flow<List<Coordinate>> {
        return coordinateDao.getCoordinatesFlow().map { list -> list.map { it.toDomain() } }
    }
}
