plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "id.zora.supranesx"
    compileSdk = 35

    defaultConfig {
        applicationId = "id.zora.supranesx"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
