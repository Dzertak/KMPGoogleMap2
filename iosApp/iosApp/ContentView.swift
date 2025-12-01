import UIKit
import SwiftUI
import ComposeApp
import Foundation


struct ComposeView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        MainViewControllerKt.MainViewController(
            mapUIViewController: { (it: [Coordinate]) -> UIViewController in
                return UIHostingController(rootView: GoogleMapView(coordinates: it))
            }
        )
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}

struct ContentView: View {
    var body: some View {
        ComposeView()
            .ignoresSafeArea()
    }
}



