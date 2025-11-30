package com.kraftchenko.kmpgooglemap

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.OnBackPressed
import cafe.adriel.voyager.navigator.currentOrThrow
import com.kraftchenko.kmpgooglemap.presentor.coordinate.CoordinateScreen
import com.kraftchenko.kmpgooglemap.presentor.map.MainScreen
import com.kraftchenko.kmpgooglemap.presentor.map.MapScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        val scope = rememberCoroutineScope()
        var isNavigate by remember { mutableStateOf(false) }
        var navigator: Navigator?
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = @androidx.compose.runtime.Composable {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.primary,
                    ),
                    title = {
                        Text("KMP Google Map")
                    },
                    navigationIcon = {
                        if (isNavigate) {
                            //val navigator = LocalNavigator.currentOrThrow
                            IconButton(onClick = {
                                isNavigate = false
                                //navigator.pop()
                            }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Localized description"
                                )
                            }
                        }
                    }
                )
            }
        ) { innerPadding ->
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                Navigator(
                    screen = MainScreen(
                        navigate = {
                            isNavigate = isNavigate.not()
                        }
                    ),
                    onBackPressed = {
                        true
                    }
                )
            }
        }
    }
}