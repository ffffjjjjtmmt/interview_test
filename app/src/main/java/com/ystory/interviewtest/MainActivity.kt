package com.ystory.interviewtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.ystory.interviewtest.ui.auth.AuthViewModel
import com.ystory.interviewtest.ui.auth.LoginScreen
import com.ystory.interviewtest.ui.home.HomeScreen
import com.ystory.interviewtest.ui.theme.MyApplicationTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: AuthViewModel by viewModels()
                val currentUser by viewModel.currentUser.collectAsState(initial = null)

                if (currentUser == null) {
                    LoginScreen(viewModel = viewModel)
                } else {
                    HomeScreen(viewModel = viewModel)
                }
            }
        }
    }
}