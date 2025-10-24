plugins {
  id("com.android.application")
  id("org.jetbrains.kotlin.android")
  id("com.google.dagger.hilt.android")
  id("kotlin-kapt")
  id("org.jetbrains.kotlin.plugin.serialization")
}

android {
  namespace = "com.tracao.avaliador"
  compileSdk = 35
  defaultConfig {
    applicationId = "com.tracao.avaliador"
    minSdk = 26
    targetSdk = 35
    versionCode = 1
    versionName = "1.0.0"
    vectorDrawables { useSupportLibrary = true }
  }
  buildFeatures { compose = true }
  composeOptions { kotlinCompilerExtensionVersion = "1.5.14" }
  packaging {
    resources {
      excludes += setOf("META-INF/DEPENDENCIES","META-INF/AL2.0","META-INF/LGPL2.1")
    }
  }
}

dependencies {
  // Compose
  implementation(platform("androidx.compose:compose-bom:2024.10.00"))
  implementation("androidx.compose.ui:ui")
  implementation("androidx.compose.material3:material3")
  implementation("androidx.compose.ui:ui-tooling-preview")
  debugImplementation("androidx.compose.ui:ui-tooling")
  implementation("androidx.activity:activity-compose:1.9.3")
  implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")
  implementation("androidx.navigation:navigation-compose:2.8.3")
  implementation("com.google.accompanist:accompanist-permissions:0.36.0")

  // Room
  implementation("androidx.room:room-runtime:2.6.1")
  implementation("androidx.room:room-ktx:2.6.1")
  kapt("androidx.room:room-compiler:2.6.1")

  // Hilt
  implementation("com.google.dagger:hilt-android:2.52")
  kapt("com.google.dagger:hilt-android-compiler:2.52")

  // CameraX
  val camerax = "1.4.0"
  implementation("androidx.camera:camera-core:$camerax")
  implementation("androidx.camera:camera-camera2:$camerax")
  implementation("androidx.camera:camera-lifecycle:$camerax")
  implementation("androidx.camera:camera-view:$camerax")
  implementation("androidx.camera:camera-mlkit-vision:$camerax")

  // ML Kit OCR (Text Recognition)
  implementation("com.google.mlkit:text-recognition:16.0.1")

  // Ktor (opcional)
  val ktor = "2.3.12"
  implementation("io.ktor:ktor-server-core:$ktor")
  implementation("io.ktor:ktor-server-netty:$ktor")
  implementation("io.ktor:ktor-serialization-kotlinx-json:$ktor")
  implementation("io.ktor:ktor-server-content-negotiation:$ktor")

  // PDF
  implementation("androidx.print:print:1.1.0")

  // JSON
  implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
}
