package com.example.serviciosestudiantilesuts.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.serviciosestudiantilesuts.viewmodel.ServiciosViewModel
import com.example.serviciosestudiantilesuts.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen(viewModel: ServiciosViewModel) {

    // Observamos el estado publicado por el ViewModel.
    val estudiante by viewModel.estudiante.collectAsStateWithLifecycle()

    var nombre by remember {
        mutableStateOf(estudiante?.nombre ?: "")
    }

    var codigo by remember {
        mutableStateOf(estudiante?.codigo ?: "")
    }

    var facultad by remember {
        mutableStateOf(estudiante?.facultad ?: "")
    }

    var menuExpandido by remember { mutableStateOf(false) }
    var intentoGuardar by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }
    var registroCorrecto by remember { mutableStateOf(false) }

    val facultades = listOf(
        "Ingenierías",
        "Ciencias Socioeconómicas"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // Tarjeta de presentación del módulo.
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

                Text("👤", fontSize = 36.sp)

                Text(
                    text = "Mi perfil académico",
                    color = Blanco,
                    style = MaterialTheme.typography.headlineSmall
                )

                Text(
                    text = "Gestiona tu información estudiantil",
                    color = VerdeClaro
                )
            }
        }

        // Formulario de registro.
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
                    text = "Información personal",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Completa los siguientes datos.",
                    color = TextoSecundario
                )

                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre completo") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true,
                    isError = intentoGuardar && nombre.isBlank()
                )

                OutlinedTextField(
                    value = codigo,
                    onValueChange = { codigo = it },
                    label = { Text("Código estudiantil") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true,
                    isError = intentoGuardar && codigo.isBlank()
                )

                // Selector de facultades.
                ExposedDropdownMenuBox(
                    expanded = menuExpandido,
                    onExpandedChange = { menuExpandido = it }
                ) {

                    OutlinedTextField(
                        value = facultad,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Facultad") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = menuExpandido
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(14.dp),
                        isError = intentoGuardar && facultad.isBlank()
                    )

                    ExposedDropdownMenu(
                        expanded = menuExpandido,
                        onDismissRequest = {
                            menuExpandido = false
                        }
                    ) {
                        facultades.forEach { opcion ->

                            DropdownMenuItem(
                                text = { Text(opcion) },
                                onClick = {
                                    facultad = opcion
                                    menuExpandido = false
                                }
                            )
                        }
                    }
                }

                // La lógica del registro permanece en el ViewModel.
                Button(
                    onClick = {

                        intentoGuardar = true

                        registroCorrecto =
                            viewModel.registrarEstudiante(
                                nombre,
                                codigo,
                                facultad
                            )

                        mensaje = if (registroCorrecto) {
                            "✓ Perfil guardado correctamente"
                        } else {
                            "Completa todos los campos"
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),

                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Guardar perfil")
                }

                if (mensaje.isNotEmpty()) {

                    Text(
                        text = mensaje,
                        color = if (registroCorrecto) {
                            VerdePrincipal
                        } else {
                            RojoError
                        }
                    )
                }
            }
        }

        // Información registrada por el ViewModel.
        estudiante?.let { perfil ->

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = VerdeClaro
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "✓ Perfil registrado",
                        color = VerdePrincipal,
                        style = MaterialTheme.typography.titleLarge
                    )

                    HorizontalDivider()

                    DatoPerfil("Nombre", perfil.nombre)
                    DatoPerfil("Código", perfil.codigo)
                    DatoPerfil("Facultad", perfil.facultad)

                    DatoPerfil(
                        "Correo institucional",
                        perfil.correoInstitucional
                    )
                }
            }
        }
    }
}

@Composable
private fun DatoPerfil(
    etiqueta: String,
    valor: String
) {
    Column {
        Text(
            text = etiqueta,
            color = TextoSecundario,
            fontSize = 12.sp
        )

        Text(
            text = valor,
            fontWeight = FontWeight.SemiBold,
            color = TextoOscuro
        )
    }
}