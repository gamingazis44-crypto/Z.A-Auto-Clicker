plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.za.autoclicker"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.za.autoclicker"
        minSdk = 24
        targetSdk = 32
        versionCode = 3
        versionName = "2.2"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
