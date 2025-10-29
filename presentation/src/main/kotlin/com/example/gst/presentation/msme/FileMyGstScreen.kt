package com.example.gst.presentation.msme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FileMyGstScreen(onCreateDraft: () -> Unit, onSubmit: () -> Unit) {
  Column(Modifier.padding(24.dp)) {
    Text("File My GST")
    Spacer(Modifier.height(12.dp))
    Button(onClick = onCreateDraft) { Text("Create draft") }
    Spacer(Modifier.height(8.dp))
    Button(onClick = onSubmit) { Text("Submit") }
  }
}
