package com.ute.techdash.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Grade
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PermMedia
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

private data class DestinoMp(
    val ruta: String,
    val titulo: String,
    val descripcion: String,
    val icono: ImageVector
)

/**
 * Dashboard principal del modo _mp enfocado en el Sistema de Calificación de Notas,
 * materias, evaluaciones, reportes y notificaciones académicas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDashboardMp(navController: NavController) {
    val destinos = listOf(
        DestinoMp("streaming_mp", "Clases en Vivo", "Tutorías y revisiones grabadas", Icons.Default.LiveTv),
        DestinoMp("audio_mp", "Audio Retroalimentación", "Notas de voz y resúmenes de clase", Icons.Default.Headphones),
        DestinoMp("multimedia_mp", "Evidencias y Actas", "Escaneo de exámenes y respaldo", Icons.Default.PermMedia),
        DestinoMp("notificaciones_mp", "Alertas de Notas", "Publicación de calificaciones y fechas", Icons.Default.NotificationsActive),
        DestinoMp("fcm_mp", "Avisos Académicos", "Notificaciones por materia y paralelo", Icons.Default.CloudQueue),
        DestinoMp("gps_mp", "Ubicación Campus", "Aulas, laboratorios y facultades", Icons.Default.LocationOn),
        DestinoMp("sensores_mp", "Ambiente Aula", "Control de iluminación en evaluaciones", Icons.Default.Sensors),
        DestinoMp("hardware_mp", "Terminal Docente", "Estado de red y registro de notas", Icons.Default.Dashboard),
        DestinoMp("permisos_mp", "Permisos Académicos", "Cámara, ubicación y notificaciones", Icons.Default.Security),
        DestinoMp("ajustes_mp", "Ajustes del Sistema", "Período lectivo, ponderación y escalas", Icons.Default.Settings)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TechDash · Sistema de Notas", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = MaterialTheme.shapes.extraLarge,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(64.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Grade,
                        contentDescription = null,
                        modifier = Modifier.size(36.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Sistema de Calificación de Notas",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Gestión de materias, evaluaciones, promedios y actas",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(destinos) { destino ->
                    ElevatedCard(
                        onClick = { navController.navigate(destino.ruta) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.secondaryContainer,