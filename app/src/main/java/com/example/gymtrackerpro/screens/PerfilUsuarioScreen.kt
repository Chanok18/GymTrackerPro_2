package com.example.gymtrackerpro.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gymtrackerpro.ui.components.GymScreenBackground
import com.example.gymtrackerpro.ui.components.GymTopAppBar
import com.example.gymtrackerpro.ui.components.ProfileInfoRow
import com.example.gymtrackerpro.ui.components.ProfileStatCard
import com.example.gymtrackerpro.ui.components.UserAvatar
import com.example.gymtrackerpro.ui.components.userInitials
import com.example.gymtrackerpro.ui.theme.GymError
import com.example.gymtrackerpro.viewmodel.RutinaViewModel
import com.example.gymtrackerpro.viewmodel.UsuarioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilUsuarioScreen(
    usuarioId: Int,
    viewModel: UsuarioViewModel,
    rutinaViewModel: RutinaViewModel,
    onBack: () -> Unit,
    onLogout: () -> Unit
) {
    val usuario by viewModel.obtenerUsuario(usuarioId).collectAsState(initial = null)
    val rutinas by rutinaViewModel.getRutinas(usuarioId).collectAsState(initial = emptyList())

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            GymTopAppBar(
                title = "Mi perfil",
                navigationIcon = Icons.AutoMirrored.Filled.ArrowBack,
                onNavigationClick = onBack
            )
        }
    ) { padding ->
        GymScreenBackground {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                usuario?.let { user ->
                    UserAvatar(initials = userInitials(user.nombre))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = user.nombre,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "@${user.email.substringBefore("@")}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ProfileStatCard(
                            value = rutinas.size.toString(),
                            label = "Rutinas",
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatCard(
                            value = rutinas.sumOf { it.descripcion.length }.toString(),
                            label = "Caracteres en notas",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Column(modifier = Modifier.fillMaxWidth()) {
                        ProfileInfoRow(
                            label = "Email",
                            value = user.email,
                            icon = Icons.Default.Email
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
                        ProfileInfoRow(
                            label = "Nombre",
                            value = user.nombre,
                            icon = Icons.Default.Person
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    OutlinedButton(
                        onClick = onLogout,
                        modifier = Modifier.fillMaxWidth(),
                        border = BorderStroke(1.dp, GymError),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = GymError)
                    ) {
                        Icon(
                            Icons.Default.Logout,
                            contentDescription = null,
                            tint = GymError,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text("Cerrar sesión", color = GymError)
                    }
                }
            }
        }
    }
}
