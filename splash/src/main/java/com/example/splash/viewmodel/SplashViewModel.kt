package com.example.splash.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_navigation.FeatureGraph
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val DELAY_SPLASH = 2500L

@HiltViewModel
class SplashViewModel @Inject constructor(
    // private val checkUserSessionUseCase: CheckUserSessionUseCase
) : ViewModel() {

    private val _navigationTarget = MutableSharedFlow<FeatureGraph>()
    val navigationTarget = _navigationTarget.asSharedFlow()

    init {
        startSplashTimer()
    }

    private fun startSplashTimer() {
        viewModelScope.launch {
            delay(DELAY_SPLASH) // El delay de 2 segundos solicitado

            val isLoggedIn = false // Ejemplo: simulación de consulta al caso de uso

            if (isLoggedIn) {
                //_navigationTarget.emit(AuthGraph)
            } else {
                _navigationTarget.emit(FeatureGraph.HomeRoute)
            }
        }
    }
}