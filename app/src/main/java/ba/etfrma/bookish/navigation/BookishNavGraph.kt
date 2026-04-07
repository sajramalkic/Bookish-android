package ba.etfrma.bookish.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
import ba.etfrma.bookish.ui.theme.screens.HomeScreen
import ba.etfrma.bookish.ui.theme.screens.BookDetailsScreen
import ba.etfrma.bookish.data.BookStaticData


@Composable
fun BookishNavGraph(startText: String? = null) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(
                navController = navController,
                initialSearch = startText ?: ""
            )
        }

        composable(
            route = "details/{title}",
            arguments = listOf(navArgument("title") {
                type = NavType.StringType
            })
        ) { backStackEntry ->

            val title = backStackEntry.arguments?.getString("title") ?: ""

            val book = BookStaticData.getSampleBooks()
                .firstOrNull {
                    it.title.equals(title, ignoreCase = true)
                }

            if (book != null) {
                BookDetailsScreen(
                    book = book,
                    onBack = { navController.popBackStack() }
                )
            } else {
                Text("Book not found")
            }
        }
    }
}