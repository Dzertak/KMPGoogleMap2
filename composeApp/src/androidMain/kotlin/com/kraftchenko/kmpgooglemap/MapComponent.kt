package com.kraftchenko.kmpgooglemap

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate

@Composable
actual fun MapComponent(coordinates: List<Coordinate>) {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {

        val cameraPositionState = rememberCameraPositionState {
            if (coordinates.isNotEmpty()) {
                val first = coordinates.first()
                position = CameraPosition.fromLatLngZoom(
                    LatLng(first.latitude, first.longitude),
                    12f
                )
            }
        }

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {
            coordinates.forEach { coord ->
                Marker(
                    state = rememberMarkerState(
                        position = LatLng(coord.latitude, coord.longitude)
                    ),
                    title = coord.title ?: "Point",
                    snippet = coord.description ?: ""
                )
            }
        }
//
//        val coordinates = LatLng(19.068857, 72.833)
//        val markerState = rememberMarkerState(position = coordinates)
//        val cameraPositionState = rememberCameraPositionState {
//            position = CameraPosition.fromLatLngZoom(coordinates, 10f)
//        }
//        GoogleMap(
//            modifier = Modifier.fillMaxSize(),
//            cameraPositionState = cameraPositionState
//        ) {
//            Marker(
//                state = markerState,
//                title = "Bandra West",
//                snippet = "Mumbai"
//            )
//        }
    }
}