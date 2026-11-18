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

// MÓDULO 2: LIQUIDACIÓN DE MATRÍCULA EXTRACURRICULAR
// Esta pantalla permite seleccionar un curso y sus beneficios.
// Los cálculos y las validaciones se realizan en el ViewModel.

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatriculaScreen(viewModel: ServiciosViewModel) {

    // Observamos el perfil para verificar si existe un estudiante.
    val estudiante by viewModel.estudiante.collectAsStateWithLifecycle()

    // Cursos definidos en el ViewModel.
    val cursos = viewModel.cursos

    // Estados locales que controlan el formulario.
    var cursoSeleccionado by remember { mutableStateOf(cursos.first()) }
    var menuExpandido by remember { mutableStateOf(false) }
    var tieneBeca by remember { mutableStateOf(false) }
    var tieneIcetex by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Liquidación de Matrícula",
            style = MaterialTheme.typography.headlineSmall
        )

        // Menú desplegable para seleccionar el curso extracurricular.
        ExposedDropdownMenuBox(
            expanded = menuExpandido,
            onExpandedChange = { menuExpandido = it }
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
                    .menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = menuExpandido,
                onDismissRequest = { menuExpandido = false }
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

        // Mostramos el costo base del curso seleccionado.
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Costo base del curso")
                Text(
                    text = "$ ${cursoSeleccionado.costoBase.toInt()} COP",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }

        // Checkbox: aplica un descuento del 50% por beca.
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Checkbox(
                checked = tieneBeca,
                onCheckedChange = {
                    tieneBeca = it
                    mensaje = ""
                }
            )

            Text("Beca de Excelencia UTS (50% de descuento)")
        }

        // Switch: aplica un recargo administrativo del 5% por Icetex.
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Switch(
                checked = tieneIcetex,
                onCheckedChange = {
                    tieneIcetex = it
                    mensaje = ""
                }
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text("Financiación Icetex (5% de recargo)")
        }

        // BLOQUEO DE SEGURIDAD EXIGIDO EN EL PDF:
        // El botón solo se habilita cuando existe un perfil registrado.
        Button(
            onClick = {
                val liquidado = viewModel.liquidarMatricula(
                    curso = cursoSeleccionado,
                    tieneBeca = tieneBeca,
                    tieneIcetex = tieneIcetex
                )

                mensaje = if (liquidado) {
                    "Matrícula liquidada correctamente"
                } else {
                    "Primero debes registrar tu perfil académico"
                }
            },
            enabled = estudiante != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Liquidar")
        }

        // Explicamos por qué el botón está deshabilitado.
        if (estudiante == null) {
            Text(
                text = "Debes completar el perfil académico antes de liquidar.",
                color = MaterialTheme.colorScheme.error
            )
        }

        // Mostramos el resultado de la operación.
        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }
    }
}
