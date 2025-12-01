package com.kraftchenko.kmpgooglemap

import androidx.compose.ui.window.ComposeUIViewController
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate
import platform.UIKit.UIViewController

fun MainViewController(
    mapUIViewController: (List<Coordinate>) -> UIViewController
) = ComposeUIViewController {
    mapViewController = mapUIViewController
    App()
}

lateinit var mapViewController: (List<Coordinate>) -> UIViewController

