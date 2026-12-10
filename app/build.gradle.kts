plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.ahmet.digitalkart"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.ahmet.digitalkart"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0-test"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
kotlinOptions {
    jvmTarget = "17"
}
dependencies { implementation("com.google.zxing:core:3.5.3") }
