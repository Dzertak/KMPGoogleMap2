package com.kraftchenko.kmpgooglemap.domain.usecase

import com.kraftchenko.kmpgooglemap.domain.CoordinateRepository
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate


class AddCoordinateUseCase(
    private val repository: CoordinateRepository
) {
    suspend operator fun invoke(coordinate: Coordinate) {
        repository.addCoordinate(coordinate)
    }
}