plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    // Dipulihkan dari APK: package id.sodium.spike.kotlin, compileSdk 36,
    // minSdk 26, targetSdk 36, versionCode 11, versionName 0.7.3.
    namespace = "id.sodium.spike.kotlin"
    compileSdk = 36

    defaultConfig {
        applicationId = "id.sodium.spike.kotlin"
        minSdk = 26
        targetSdk = 36
        versionCode = 11
        versionName = "0.7.3"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.text)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.foundation.layout)
    implementation(libs.androidx.compose.animation)
    implementation(libs.androidx.compose.animation.core)
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.compose.runtime.saveable)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.androidx.compose.material.ripple)
    implementation(libs.androidx.webkit)
    implementation(libs.androidx.savedstate.ktx)
    implementation(libs.androidx.profileinstaller)
    implementation(libs.androidx.emoji2)
    implementation(libs.androidx.startup.runtime)
    implementation(libs.androidx.autofill)
    implementation(libs.androidx.graphics.path)
    implementation(libs.kotlinx.coroutines.android)
    // FIX S2: EncryptedSharedPreferences (transitif: tink-android + gson,
    // dideklarasi eksplisit agar classpath manual dan Gradle tetap sinkron).
    implementation(libs.androidx.security.crypto)
    implementation(libs.tink.android)
    implementation(libs.gson)
}
