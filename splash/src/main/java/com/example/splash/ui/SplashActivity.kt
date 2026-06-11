package com.example.splash.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.core_navigation.FeatureGraph
import com.example.splash.R
import com.example.splash.viewmodel.SplashViewModel

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Composable
fun Splash(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: SplashViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.navigationTarget.collect { target ->
            navController.navigate(target) {
                // Borramos el Splash del historial para que el usuario no regrese al presionar "Atrás"
                popUpTo(FeatureGraph.SplashRoute) { inclusive = true }
            }
        }
    }

    Image(
        painter = painterResource(R.drawable.ic_launcher_background),
        contentDescription = "Splash",
        modifier = modifier
    )
}