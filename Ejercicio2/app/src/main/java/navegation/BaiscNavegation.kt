package navegation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import screen.ColorDetailsScreen
import screen.ColorListScreen


@Composable
fun BasicNavegation(){

    val backStack = rememberNavBackStack(AppRoutes.ColorListScreen)

    NavDisplay(
        backStack = backStack,
        onBack = {
            //navegacion hacia atras
            backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {

            entry <AppRoutes.ColorListScreen>{
                ColorListScreen(
                    onColorClick = { colorName ->
                        backStack.add(AppRoutes.ColorDetailsScren( colorName = colorName))
                    }
                )
            }
            entry <AppRoutes.ColorDetailsScren>{ key ->
                ColorDetailsScreen(colorName = key.colorName )
            }

        }
    )



}