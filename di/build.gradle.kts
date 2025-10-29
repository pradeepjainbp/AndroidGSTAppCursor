plugins {
  id("com.android.library")
  id("org.jetbrains.kotlin.android")
  id("com.google.dagger.hilt.android")
  kotlin("kapt")
}
android {
  namespace = "com.example.gst.di"
  compileSdk = 34
  defaultConfig { minSdk = 24 }
}
dependencies {
  implementation(project(":data"))
  implementation(libs.hilt.android)
  kapt(libs.hilt.compiler)
  implementation(libs.retrofit)
  implementation(libs.okhttp)
}
