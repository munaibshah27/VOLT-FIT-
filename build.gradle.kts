plugins {
    id("com.android.application") version "8.3.2" apply true
    id("org.jetbrains.kotlin.android") version "1.9.22" apply true
    id("org.jetbrains.kotlin.plugin.compose") version "1.9.22" apply true
}

android {
    namespace = "com.voltfit.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.voltfit.app"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
