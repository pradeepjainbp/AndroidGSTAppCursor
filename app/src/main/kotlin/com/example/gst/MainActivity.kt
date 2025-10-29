package com.example.gst
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.gst.presentation.msme.FileMyGstScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      MaterialTheme { Surface {
        FileMyGstScreen(
          onCreateDraft = { /* TODO hook use case */ },
          onSubmit = { /* TODO hook API */ }
        )
      } }
    }
  }
}
