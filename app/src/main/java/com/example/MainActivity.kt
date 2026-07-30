package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.ui.SanjogMainScreen
import com.example.ui.SanjogViewModel
import com.example.ui.theme.SanjogTheme

class MainActivity : ComponentActivity() {

  private val viewModel: SanjogViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      SanjogTheme {
        SanjogMainScreen(viewModel = viewModel)
      }
    }
  }
}
