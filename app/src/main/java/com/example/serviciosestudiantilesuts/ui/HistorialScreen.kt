package com.example.serviciosestudiantilesuts.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.serviciosestudiantilesuts.viewmodel.ServiciosViewModel
import com.example.serviciosestudiantilesuts.ui.theme.*
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HistorialScreen(viewModel: ServiciosViewModel) {

    // Estados observables provenientes del ViewModel.
    val liquidaciones by viewModel.liquidaciones.collectAsStateWithLifecycle()

    val totalAcumulado by viewModel.totalAcumulado.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Historial financiero",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Consulta tus matrículas realizadas",
            color = TextoSecundario
        )

        // Tarjeta principal del total acumulado.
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

                Text(
                    text = "💳",
                    fontSize = 32.sp
                )

                Text(
                    text = "Total acumulado a pagar",
                    color = VerdeClaro
                )

                Text(
                    text = formatoHistorial(totalAcumulado),
                    color = Blanco,
                    style = MaterialTheme.typography.headlineLarge
                )

                HorizontalDivider(
                    color = VerdeClaro.copy(alpha = 0.3f)
                )

                Text(
                    text = "${liquidaciones.size} matrículas registradas",
                    color = VerdeClaro,
                    fontSize = 13.sp
                )
            }
        }

        Text(
            text = "Mis liquidaciones",
            style = MaterialTheme.typography.titleLarge
        )

        // LazyColumn permite recorrer el historial eficientemente.
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            if (liquidaciones.isEmpty()) {

                item {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Blanco
                        )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(30.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {

                            Text("📋", fontSize = 42.sp)

                            Text(
                                text = "Sin liquidaciones",
                                style = MaterialTheme.typography.titleLarge
                            )

                            Text(
                                text = "Tus matrículas aparecerán aquí.",
                                color = TextoSecundario
                            )
                        }
                    }
                }
            }

            items(liquidaciones) { liquidacion ->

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
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = VerdeClaro
                            ) {

                                Text(
                                    text = "📚",
                                    modifier = Modifier.padding(12.dp),
                                    fontSize = 23.sp
                                )
                            }

                            Spacer(Modifier.width(12.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = liquidacion.nombreCurso,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = "Matrícula registrada",
                                    color = VerdeAcento,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        HorizontalDivider()

                        FilaFinanciera(
                            etiqueta = "Costo base",
                            valor = formatoHistorial(
                                liquidacion.costoBase
                            )
                        )

                        if (liquidacion.tieneBeca) {

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {

                                Text(
                                    text = "Descuento beca",
                                    color = VerdeAcento
                                )

                                Text(
                                    text = "-${formatoHistorial(liquidacion.descuento)}",
                                    color = VerdeAcento
                                )
                            }
                        }

                        if (liquidacion.tieneIcetex) {

                            FilaFinanciera(
                                etiqueta = "Recargo Icetex",
                                valor = "+${formatoHistorial(liquidacion.recargo)}"
                            )
                        }

                        HorizontalDivider()

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "Total a pagar",
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = formatoHistorial(
                                    liquidacion.totalPagar
                                ),
                                color = VerdePrincipal,
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }
                }
            }
        }
    }
}

// Componente reutilizable para mostrar información financiera.
@Composable
private fun FilaFinanciera(
    etiqueta: String,
    valor: String
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = etiqueta,
            color = TextoSecundario
        )

        Text(
            text = valor,
            fontWeight = FontWeight.Medium
        )
    }
}

// Formato colombiano para presentar los valores monetarios.
private fun formatoHistorial(valor: Double): String {

    val formato = NumberFormat.getNumberInstance(
        Locale("es", "CO")
    )

    formato.maximumFractionDigits = 2

    return "$ ${formato.format(valor)}"
}