import SwiftUI
import GoogleMaps
import ComposeApp

@main
struct iOSApp: App {
    init() {
        GMSServices.provideAPIKey("")
        KoinKt.doInitKoin()
    }
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
