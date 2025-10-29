package com.example.gst.di
import android.content.Context
import androidx.room.Room
import com.example.gst.data.local.db.AppDatabase
import com.example.gst.data.remote.api.GstnApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
  @Provides @Singleton fun provideDb(ctx: Context): AppDatabase =
    Room.databaseBuilder(ctx, AppDatabase::class.java, "gst.db").build()

  @Provides @Singleton fun okHttp(): OkHttpClient = OkHttpClient.Builder().build()

  @Provides @Singleton fun retrofit(client: OkHttpClient): Retrofit =
    Retrofit.Builder().baseUrl("https://services.gst.gov.in/").client(client).addConverterFactory(GsonConverterFactory.create()).build()

  @Provides @Singleton fun gstn(retrofit: Retrofit): GstnApi = retrofit.create(GstnApi::class.java)
}
