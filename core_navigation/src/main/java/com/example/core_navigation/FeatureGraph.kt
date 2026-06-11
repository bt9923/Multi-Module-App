package com.example.core_navigation

import kotlinx.serialization.Serializable

sealed interface FeatureGraph {

    @Serializable object SplashRoute : FeatureGraph

    @Serializable object HomeRoute : FeatureGraph
}