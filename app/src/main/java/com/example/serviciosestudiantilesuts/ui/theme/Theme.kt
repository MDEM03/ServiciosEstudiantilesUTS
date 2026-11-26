package com.example.serviciosestudiantilesuts.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Configuración general de los colores Material Design 3.
private val ColoresUTS = lightColorScheme(
    primary = VerdePrincipal,
    onPrimary = Blanco,
    primaryContainer = VerdeClaro,
    onPrimaryContainer = VerdeOscuro,
    secondary = VerdeAcento,
    onSecondary = Blanco,
    secondaryContainer = VerdeClaro,
    background = FondoClaro,
    onBackground = TextoOscuro,
    surface = Blanco,
    onSurface = TextoOscuro,
    surfaceVariant = VerdeClaro,
    onSurfaceVariant = TextoSecundario,
    outline = BordeClaro,
    error = RojoError
)

@Composable
fun ServiciosEstudiantilesUTSTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColoresUTS,
        typography = Typography,
        content = content
    )
}