package com.ute.catalogo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ute.catalogo.model.productosDeMuestra

@Composable
fun DetalleProductoSimple(productoId: Int, onVolver: () -> Unit) {
    val producto = productosDeMuestra.find { it.id == productoId }

    Box(
        modifier         = Modifier.fillMaxSize().padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        if (producto == null) {
            Text("Producto #$productoId no encontrado")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    producto.nombre,
                    style      = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text("Categoría: ${producto.categoria}")
                Text(
                    "Precio: $${"%.2f".format(producto.precio)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text("Stock: ${producto.stock}")
                OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Volver a la lista")
                }
            }
        }
    }
}