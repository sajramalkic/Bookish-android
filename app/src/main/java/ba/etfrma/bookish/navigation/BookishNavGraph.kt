package ba.etfrma.bookish.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ba.etfrma.bookish.ui.theme.screens.BookDetailsScreen
import ba.etfrma.bookish.ui.theme.screens.HomeScreen

@Composable
fun BookishNavGraph(
    startText: String? = null
) {
    val navController =
        rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                navController = navController,
                initialSearch = startText.orEmpty()
            )
        }

        composable(
            route = "details/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val id =
                backStackEntry.arguments
                    ?.getString("id")
                    ?.let(Uri::decode)
                    .orEmpty()

            BookDetailsScreen(
                id = id,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}