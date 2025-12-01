//
// Created by Oleksii Kravchenko on 29/11/25.
//

import Foundation
import UIKit
import SwiftUI
import GoogleMaps
import ComposeApp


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
