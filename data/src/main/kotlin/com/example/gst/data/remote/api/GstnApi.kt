package com.example.gst.data.remote.api
import retrofit2.http.GET
interface GstnApi {
  @GET("health") suspend fun health(): String
}
