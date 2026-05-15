package com.example.gymtrackerpro.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gymtrackerpro.data.model.Rutina
import com.example.gymtrackerpro.ui.components.GymEmptyState
import com.example.gymtrackerpro.ui.components.GymScreenBackground
import com.example.gymtrackerpro.ui.components.GymTopAppBar
import com.example.gymtrackerpro.viewmodel.RutinaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaRutinasScreen(
    usuarioId: Int,
    viewModel: RutinaViewModel,
    onNavigateToAgregar: () -> Unit,
    onNavigateToDetalle: (Int) -> Unit,
    onBack: () -> Unit
) {
    val rutinas by viewModel.getRutinas(usuarioId).collectAsState(initial = emptyList())
    var busqueda by remember { mutableStateOf("") }
    var mostrarBusqueda by remember { mutableStateOf(false) }

    val rutinasFiltradas = remember(rutinas, busqueda) {
        if (busqueda.isBlank()) rutinas
        else rutinas.filter {
            it.nombre.contains(busqueda, ignoreCase = true) ||
                it.grupoMuscular.contains(busqueda, ignoreCase = true)
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            GymTopAppBar(
                title = "Mis rutinas",
                navigationIcon = Icons.AutoMirrored.Filled.ArrowBack,
                onNavigationClick = onBack,
                actions = {
                    IconButton(onClick = { mostrarBusqueda = !mostrarBusqueda }) {
                        Icon(Icons.Default.Search, contentDescription = "Buscar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAgregar,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar rutina")
            }
        }
    ) { padding ->
        GymScreenBackground {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                AnimatedVisibility(visible = mostrarBusqueda) {
                    OutlinedTextField(
                        value = busqueda,
                        onValueChange = { busqueda = it },
                        label = { Text("Buscar por ejercicio o grupo") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium
                    )
                }

                if (rutinasFiltradas.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        GymEmptyState(
                            title = "Sin rutinas",
                            message = "Pulsa + para crear tu primer entrenamiento"
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(rutinasFiltradas, key = { it.id }) { rutina ->
                            RutinaListCard(
                                rutina = rutina,
                                onEdit = { onNavigateToDetalle(rutina.id) },
                                onDelete = { viewModel.eliminarRutina(rutina) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RutinaListCard(
    rutina: Rutina,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        // USAMOS SURFACE PARA QUE SE ADAPTE AL MODO OSCURO
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = CardDefaults.outlinedCardBorder() // Añade un borde sutil para mejor definición
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = rutina.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row {
                    IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = "Editar",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Eliminar",
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            if (rutina.grupoMuscular.isNotBlank()) {
                // CHIP CON COLORES DINÁMICOS BASADOS EN EL TEMA
                val chipContainerColor = when (rutina.grupoMuscular.lowercase()) {
                    "pecho" -> MaterialTheme.colorScheme.primaryContainer
                    "pierna" -> Color(0xFFE8F5E9)
                    "brazo", "biceps", "triceps" -> Color(0xFFFFF3E0)
                    else -> MaterialTheme.colorScheme.surfaceVariant
                }
                val chipContentColor = when (rutina.grupoMuscular.lowercase()) {
                    "pecho" -> MaterialTheme.colorScheme.onPrimaryContainer
                    "pierna" -> Color(0xFF2E7D32)
                    "brazo", "biceps", "triceps" -> Color(0xFFE65100)
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }

                Surface(
                    color = chipContainerColor,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    Text(
                        text = rutina.grupoMuscular,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = chipContentColor,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            val infoText = buildString {
                if (rutina.series.isNotBlank()) append("${rutina.series} series")
                if (rutina.repeticiones.isNotBlank()) {
                    if (isNotEmpty()) append(" × ")
                    append("${rutina.repeticiones} reps")
                }
                if (rutina.peso.isNotBlank()) {
                    if (isNotEmpty()) append(" · ")
                    append("${rutina.peso} kg")
                }
                if (rutina.fecha.isNotBlank()) {
                    if (isNotEmpty()) append(" · ")
                    append(rutina.fecha)
                }
            }

            if (infoText.isNotBlank()) {
                Text(
                    text = infoText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
