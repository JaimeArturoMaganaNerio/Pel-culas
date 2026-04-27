package main

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import screen.SimpleMovieDetailScreen
import screen.SimpleMovieListScreen

@Composable
fun MyNavigationApp() {
    // 1. Definimos la pila de navegación (BackStack) y le decimos cuál es la pantalla inicial
    val backStack = rememberNavBackStack(appRoutes.Home)

    // 2. NavDisplay es el contenedor que mostrará la pantalla actual
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() }, // Qué hacer si se presiona el botón físico de atrás del celular

        // 3. entryProvider es el "mapa" que conecta nuestras rutas con nuestras funciones Composable
        entryProvider = entryProvider {

            // Si la ruta actual es 'Home'...
            entry<appRoutes.Home> {
                SimpleMovieListScreen(
                    onMovieClick = { id ->
                        // Agregamos la nueva pantalla a la cima de la pila
                        backStack.add(appRoutes.Detail(movieId = id))
                    }
                )
            }

            // Si la ruta actual es 'Detail'...
            entry<appRoutes.Detail> { route ->
                SimpleMovieDetailScreen(
                    movieId = route.movieId, // Extraemos el ID directamente del objeto de la ruta
                    onBackClick = {
                        // Quitamos esta pantalla de la cima de la pila para regresar
                        backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}