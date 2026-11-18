package com.example.serviciosestudiantilesuts.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.serviciosestudiantilesuts.viewmodel.ServiciosViewModel

// MÓDULO 3: HISTORIAL Y CONSOLIDADO FINANCIERO
// Muestra las liquidaciones registradas y el total acumulado.
// Los datos y cálculos provienen del ViewModel.

@Composable
fun HistorialScreen(viewModel: ServiciosViewModel) {

    // Observamos la lista de liquidaciones mediante StateFlow.
    val liquidaciones by viewModel.liquidaciones.collectAsStateWithLifecycle()

    // Observamos el total acumulado calculado en el ViewModel.
    val totalAcumulado by viewModel.totalAcumulado.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Historial y Consolidado Financiero",
            style = MaterialTheme.typography.headlineSmall
        )

        // TARJETA DEL TOTAL ACUMULADO
        // Se actualiza automáticamente al agregar una liquidación.
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "Total acumulado a pagar",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "$ ${totalAcumulado.toInt()} COP",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        Text(
            text = "Liquidaciones realizadas",
            style = MaterialTheme.typography.titleMedium
        )

        // LazyColumn muestra eficientemente las liquidaciones.
        // Solo compone los elementos necesarios para la pantalla.
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Mensaje cuando todavía no existen liquidaciones.
            if (liquidaciones.isEmpty()) {
                item {
                    Text("Todavía no se han realizado liquidaciones.")
                }
            }

            // Recorremos la lista y mostramos cada liquidación.
            items(liquidaciones) { liquidacion ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = liquidacion.nombreCurso,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            "Costo base: $ ${liquidacion.costoBase.toInt()} COP"
                        )

                        // Mostramos el descuento si se aplicó la beca.
                        if (liquidacion.tieneBeca) {
                            Text(
                                "Descuento beca: -$ ${liquidacion.descuento.toInt()} COP"
                            )
                        }

                        // Mostramos el recargo si se utilizó Icetex.
                        if (liquidacion.tieneIcetex) {
                            Text(
                                "Recargo Icetex: +$ ${liquidacion.recargo.toInt()} COP"
                            )
                        }

                        HorizontalDivider()

                        Text(
                            text = "Total a pagar: $ ${liquidacion.totalPagar.toInt()} COP",
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                }
            }
        }
    }
}

