package navegation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface  AppRoutes : NavKey{

    @Serializable
    data object  ColorListScreen : AppRoutes

    data class ColorDetailsScren(

        val colorName : String ,
    ) : AppRoutes



}