package com.kraftchenko.kmpgooglemap.presentor.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import com.kraftchenko.kmpgooglemap.domain.usecase.ObserveCoordinatesUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MapViewModel(
    private val observeCoordinatesUseCase: ObserveCoordinatesUseCase
) : ViewModel() {

    val uiState: StateFlow<List<Coordinate>> =
        observeCoordinatesUseCase()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
}