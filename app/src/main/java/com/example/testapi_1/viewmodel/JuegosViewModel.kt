package com.example.testapi_1.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testapi_1.model.Juego
import com.example.testapi_1.respository.JuegoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

sealed interface JuegosUIState {
    object Carga : JuegosUIState
    data class Cumplido(val juegos: List<Juego>) : JuegosUIState
    data class Error(val mensaje: String) : JuegosUIState
}

class JuegosViewModel (
    private val repository: JuegoRepository = JuegoRepository(
        Retrofit.Builder()
            .baseUrl("https://www.freetogame.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create()

    )
) : ViewModel() {

    private val _UiState = MutableStateFlow<JuegosUIState>(JuegosUIState.Carga)
    val uiState: StateFlow<JuegosUIState> = _UiState.asStateFlow()

    init {
        cargaJuegos()
    }

    fun cargaJuegos() {
        viewModelScope.launch {
            _UiState.value = JuegosUIState.Carga
            repository.buscarJuegos()
                .onSuccess { _UiState.value = JuegosUIState.Cumplido(it) }
                .onFailure { _UiState.value = JuegosUIState.Error(it.message ?: "Error de carga") }
        }
    }

}