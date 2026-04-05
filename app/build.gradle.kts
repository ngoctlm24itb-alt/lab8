plugins {
    id("com.android.application")
    id("com.google.gms.google-services")
    // Dòng này là "chìa khóa" mới dành riêng cho Kotlin 2.0 nè:
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.example.lab8"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.lab8"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    // 1. Giao diện và Compose
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation(platform("androidx.compose:compose-bom:2024.02.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // 2. Chuyển trang Navigation (Bài Lab 8)
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // 3. Firebase (Đã cập nhật BoM mới 33.1.0 và xóa đuôi -ktx để dứt điểm lỗi trùng lặp)
    implementation(platform("com.google.firebase:firebase-bom:33.1.0"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")

    // 4. Sửa lỗi Theme Material3
    implementation("com.google.android.material:material:1.11.0")
}