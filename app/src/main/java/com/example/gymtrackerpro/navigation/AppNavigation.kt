package com.example.gymtrackerpro.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gymtrackerpro.data.local.AppDatabase
import com.example.gymtrackerpro.data.repository.RutinaRepository
import com.example.gymtrackerpro.data.repository.UsuarioRepository
import com.example.gymtrackerpro.screens.*
import com.example.gymtrackerpro.viewmodel.LoginViewModel
import com.example.gymtrackerpro.viewmodel.RegistroViewModel
import com.example.gymtrackerpro.viewmodel.RutinaViewModel
import com.example.gymtrackerpro.viewmodel.UsuarioViewModel

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Registro : Screen("registro")
    object MenuPrincipal : Screen("menu/{usuarioId}") {
        fun createRoute(usuarioId: Int) = "menu/$usuarioId"
    }
    object AgregarRutina : Screen("agregar_rutina/{usuarioId}") {
        fun createRoute(usuarioId: Int) = "agregar_rutina/$usuarioId"
    }
    object ListaRutinas : Screen("lista_rutinas/{usuarioId}") {
        fun createRoute(usuarioId: Int) = "lista_rutinas/$usuarioId"
    }
    object DetalleRutina : Screen("detalle_rutina/{rutinaId}/{usuarioId}") {
        fun createRoute(rutinaId: Int, usuarioId: Int) = "detalle_rutina/$rutinaId/$usuarioId"
    }
    object Perfil : Screen("perfil/{usuarioId}") {
        fun createRoute(usuarioId: Int) = "perfil/$usuarioId"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    
    val database = remember { AppDatabase.getDatabase(context) }
    val usuarioRepository = remember { UsuarioRepository(database.usuarioDao()) }
    val rutinaRepository = remember { RutinaRepository(database.rutinaDao()) }

    val loginViewModel = remember { LoginViewModel(usuarioRepository) }
    val registroViewModel = remember { RegistroViewModel(usuarioRepository) }
    val rutinaViewModel = remember { RutinaViewModel(rutinaRepository) }
    val usuarioViewModel = remember { UsuarioViewModel(usuarioRepository) }

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = loginViewModel,
                onNavigateToMenu = { id -> 
                    navController.navigate(Screen.MenuPrincipal.createRoute(id)) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegistro = { navController.navigate(Screen.Registro.route) }
            )
        }

        composable(Screen.Registro.route) {
            RegistroScreen(
                viewModel = registroViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.MenuPrincipal.route,
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            MenuPrincipalScreen(
                usuarioId = usuarioId,
                usuarioViewModel = usuarioViewModel,
                onNavigateToLista = { navController.navigate(Screen.ListaRutinas.createRoute(usuarioId)) },
                onNavigateToAgregar = { navController.navigate(Screen.AgregarRutina.createRoute(usuarioId)) },
                onNavigateToPerfil = { navController.navigate(Screen.Perfil.createRoute(usuarioId)) },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.MenuPrincipal.route) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Screen.ListaRutinas.route,
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            ListaRutinasScreen(
                usuarioId = usuarioId,
                viewModel = rutinaViewModel,
                onNavigateToAgregar = { navController.navigate(Screen.AgregarRutina.createRoute(usuarioId)) },
                onNavigateToDetalle = { rutinaId -> 
                    navController.navigate(Screen.DetalleRutina.createRoute(rutinaId, usuarioId)) 
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.AgregarRutina.route,
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            AgregarRutinaScreen(
                usuarioId = usuarioId,
                viewModel = rutinaViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.DetalleRutina.route,
            arguments = listOf(
                navArgument("rutinaId") { type = NavType.IntType },
                navArgument("usuarioId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val rutinaId = backStackEntry.arguments?.getInt("rutinaId") ?: 0
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            DetalleRutinaScreen(
                rutinaId = rutinaId,
                usuarioId = usuarioId,
                viewModel = rutinaViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Perfil.route,
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            PerfilUsuarioScreen(
                usuarioId = usuarioId,
                viewModel = usuarioViewModel,
                rutinaViewModel = rutinaViewModel,
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.MenuPrincipal.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
