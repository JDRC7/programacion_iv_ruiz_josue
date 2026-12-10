package com.ute.catalogo.ui


import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Inventory
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ute.catalogo.viewmodel.ProductosViewModelRuizPaso2

// ── Definición de rutas ──────────────────────────────────────────────────────
sealed class Ruta(val path: String) {
    object Lista   : Ruta("productos")
    object Detalle : Ruta("productos/{id}") {
        fun conId(id: Int) = "productos/$id"
    }
    object Perfil  : Ruta("perfil")
}

data class ItemNav(
    val ruta:          Ruta,
    val etiqueta:      String,
    val iconoActivo:   ImageVector,
    val iconoInactivo: ImageVector
)

// ── Composable raíz del paso 3 ───────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Paso03_NavigationScreenRuiz() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual     = backStackEntry?.destination?.route

    val itemsNav = listOf(
        ItemNav(Ruta.Lista,  "Productos", Icons.Filled.Inventory,     Icons.Outlined.Inventory),
        ItemNav(Ruta.Perfil, "Perfil",    Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle),
    )

    val rutasConBar = listOf(Ruta.Lista.path, Ruta.Perfil.path)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (rutaActual) {
                            Ruta.Lista.path  -> "Catálogo"
                            Ruta.Perfil.path -> "Perfil"
                            else             -> "Detalle"
                        },
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    if (rutaActual !in rutasConBar) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            if (rutaActual in rutasConBar) {
                NavigationBar {
                    itemsNav.forEach { item ->
                        val sel = rutaActual == item.ruta.path
                        NavigationBarItem(
                            selected = sel,
                            onClick  = {
                                navController.navigate(item.ruta.path) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState    = true
                                }
                            },
                            icon  = {
                                Icon(
                                    if (sel) item.iconoActivo else item.iconoInactivo,
                                    item.etiqueta
                                )
                            },
                            label = { Text(item.etiqueta) }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController    = navController,
            startDestination = Ruta.Lista.path,
            modifier         = Modifier.padding(paddingValues)
        ) {
            composable(Ruta.Lista.path) {
                val vm: ProductosViewModelRuizPaso2 = viewModel()
                val uiState  by vm.uiState.collectAsStateWithLifecycle()
                val busqueda by vm.busqueda.collectAsStateWithLifecycle()

                ListaProductosContent(
                    uiState      = uiState,
                    busqueda     = busqueda,
                    onBusqueda   = { vm.actualizarBusqueda(it) },
                    onRecargar   = { vm.recargar() },
                    onVerDetalle = { id ->
                        navController.navigate(Ruta.Detalle.conId(id))
                    }
                )
            }

            composable(
                route     = Ruta.Detalle.path,
                arguments = listOf(
                    navArgument("id") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                DetalleProductoSimple(
                    productoId = id,
                    onVolver   = { navController.popBackStack() }
                )
            }

            composable(Ruta.Perfil.path) {
                PantallaPerfilSimple()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso03_Preview() {
    MaterialTheme { Paso03_NavigationScreenRuiz() }
}