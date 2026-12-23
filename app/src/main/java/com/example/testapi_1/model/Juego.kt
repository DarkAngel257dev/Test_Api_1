package com.example.testapi_1.model

import retrofit2.http.GET

data class Juego(
    val id: Int,
    val title: String,
    val thumbnail: String,
    val short_description: String,
    val genre: String,
    val platform: String,
    val publisher: String,
    val developer: String,
    val release_dateval: String,

    )

interface JuegoApi {
    @GET("games")
    suspend fun obtenerJuegos(): List<Juego>
}