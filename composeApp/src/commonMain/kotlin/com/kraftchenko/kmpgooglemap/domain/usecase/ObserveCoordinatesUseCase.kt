package com.kraftchenko.kmpgooglemap.domain.usecase

import com.kraftchenko.kmpgooglemap.domain.CoordinateRepository
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import kotlinx.coroutines.flow.Flow

class ObserveCoordinatesUseCase(
    private val repository: CoordinateRepository
) {
    operator fun invoke(): Flow<List<Coordinate>> =
        repository.observeCoordinates()
}