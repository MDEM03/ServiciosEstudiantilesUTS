package com.example.serviciosestudiantilesuts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.serviciosestudiantilesuts.ui.PerfilScreen
import com.example.serviciosestudiantilesuts.ui.MatriculaScreen
import com.example.serviciosestudiantilesuts.ui.HistorialScreen
import com.example.serviciosestudiantilesuts.ui.theme.*
import com.example.serviciosestudiantilesuts.viewmodel.ServiciosViewModel

class MainActivity : ComponentActivity() {

    // ViewModel compartido por los tres módulos.
    private val serviciosViewModel: ServiciosViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ServiciosEstudiantilesUTSTheme {
                AplicacionUTS(serviciosViewModel)
            }
        }
    }
}

@Composable
fun AplicacionUTS(viewModel: ServiciosViewModel) {

    // Conserva la pantalla seleccionada.
    var pantallaActual by rememberSaveable {
        mutableIntStateOf(0)
    }

    val nombres = listOf(
        "Perfil",
        "Matrícula",
        "Historial"
    )

    val iconos = listOf(
        "👤",
        "🎓",
        "📋"
    )

    Scaffold(

        containerColor = FondoClaro,

        topBar = {

            // Encabezado institucional.
            Surface(
                color = VerdePrincipal,
                shadowElevation = 6.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(
                                Blanco,
                                RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "UTS",
                            color = VerdePrincipal,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 19.sp
                        )
                    }

                    Spacer(Modifier.width(14.dp))

                    Column {
                        Text(
                            text = "Servicios Estudiantiles",
                            color = Blanco,
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp
                        )

                        Text(
                            text = "Portal académico UTS",
                            color = VerdeClaro,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        },

        bottomBar = {

            NavigationBar(
                containerColor = Blanco,
                tonalElevation = 8.dp
            ) {

                nombres.forEachIndexed { indice, nombre ->

                    NavigationBarItem(
                        selected = pantallaActual == indice,

                        onClick = {
                            pantallaActual = indice
                        },

                        icon = {
                            Text(
                                text = iconos[indice],
                                fontSize = 23.sp
                            )
                        },

                        label = {
                            Text(nombre)
                        },

                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = VerdePrincipal,
                            selectedTextColor = VerdePrincipal,
                            indicatorColor = VerdeClaro,
                            unselectedTextColor = TextoSecundario
                        )
                    )
                }
            }
        }

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            // Las tres pantallas reciben el mismo ViewModel.
            when (pantallaActual) {
                0 -> PerfilScreen(viewModel)
                1 -> MatriculaScreen(viewModel)
                2 -> HistorialScreen(viewModel)
            }
        }
    }
}