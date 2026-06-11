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

@HiltViewModel
class SplashViewModel @Inject constructor(
    // Inyectas tus casos de uso de la capa de Dominio aquí
    // private val checkUserSessionUseCase: CheckUserSessionUseCase
) : ViewModel() {

    private val _navigationTarget = MutableSharedFlow<FeatureGraph>()
    val navigationTarget = _navigationTarget.asSharedFlow()

    init {
        startSplashTimer()
    }

    private fun startSplashTimer() {
        viewModelScope.launch {
            delay(2000) // El delay de 2 segundos solicitado

            // Aquí evalúas tu lógica de negocio
            val isLoggedIn = false // Ejemplo: simulación de consulta al caso de uso

            if (isLoggedIn) {
                _navigationTarget.emit(FeatureGraph.SplashRoute)
            } else {
                //_navigationTarget.emit(AuthGraph)
            }
        }
    }
}