package com.example.splash.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.dotlottie.dlplayer.Mode
import com.example.core_navigation.FeatureGraph
import com.example.splash.viewmodel.SplashViewModel
import com.lottiefiles.dotlottie.core.compose.ui.DotLottieAnimation
import com.lottiefiles.dotlottie.core.util.DotLottieSource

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


    DotLottieAnimation(
        source = DotLottieSource.Url("https://lottie.host/6b71fc1b-117f-4d17-a9ee-55e262ab115a/sH9Ht4PkuV.lottie"),
        autoplay = true,
        loop = true,
        speed = 1.5f,
        useFrameInterpolation = false,
        playMode = Mode.FORWARD,
        modifier = modifier.background(Color.Black).fillMaxSize()
    )
}