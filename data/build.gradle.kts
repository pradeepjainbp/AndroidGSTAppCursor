plugins {
  id("com.android.library")
  id("org.jetbrains.kotlin.android")
  kotlin("kapt")
}
android {
  namespace = "com.example.gst.data"
  compileSdk = 34
  defaultConfig { minSdk = 24 }
}
dependencies {
  implementation(project(":domain"))
  implementation(libs.room.runtime)
  implementation(libs.room.ktx)
  kapt(libs.room.compiler)
  implementation(libs.retrofit)
  implementation(libs.retrofit.gson)
  implementation(libs.okhttp)
  implementation(libs.okhttp.logging)
}
