package com.kraftchenko.kmpgooglemap.presentor.map

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.kraftchenko.kmpgooglemap.MapComponent
import com.kraftchenko.kmpgooglemap.presentor.coordinate.CoordinateScreen
import com.kraftchenko.kmpgooglemap.presentor.coordinate.CoordinateViewModel
import org.koin.compose.viewmodel.koinViewModel


data class MainScreen(
    val navigate: @Composable (Navigator) -> Unit,
) : Screen {
    @Composable
    override fun Content() {
        MapScreen(
            modifier = Modifier.fillMaxSize(),
            navigate = navigate
        )
    }
}
@Composable
fun MapScreen(
    modifier: Modifier,
    navigate: @Composable (Navigator) -> Unit,
    viewModel: MapViewModel = koinViewModel()
){
    val coordinates = viewModel.uiState.collectAsState()
    val navigator = LocalNavigator.currentOrThrow
    Box(
        modifier = modifier
    ) {
        MapComponent(coordinates = coordinates.value)
        ExtendedFloatingActionButton(
            modifier = Modifier.align(Alignment.BottomCenter).padding(paddingValues = PaddingValues(16.dp)),
            onClick = {
                navigate
                navigator.push(CoordinateScreen)
            },
            icon = { Icon(Icons.Filled.Add, "Add coordinate") },
            text = { Text(text = "Add coordinate") },
        )
    }

}