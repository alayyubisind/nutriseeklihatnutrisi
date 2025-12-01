package al.mat.nutriseek.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import al.mat.nutriseek.ui.SearchScreen
import al.mat.nutriseek.ui.NutritionScreen

sealed class Routes(val route: String) {
    object Search : Routes("search_screen")

    object Nutrition : Routes("nutrition_screen/{foodName}") {
        fun passFoodName(foodName: String) =
            "nutrition_screen/$foodName"
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.Search.route
    ) {
        composable(Routes.Search.route) {
            SearchScreen(
                onNavigateToNutrition = { foodName ->
                    // FIX: encode supaya spasi tidak bikin error
                    navController.navigate(
                        Routes.Nutrition.passFoodName(Uri.encode(foodName))
                    )
                }
            )
        }


        composable(Routes.Nutrition.route) { backStackEntry ->
            val encoded = backStackEntry.arguments?.getString("foodName") ?: ""
            val foodName = Uri.decode(encoded)  // FIX decode

            NutritionScreen(
                foodName = foodName,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
