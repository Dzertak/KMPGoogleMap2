package com.kraftchenko.kmpgooglemap.presentor.coordinate

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import com.kraftchenko.kmpgooglemap.domain.usecase.AddCoordinateUseCase
import com.kraftchenko.kmpgooglemap.domain.usecase.ObserveCoordinatesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CoordinateViewModel(
    private val saveCoordinateUseCase: AddCoordinateUseCase,
    private val observeCoordinatesUseCase: ObserveCoordinatesUseCase
) : ViewModel() {

    init {
        observeCoordinates()
    }

    val coordinates: StateFlow<List<Coordinate>> =
        observeCoordinatesUseCase()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(),
                initialValue = emptyList()
            )

    private fun observeCoordinates() {
        observeCoordinatesUseCase()
            .onEach { list ->
                _uiState.update { it.copy(coordinates = list, isLoading = false) }
            }
            .catch { e ->
                _uiState.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
            .launchIn(viewModelScope)
    }
    private val _uiState = MutableStateFlow(CoordinateUiState())
    val uiState: StateFlow<CoordinateUiState> = _uiState

    fun onLatitudeChanged(value: String) {
        _uiState.update { it.copy(latitudeInput = value) }
    }

    fun onLongitudeChanged(value: String) {
        _uiState.update { it.copy(longitudeInput = value) }
    }


    fun addCoordinate() {
        val lat = _uiState.value.latitudeInput.toDoubleOrNull()
        val lng = _uiState.value.longitudeInput.toDoubleOrNull()

        if (lat == null || lng == null) {
            _uiState.update { it.copy(errorMessage = "Invalid latitude or longitude") }
            return
        }

        viewModelScope.launch {
            try {
                _uiState.update { it.copy(isLoading = true) }

                saveCoordinateUseCase(
                    Coordinate(
                        latitude = lat,
                        longitude = lng,
                    )
                )

                // Clear inputs after save
                _uiState.update {
                    it.copy(
                        latitudeInput = "",
                        longitudeInput = "",
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun removeCoordinate(coord: Coordinate) {
        _uiState.update {
            it.copy(coordinates = it.coordinates - coord)
        }
    }

}