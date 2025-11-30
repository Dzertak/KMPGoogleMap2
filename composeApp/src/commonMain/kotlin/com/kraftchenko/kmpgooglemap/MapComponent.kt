package com.kraftchenko.kmpgooglemap

import androidx.compose.runtime.Composable
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate

@Composable
expect fun MapComponent(coordinates: List<Coordinate>)