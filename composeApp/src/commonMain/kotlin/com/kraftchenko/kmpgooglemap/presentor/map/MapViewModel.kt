package com.kraftchenko.kmpgooglemap.presentor.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import com.kraftchenko.kmpgooglemap.domain.usecase.ObserveCoordinatesUseCase
import com.rickclephas.kmp.nativecoroutines.NativeCoroutines
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MapViewModel(
    observeCoordinatesUseCase: ObserveCoordinatesUseCase
) : ViewModel() {

    @NativeCoroutines
    val uiState: StateFlow<List<Coordinate>> =
        observeCoordinatesUseCase()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
}