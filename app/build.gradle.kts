plugins {
  id("com.android.application")
  id("org.jetbrains.kotlin.android")
  id("com.google.dagger.hilt.android")
  kotlin("kapt")
}
android {
  namespace = "com.example.gst"
  compileSdk = 34
  defaultConfig {
    applicationId = "com.example.gst"
    minSdk = 24
    targetSdk = 34
    versionCode = 1
    versionName = "1.0.0"
  }
  buildFeatures { compose = true }
  composeOptions { kotlinCompilerExtensionVersion = "1.5.14" }
}
dependencies {
  implementation(project(":presentation"))
  implementation(project(":di"))
  implementation(platform(libs.compose.bom))
  implementation(libs.activity.compose)
  implementation(libs.compose.ui)
  implementation(libs.compose.ui.tooling.preview)
  implementation(libs.compose.material3)
  implementation(libs.hilt.android)
  kapt(libs.hilt.compiler)
  debugImplementation(libs.compose.ui.tooling)
}
