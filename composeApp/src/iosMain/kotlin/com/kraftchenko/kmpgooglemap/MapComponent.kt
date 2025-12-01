package com.kraftchenko.kmpgooglemap

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.UIKitViewController
import androidx.compose.ui.Modifier
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import kotlinx.cinterop.ExperimentalForeignApi

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun MapComponent(coordinates: List<Coordinate>) {
    UIKitViewController(
//        factory = {
//            GoogleMapViewControllerWrapper(coordinates)
//        },
        factory = {
            mapViewController(coordinates)
        },
        modifier = Modifier.fillMaxSize(),
    )
}