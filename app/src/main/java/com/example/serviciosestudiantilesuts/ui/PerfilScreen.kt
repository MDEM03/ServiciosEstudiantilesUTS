package com.example.serviciosestudiantilesuts.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.serviciosestudiantilesuts.viewmodel.ServiciosViewModel

// MÓDULO 1: REGISTRO Y PERFIL ACADÉMICO
// Esta pantalla captura la información del estudiante.
// La lógica de negocio se ejecuta en el ViewModel.

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen(viewModel: ServiciosViewModel) {

    // Observa el StateFlow del estudiante respetando el ciclo de vida.
    val estudiante by viewModel.estudiante.collectAsStateWithLifecycle()

    // Estados locales para controlar los campos del formulario.
    var nombre by remember { mutableStateOf("") }
    var codigo by remember { mutableStateOf("") }
    var facultad by remember { mutableStateOf("") }

    // Controla la apertura del menú desplegable.
    var menuExpandido by remember { mutableStateOf(false) }

    // Indica si se intentó guardar el formulario.
    var intentoGuardar by remember { mutableStateOf(false) }

    // Mensaje que se muestra después de presionar Guardar.
    var mensaje by remember { mutableStateOf("") }

    // Facultades solicitadas en el documento del proyecto.
    val facultades = listOf(
        "Ingenierías",
        "Ciencias Socioeconómicas"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Registro y Perfil Académico",
            style = MaterialTheme.typography.headlineSmall
        )

        // Captura el nombre del estudiante.
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del estudiante") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = intentoGuardar && nombre.isBlank()
        )

        // Captura el código estudiantil.
        OutlinedTextField(
            value = codigo,
            onValueChange = { codigo = it },
            label = { Text("Código estudiantil") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = intentoGuardar && codigo.isBlank()
        )

        // Menú desplegable para seleccionar la facultad.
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
                isError = intentoGuardar && facultad.isBlank()
            )

            ExposedDropdownMenu(
                expanded = menuExpandido,
                onDismissRequest = { menuExpandido = false }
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

        // Envía los datos al ViewModel para registrar al estudiante.
        Button(
            onClick = {
                intentoGuardar = true

                val registrado = viewModel.registrarEstudiante(
                    nombre = nombre,
                    codigo = codigo,
                    facultad = facultad
                )

                mensaje = if (registrado) {
                    "Estudiante registrado correctamente"
                } else {
                    "Completa todos los campos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar perfil")
        }

        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }

        // Muestra el perfil cuando el ViewModel registra al estudiante.
        estudiante?.let { perfil ->

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Text(
                        text = "Perfil registrado",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text("Nombre: ${perfil.nombre}")
                    Text("Código: ${perfil.codigo}")
                    Text("Facultad: ${perfil.facultad}")

                    // El correo fue generado en el ViewModel.
                    Text("Correo: ${perfil.correoInstitucional}")
                }
            }
        }
    }
}

