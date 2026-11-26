package com.example.serviciosestudiantilesuts.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.serviciosestudiantilesuts.viewmodel.ServiciosViewModel
import com.example.serviciosestudiantilesuts.ui.theme.*
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatriculaScreen(viewModel: ServiciosViewModel) {

    // Observamos si existe un perfil registrado.
    val estudiante by viewModel.estudiante.collectAsStateWithLifecycle()

    val cursos = viewModel.cursos

    var cursoSeleccionado by remember {
        mutableStateOf(cursos.first())
    }

    var menuExpandido by remember { mutableStateOf(false) }
    var tieneBeca by remember { mutableStateOf(false) }
    var tieneIcetex by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // Encabezado del módulo.
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = VerdePrincipal
            )
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text("🎓", fontSize = 36.sp)

                Text(
                    text = "Matrícula extracurricular",
                    color = Blanco,
                    style = MaterialTheme.typography.headlineSmall
                )

                Text(
                    text = "Selecciona tu próximo curso",
                    color = VerdeClaro
                )
            }
        }

        // Selección del curso y visualización de su costo.
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Blanco
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "Seleccionar curso",
                    style = MaterialTheme.typography.titleLarge
                )

                ExposedDropdownMenuBox(
                    expanded = menuExpandido,
                    onExpandedChange = {
                        menuExpandido = it
                    }
                ) {

                    OutlinedTextField(
                        value = cursoSeleccionado.nombre,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Curso extracurricular") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = menuExpandido
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(14.dp)
                    )

                    ExposedDropdownMenu(
                        expanded = menuExpandido,
                        onDismissRequest = {
                            menuExpandido = false
                        }
                    ) {

                        cursos.forEach { curso ->

                            DropdownMenuItem(
                                text = { Text(curso.nombre) },
                                onClick = {
                                    cursoSeleccionado = curso
                                    menuExpandido = false
                                    mensaje = ""
                                }
                            )
                        }
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = VerdeClaro
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {

                        Text(
                            text = "Costo base del curso",
                            color = VerdePrincipal
                        )

                        Text(
                            text = formatoPrecio(
                                cursoSeleccionado.costoBase
                            ),
                            color = VerdePrincipal,
                            style = MaterialTheme.typography.headlineLarge
                        )

                        Text(
                            text = "Pesos colombianos",
                            color = TextoSecundario,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        // Beneficios financieros.
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Blanco
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "Beneficios financieros",
                    style = MaterialTheme.typography.titleLarge
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Checkbox(
                        checked = tieneBeca,
                        onCheckedChange = {
                            tieneBeca = it
                            mensaje = ""
                        }
                    )

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Beca de Excelencia UTS",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "50% de descuento",
                            color = VerdeAcento
                        )
                    }
                }

                HorizontalDivider()

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Financiación Icetex",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "5% de recargo administrativo",
                            color = TextoSecundario,
                            fontSize = 13.sp
                        )
                    }

                    Switch(
                        checked = tieneIcetex,
                        onCheckedChange = {
                            tieneIcetex = it
                            mensaje = ""
                        }
                    )
                }
            }
        }

        // Advertencia si no existe un perfil.
        if (estudiante == null) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {

                Text(
                    text = "⚠ Debes registrar tu perfil académico antes de liquidar.",
                    modifier = Modifier.padding(16.dp),
                    color = RojoError
                )
            }
        }

        // Los cálculos se realizan exclusivamente en el ViewModel.
        Button(
            onClick = {

                val liquidado = viewModel.liquidarMatricula(
                    cursoSeleccionado,
                    tieneBeca,
                    tieneIcetex
                )

                mensaje = if (liquidado) {
                    "✓ Matrícula liquidada correctamente"
                } else {
                    "Debes registrar tu perfil"
                }
            },

            enabled = estudiante != null,

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            shape = RoundedCornerShape(16.dp)
        ) {

            Text(
                text = "Liquidar matrícula",
                fontSize = 16.sp
            )
        }

        if (mensaje.isNotEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = VerdeClaro
                )
            ) {

                Text(
                    text = mensaje,
                    modifier = Modifier.padding(16.dp),
                    color = VerdePrincipal
                )
            }
        }
    }
}

// Formato visual de los precios.
// No realiza cálculos financieros.
private fun formatoPrecio(valor: Double): String {

    val formato = NumberFormat.getNumberInstance(
        Locale("es", "CO")
    )

    formato.maximumFractionDigits = 2

    return "$ ${formato.format(valor)}"
}