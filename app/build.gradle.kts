plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.sagar.hisaab"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.sagar.hisaab"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    // Fixed signing key (kept in GitHub secrets, never in the repo) so a new APK
    // installs over the old one. Without it, the default debug key is used.
    val ksPath = System.getenv("HISAAB_KEYSTORE")
    if (ksPath != null && file(ksPath).exists()) {
        signingConfigs {
            getByName("debug") {
                storeFile = file(ksPath)
                storePassword = System.getenv("HISAAB_KEY_PASSWORD")
                keyAlias = "hisaab"
                keyPassword = System.getenv("HISAAB_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.webkit:webkit:1.11.0")
}
