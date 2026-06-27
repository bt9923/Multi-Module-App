package com.example.home.nav

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.core_navigation.FeatureGraph
import com.example.home.ui.view.MatchScreen
import kotlinx.serialization.Serializable


fun NavGraphBuilder.homeGraph(navController: NavController) {
    navigation<FeatureGraph.HomeRoute>(startDestination = HomeScreenRoute) {
        composable<HomeScreenRoute> {
            MatchScreen()
        }
        // Destino expuesto en :core:navigation
        /*composable<UserProfile> { backStackEntry ->
            val profile: UserProfile = backStackEntry.toRoute()
            ProfileScreen(userId = profile.userId)
        }*/
    }
}

@Serializable
private object HomeScreenRoute
