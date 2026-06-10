plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "ru.ut.testtask.feature.cities.api"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 26
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

dependencies {
    // Navigation
    implementation(libs.androidx.navigation.compose)
}