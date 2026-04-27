package screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dummy.myMovie

@Composable
fun SimpleMovieListScreen(
    // Recibimos una función (lambda) que nos dirá qué hacer cuando hagan clic.
    // Nosotros solo le pasamos el ID de la película.
    onMovieClick: (Int) -> Unit
) {
    Scaffold { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            items(myMovie) { movie ->
                Text(
                    text = movie.nombre,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onMovieClick(movie.id) } // Aquí disparamos la navegación
                        .padding(16.dp)
                )
                HorizontalDivider()
            }
        }
    }
}