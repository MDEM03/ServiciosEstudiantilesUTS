package com.example.serviciosestudiantilesuts.data

// MODELO DE DATOS: CURSO
// Representa los cursos extracurriculares disponibles.
// Cada curso tiene un nombre y un costo base diferente.

data class Curso(

    // Nombre del curso que puede seleccionar el estudiante.
    val nombre: String,

    // Valor inicial del curso antes de descuentos o recargos.
    val costoBase: Double
)
