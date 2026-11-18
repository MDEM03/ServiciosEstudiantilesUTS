package com.example.serviciosestudiantilesuts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.serviciosestudiantilesuts.ui.PerfilScreen
import com.example.serviciosestudiantilesuts.ui.MatriculaScreen
import com.example.serviciosestudiantilesuts.ui.HistorialScreen
import com.example.serviciosestudiantilesuts.ui.theme.ServiciosEstudiantilesUTSTheme
import com.example.serviciosestudiantilesuts.viewmodel.ServiciosViewModel

// ACTIVIDAD PRINCIPAL DE LA APLICACIÓN
// Conecta los tres módulos mediante una navegación sencilla.
// Todas las pantallas comparten el mismo ViewModel.

class MainActivity : ComponentActivity() {

    // Creamos una única instancia del ViewModel.
    // Así los datos se conservan al cambiar entre módulos.
    private val serviciosViewModel: ServiciosViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Inicializamos la interfaz utilizando Jetpack Compose.
        setContent {
            ServiciosEstudiantilesUTSTheme {

                // Mostramos el contenedor principal.
                AplicacionUTS(serviciosViewModel)
            }
        }
    }
}

// CONTENEDOR PRINCIPAL
// Permite navegar entre los tres módulos del proyecto.

@Composable
fun AplicacionUTS(viewModel: ServiciosViewModel) {

    // Controla qué pantalla está seleccionada.
    // 0 = Perfil, 1 = Matrícula, 2 = Historial.
    var pantallaActual by remember {
        mutableIntStateOf(0)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),

        // BARRA SUPERIOR
// statusBarsPadding evita que el título se superponga
// con la cámara, la hora y los iconos del sistema.
        topBar = {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding(),
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "Servicios Estudiantiles UTS",
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
        },

        // Barra inferior con los tres botones de navegación.
        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = pantallaActual == 0,
                    onClick = { pantallaActual = 0 },
                    icon = { Text("1") },
                    label = { Text("Perfil") }
                )

                NavigationBarItem(
                    selected = pantallaActual == 1,
                    onClick = { pantallaActual = 1 },
                    icon = { Text("2") },
                    label = { Text("Matrícula") }
                )

                NavigationBarItem(
                    selected = pantallaActual == 2,
                    onClick = { pantallaActual = 2 },
                    icon = { Text("3") },
                    label = { Text("Historial") }
                )
            }
        }
    ) { paddingValues ->

        // Contenedor que respeta el espacio de las barras.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            // Mostramos la pantalla seleccionada.
            // Las tres reciben el mismo ViewModel.
            when (pantallaActual) {

                0 -> PerfilScreen(viewModel)

                1 -> MatriculaScreen(viewModel)

                2 -> HistorialScreen(viewModel)
            }
        }
    }
}
