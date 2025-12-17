package id.antasari.p5datasave_230104040085

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.antasari.p5datasave_230104040085.navigation.NavGraph
import id.antasari.p5datasave_230104040085.navigation.Screen
import id.antasari.p5datasave_230104040085.ui.theme.KevaTheme

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KevaTheme {
                val navController = rememberNavController()

                // Daftar item di Bottom Navigation
                val items = listOf(
                    BottomNavItem("Home", Screen.Home.route, Icons.Default.Home),
                    BottomNavItem("SP", Screen.SharedPrefs.route, Icons.Default.Settings),
                    BottomNavItem("Files", Screen.Files.route, Icons.Default.Folder),
                    BottomNavItem("About", Screen.About.route, Icons.Default.Info)
                )

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Keva") }
                        )
                    },
                    bottomBar = {
                        NavigationBar {
                            val navBackStackEntry by navController.currentBackStackEntryAsState()
                            val currentRoute = navBackStackEntry?.destination?.route
                            items.forEach { item ->
                                NavigationBarItem(
                                    selected = currentRoute == item.route,
                                    onClick = {
                                        navController.navigate(item.route) {
                                            popUpTo(Screen.Home.route) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = { Icon(item.icon, contentDescription = item.label) },
                                    label = { Text(item.label) }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    // Terapkan padding bawaan Scaffold ke konten utama
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        NavGraph(navController = navController)
                    }
                }
            }
        }
    }
}

data class BottomNavItem(
    val label: String,
    val route: String,
    val icon: ImageVector
)
