import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


//las rutas DEBEN! heredar de NavKey
sealed class appRoutes : NavKey {

    //usamos data object porque la pantalla de inicio no necesita recibir parametros
    @Serializable
    data object Home : appRoutes()

    //usamos data class porque necesitamos pasarle el Id de las peliculas a esta pantalla
    @Serializable
    data class Detail(val movieId : Int) : appRoutes()


//NavKey es una interfaz que le dice a Nav3 que
// es un destino valido al que puede navegar

//@serializable permite que la clase se convierta a un formato
// que el sistema de navegacion pueda guardar y reconstruir


}