plugins { id("com.android.application") }
android {
    namespace = "dev.orbit.lab"
    compileSdk { version = release(37) }
    defaultConfig {
        applicationId = "dev.orbit.lab"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
dependencies { testImplementation("junit:junit:4.13.2") }

