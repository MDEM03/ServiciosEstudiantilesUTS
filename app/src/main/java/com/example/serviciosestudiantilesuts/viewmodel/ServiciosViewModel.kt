package com.example.serviciosestudiantilesuts.viewmodel

import androidx.lifecycle.ViewModel
import com.example.serviciosestudiantilesuts.data.Curso
import com.example.serviciosestudiantilesuts.data.Estudiante
import com.example.serviciosestudiantilesuts.data.Liquidacion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// VIEWMODEL PRINCIPAL
// Contiene la lógica de negocio de los tres módulos.
// Las pantallas solo mostrarán datos y enviarán acciones.

class ServiciosViewModel : ViewModel() {

    // MÓDULO 1: PERFIL ACADÉMICO

    // El estado privado solo puede modificarse desde el ViewModel.
    private val _estudiante = MutableStateFlow<Estudiante?>(null)

    // Las pantallas pueden observar este estado, pero no modificarlo.
    val estudiante: StateFlow<Estudiante?> = _estudiante.asStateFlow()

    // Registra al estudiante y genera su correo institucional.
    fun registrarEstudiante(
        nombre: String,
        codigo: String,
        facultad: String
    ): Boolean {

        // Validamos que los campos no estén vacíos.
        if (nombre.isBlank() || codigo.isBlank() || facultad.isBlank()) {
            return false
        }

        // Generamos el correo con el formato solicitado.
        val nombreCorreo = nombre.trim()
            .lowercase()
            .replace("\\s+".toRegex(), ".")

        val correo = "$nombreCorreo.${codigo.trim()}@uts.edu.co"

        // Guardamos el estudiante y actualizamos el StateFlow.
        _estudiante.value = Estudiante(
            nombre = nombre.trim(),
            codigo = codigo.trim(),
            facultad = facultad,
            correoInstitucional = correo
        )

        return true
    }

    // MÓDULO 2: LIQUIDACIÓN EXTRACURRICULAR

    // Cursos disponibles con costos simulados.
    // El PDF no establece precios específicos.
    val cursos = listOf(
        Curso("Inglés Técnico", 200000.0),
        Curso("Programación Web", 300000.0),
        Curso("Ciberseguridad", 400000.0)
    )

    // MÓDULO 3: HISTORIAL FINANCIERO

    // Lista privada de liquidaciones realizadas.
    private val _liquidaciones =
        MutableStateFlow<List<Liquidacion>>(emptyList())

    // Lista pública observable desde la interfaz.
    val liquidaciones: StateFlow<List<Liquidacion>> =
        _liquidaciones.asStateFlow()

    // Total acumulado de todas las liquidaciones.
    private val _totalAcumulado = MutableStateFlow(0.0)

    val totalAcumulado: StateFlow<Double> =
        _totalAcumulado.asStateFlow()

    // Calcula y registra una nueva matrícula extracurricular.
    fun liquidarMatricula(
        curso: Curso,
        tieneBeca: Boolean,
        tieneIcetex: Boolean
    ): Boolean {

        // BLOQUEO DE SEGURIDAD:
        // No se permite liquidar si el perfil está vacío.
        if (_estudiante.value == null) {
            return false
        }

        val costoBase = curso.costoBase

        // La Beca de Excelencia UTS descuenta el 50%.
        val descuento = if (tieneBeca) {
            costoBase * 0.50
        } else {
            0.0
        }

        // Calculamos el subtotal después del descuento.
        val subtotal = costoBase - descuento

        // Icetex aplica un recargo administrativo del 5%.
        val recargo = if (tieneIcetex) {
            subtotal * 0.05
        } else {
            0.0
        }

        // Calculamos el valor final de la matrícula.
        val totalPagar = subtotal + recargo

        // Creamos el registro de la liquidación.
        val nuevaLiquidacion = Liquidacion(
            nombreCurso = curso.nombre,
            costoBase = costoBase,
            tieneBeca = tieneBeca,
            tieneIcetex = tieneIcetex,
            descuento = descuento,
            recargo = recargo,
            totalPagar = totalPagar
        )

        // Agregamos la liquidación al historial.
        _liquidaciones.value =
            _liquidaciones.value + nuevaLiquidacion

        // Actualizamos el total acumulado en tiempo real.
        _totalAcumulado.value =
            _liquidaciones.value.sumOf { it.totalPagar }

        return true
    }
}
