package id.antasari.p5datasave_230104040085.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import id.antasari.p5datasave_230104040085.ui.screens.*

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier // ✅ Tambahkan modifier agar bisa nerima padding dari Scaffold
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier // ✅ Kirim modifier ke seluruh NavHost
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController, modifier = modifier)
        }
        composable(Screen.SharedPrefs.route) {
            SharedPrefsScreen(navController = navController)
        }
        composable(Screen.Files.route) {
            FilesScreen(navController = navController)
        }
        composable(Screen.About.route) {
            AboutScreen(navController = navController)
        }
    }
}
