package com.example.gymtrackerpro.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gymtrackerpro.ui.components.GymScreenBackground
import com.example.gymtrackerpro.ui.components.MenuDashboardCard
import com.example.gymtrackerpro.ui.components.UserAvatar
import com.example.gymtrackerpro.ui.components.userInitials
import com.example.gymtrackerpro.ui.theme.*
import com.example.gymtrackerpro.viewmodel.UsuarioViewModel
import kotlinx.coroutines.launch

private data class DashboardItem(
    val title: String,
    val icon: ImageVector,
    val containerColor: Color,
    val iconTint: Color,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuPrincipalScreen(
    usuarioId: Int,
    usuarioViewModel: UsuarioViewModel,
    onNavigateToLista: () -> Unit,
    onNavigateToAgregar: () -> Unit,
    onNavigateToPerfil: () -> Unit,
    onLogout: () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val usuario by usuarioViewModel.obtenerUsuario(usuarioId).collectAsState(initial = null)
    val isDark = isSystemInDarkTheme()

    val nombreMostrar = usuario?.nombre?.substringBefore(" ") ?: "Usuario"
    val iniciales = usuario?.nombre?.let { userInitials(it) } ?: "?"

    // Lógica de colores adaptables para solucionar los errores de las tarjetas
    val dashboardItems = listOf(
        DashboardItem(
            "Agregar rutina", 
            Icons.Default.Add, 
            if (isDark) CardBlueDark else CardBlue, 
            if (isDark) Color(0xFF90CAF9) else GymPrimary, 
            onNavigateToAgregar
        ),
        DashboardItem(
            "Mis rutinas", 
            Icons.Default.List, 
            if (isDark) CardGreenDark else CardGreen, 
            if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32), 
            onNavigateToLista
        ),
        DashboardItem(
            "Mi perfil", 
            Icons.Default.Person, 
            if (isDark) CardOrangeDark else CardOrange, 
            if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100), 
            onNavigateToPerfil
        ),
        DashboardItem(
            "Cerrar sesión", 
            Icons.Default.Logout, 
            if (isDark) CardPinkDark else CardPink, 
            if (isDark) Color(0xFFF06292) else Color(0xFFC2185B), 
            onLogout
        )
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(modifier = Modifier.padding(24.dp)) {
                    UserAvatar(initials = iniciales)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = usuario?.nombre ?: "Usuario",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = usuario?.email ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Inicio") },
                    selected = true,
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() } },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Mis rutinas") },
                    selected = false,
                    icon = { Icon(Icons.Default.List, contentDescription = null) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        onNavigateToLista()
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Cerrar sesión") },
                    selected = false,
                    icon = { Icon(Icons.Default.Logout, contentDescription = null) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        onLogout()
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("GymTracker Pro", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        ) { padding ->
            GymScreenBackground {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    Text(
                        text = "Hola,",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = nombreMostrar,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(dashboardItems, key = { it.title }) { item ->
                            MenuDashboardCard(
                                title = item.title,
                                icon = item.icon,
                                containerColor = item.containerColor,
                                iconTint = item.iconTint,
                                onClick = item.onClick,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }
}
