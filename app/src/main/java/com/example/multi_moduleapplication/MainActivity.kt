package com.example.multi_moduleapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.core_navigation.FeatureGraph
import com.example.multi_moduleapplication.ui.theme.MultiModuleApplicationTheme
import com.example.splash.ui.Splash
import com.example.home.nav.homeGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Must be called before super.onCreate() so the system splash uses our theme.
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiModuleApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavHost(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = FeatureGraph.SplashRoute, // Iniciamos siempre en el Splash
        modifier = modifier
    ) {
        // Pantalla inicial de :splash (start destination = la "splash" real)
        composable<FeatureGraph.SplashRoute> {
            Splash(navController = navController)
        }

        homeGraph(navController)
    }
}

@Preview(showBackground = true)
@Composable
fun AppNavHostPreview() {
    MultiModuleApplicationTheme {
        AppNavHost()
    }
}