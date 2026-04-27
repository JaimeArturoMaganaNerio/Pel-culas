package screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dummy.myMovie

@Composable
fun SimpleMovieDetailScreen(
    movieId: Int,
    onBackClick: () -> Unit // Función para regresar
) {
    // Buscamos la película por su ID
    val movie = myMovie.find { it.id == movieId }

    Scaffold { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Button(onClick = onBackClick) {
                Text("Regresar")
            }
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = movie?.nombre ?: "No encontrada", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = movie?.sinopsis ?: "")
        }
    }
}