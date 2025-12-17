package id.antasari.p5datasave_230104040085.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object SharedPrefs : Screen("sp")
    object Files : Screen("files")
    object About : Screen("about")
}
