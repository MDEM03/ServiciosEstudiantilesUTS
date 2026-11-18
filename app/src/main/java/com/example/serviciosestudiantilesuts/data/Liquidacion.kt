package com.example.serviciosestudiantilesuts.data

// MODELO DE DATOS: LIQUIDACION
// Representa una matrícula extracurricular liquidada.
// Sus datos se utilizarán para mostrar el historial financiero.

data class Liquidacion(

    // Nombre del curso seleccionado por el estudiante.
    val nombreCurso: String,

    // Precio original del curso antes de realizar cálculos.
    val costoBase: Double,

    // Indica si el estudiante tiene la Beca de Excelencia UTS.
    val tieneBeca: Boolean,

    // Indica si el estudiante utiliza financiación Icetex.
    val tieneIcetex: Boolean,

    // Valor del descuento aplicado por la beca.
    val descuento: Double,

    // Valor del recargo administrativo por Icetex.
    val recargo: Double,

    // Valor final que debe pagar el estudiante.
    val totalPagar: Double
)
