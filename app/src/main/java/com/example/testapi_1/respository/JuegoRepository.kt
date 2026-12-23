package com.example.testapi_1.respository

import com.example.testapi_1.model.Juego
import com.example.testapi_1.model.JuegoApi

class JuegoRepository(private val api: JuegoApi) {

    suspend fun buscarJuegos(): Result<List<Juego>> {
        return try {
            Result.success(api.obtenerJuegos())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}