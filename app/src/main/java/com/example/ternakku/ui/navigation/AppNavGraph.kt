package com.example.ternakku.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.TernakApp
import com.example.ternakku.ui.screen.HewanFormScreen
import com.example.ternakku.ui.screen.HewanListScreen
import com.example.ternakku.ui.screen.LoginScreen
import com.example.ternakku.ui.screen.RegisterScreen

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HEWAN_LIST = "hewan_list"
    const val HEWAN_FORM = "hewan_form/{id}"
    fun hewanForm(id: Int = -1) = "hewan_form/$id"
}

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val app = LocalContext.current.applicationContext as TernakApp
    val startDestination = Routes.LOGIN

    val logout = {
        app.tokenManager.clear()
        navController.navigate(Routes.LOGIN) {
            popUpTo(navController.graph.id) { inclusive = true }
        }
        Unit
    }

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HEWAN_LIST) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateRegister = { navController.navigate(Routes.REGISTER) }
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = { navController.popBackStack() },
                onNavigateLogin = { navController.popBackStack() }
            )
        }

        composable(Routes.HEWAN_LIST) {
            HewanListScreen(
                onAdd = { navController.navigate(Routes.hewanForm()) },
                onEdit = { id -> navController.navigate(Routes.hewanForm(id)) },
                onLogout = { logout() }
            )
        }

        composable(
            route = Routes.HEWAN_FORM,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: -1
            HewanFormScreen(
                hewanId = id.takeIf { it != -1 },
                onBack = { navController.popBackStack() }
            )
        }
    }
}