//
// Created by Oleksii Kravchenko on 30/11/25.
//

import Foundation
import GoogleMaps
import shared   // KMP models

func GoogleMapViewControllerWrapper(_ coordinates: [Coordinate]) -> UIViewController {
    return UIHostingController(
        rootView: GoogleMapView(coordinates: coordinates)
    )
}