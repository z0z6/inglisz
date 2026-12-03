import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.example.englishbuddy"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.englishbuddy"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        // Klucze API NIE trafiają do APK budowanego w GitHub Actions: każdy, kto pobierze APK,
        // mógłby je z niego wyciągnąć. Klucze wpisujesz w aplikacji (Ustawienia).
        // Wyjątek: własny build na swoim komputerze – klucze z niecommitowanego pliku local.properties.
        val localProps = Properties().apply {
            val f = rootProject.file("local.properties")
            if (f.exists()) f.inputStream().use { load(it) }
        }
        fun localKey(name: String): String =
            if (System.getenv("CI") != null) "" else (localProps.getProperty(name) ?: "").replace("\"", "")
        buildConfigField("String", "ANTHROPIC_API_KEY", "\"${localKey("ANTHROPIC_API_KEY")}\"")
        buildConfigField("String", "GEMINI_API_KEY", "\"${localKey("GEMINI_API_KEY")}\"")
        buildConfigField("String", "TAVUS_API_KEY", "\"${localKey("TAVUS_API_KEY")}\"")
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.09.03"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.animation:animation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.5")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
}
