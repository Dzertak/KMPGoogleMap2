//
// Created by Oleksii Kravchenko on 29/11/25.
//

import Foundation
import UIKit
import SwiftUI
import GoogleMaps

// struct GoogleMapView: UIViewRepresentable {
//     func makeUIView(context: Context) -> GMSMapView {
//         let options = GMSMapViewOptions()
//         options.camera = GMSCameraPosition.camera(withLatitude: 12.952636, longitude: 77.653059, zoom: 10.0)
//
//         let mapView = GMSMapView(options: options)
//
//         // Creates a marker in the center of the map.
//         let marker = GMSMarker()
//         marker.position = CLLocationCoordinate2D(latitude: 12.952636, longitude: 77.653059)
//         marker.title = "Indiranagar"
//         marker.snippet = "Bengaluru"
//         marker.map = mapView
//
//         return mapView
//     }
//
//     func updateUIView(_ uiView: GMSMapView, context: Context) {}
// }

struct GoogleMapView: UIViewRepresentable {
    let coordinates: [Coordinate]

    func makeUIView(context: Context) -> GMSMapView {
        let first = coordinates.first
            ?? Coordinate(id: 0, latitude: 0, longitude: 0, title: nil, description: nil)

        let options = GMSMapViewOptions()
        options.camera = GMSCameraPosition.camera(withLatitude: first.latitude, longitude: first.longitude, zoom: 12)
        let mapView = GMSMapView(options: options)

        updateMarkers(mapView)
        return mapView
    }

    func updateUIView(_ uiView: GMSMapView, context: Context) {
        uiView.clear()
        updateMarkers(uiView)
    }

    private func updateMarkers(_ mapView: GMSMapView) {
        for c in coordinates {
            let marker = GMSMarker()
            marker.position = CLLocationCoordinate2D(latitude: c.latitude, longitude: c.longitude)
            marker.title = c.title
            marker.snippet = c.description
            marker.map = mapView
        }
    }
}