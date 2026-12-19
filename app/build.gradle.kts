plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {

    namespace = "com.kasperstudio.media"

    compileSdk = 35

    defaultConfig {

        applicationId = "com.kasperstudio.media"

        minSdk = 29
        targetSdk = 35

        versionCode = 1
        versionName = "1.0.0"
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

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.15.0")

    implementation("androidx.activity:activity-ktx:1.10.0")

    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")

    implementation("com.google.android.material:material:1.12.0")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    implementation("androidx.media3:media3-exoplayer:1.5.1")

    implementation("androidx.media3:media3-ui:1.5.1")

    implementation("androidx.media3:media3-transformer:1.5.1")

    implementation("androidx.media3:media3-effect:1.5.1")
}
