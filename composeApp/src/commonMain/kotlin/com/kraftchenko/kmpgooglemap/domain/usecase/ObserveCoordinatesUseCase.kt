package com.kraftchenko.kmpgooglemap.domain.usecase

import com.kraftchenko.kmpgooglemap.domain.CoordinateRepository
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import com.rickclephas.kmp.nativecoroutines.NativeCoroutines
import kotlinx.coroutines.flow.Flow

class ObserveCoordinatesUseCase(
    private val repository: CoordinateRepository
) {
    @NativeCoroutines
    operator fun invoke(): Flow<List<Coordinate>> =
        repository.observeCoordinates()
}