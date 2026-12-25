# Orbit Lab

Orbit Lab is a 2D Android panel for simulated headset profiles. Generate previews invented identifiers. Apply saves them inside the app. Restore resets the simulation and clears the preview. No root, network, device IDs, or game data are used.

Open the project root in Android Studio. Build and test with the Gradle wrapper using JDK 21 and Android SDK 37.0.

    ./gradlew :app:testDebugUnitTest :app:assembleDebug

On Windows use gradlew.bat. The debug APK is in app/build/outputs/apk/debug/. GitHub Actions also publishes an OrbitLab-debug artifact for each successful main build.
