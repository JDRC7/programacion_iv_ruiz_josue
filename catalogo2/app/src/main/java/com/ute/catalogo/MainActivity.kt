// MainActivity.kt
package com.ute.catalogo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.ute.catalogo.ui.Paso01_ViewModelScreen
import com.ute.catalogo.ui.Paso02_UiStateScreen
import com.ute.catalogo.ui.Paso03_NavigationScreenRuiz

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                // ◀ CAMBIA AQUÍ para probar cada paso (quita el // de uno solo):
                // Paso01_ViewModelScreen()
                // Paso02_UiStateScreen()
                Paso03_NavigationScreenRuiz()
            }
        }
    }
}