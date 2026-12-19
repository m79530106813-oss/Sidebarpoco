plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "ru.pocosidebar"
    compileSdk = 35
    defaultConfig {
        applicationId = "ru.pocosidebar"
        minSdk = 26
        targetSdk = 28
        versionCode = 1
        versionName = "1.0"
    }
}
