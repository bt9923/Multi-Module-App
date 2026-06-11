package com.example.multi_moduleapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.core_navigation.FeatureGraph
import com.example.multi_moduleapplication.ui.theme.MultiModuleApplicationTheme
import com.example.splash.ui.Splash
import com.example.home.nav.homeGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiModuleApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SplashScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SplashScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = FeatureGraph.SplashRoute // Iniciamos siempre en el Splash
    ) {
        // Pantalla inicial local del módulo :app o de un :feature:splash
        composable<FeatureGraph.SplashRoute> {
            Splash(modifier = Modifier.padding(16.dp), navController = navController)
        }

        // Grafos de los otros módulos de características
        homeGraph(navController)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MultiModuleApplicationTheme {
        SplashScreen()
    }
}