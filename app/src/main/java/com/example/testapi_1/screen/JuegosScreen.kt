package com.example.testapi_1.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.testapi_1.model.Juego
import com.example.testapi_1.viewmodel.JuegosUIState
import com.example.testapi_1.viewmodel.JuegosViewModel

@Composable
fun JuegosScreen(viewModel: JuegosViewModel = viewModel(), modifier: Modifier) {
    // Implementation for the Juegos screen
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when (val state = uiState) {
        JuegosUIState.Carga -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is JuegosUIState.Cumplido -> {
            LazyColumn {
                items(state.juegos, key = { it.id }) { juego ->
                    JuegosCard(juego = juego)
                }
            }
        }

        is JuegosUIState.Error -> {
            Text("Error")

        }
    }

}

@Composable
fun JuegosCard(juego: Juego) {
    Card(modifier = Modifier.fillMaxWidth()) {

        Row(modifier = Modifier.padding(8.dp)) {

            AsyncImage(
                model = juego.thumbnail,
                contentDescription = null,
                modifier = Modifier.size(80.dp).clip(RoundedCornerShape(16.dp)),
                alignment = Alignment.Center,
                contentScale = ContentScale.Crop,
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.fillMaxWidth()) {
                Text(
                    text = juego.id.toString()
                )
                Text(
                    text = juego.genre
                )
                Text(
                    text = juego.title
                )
                Text(
                    text = juego.developer
                )
                Text(
                    text = juego.platform
                )
                Text(
                    text = juego.publisher
                )

            }


        }

    }

}