package com.example.serviciosestudiantilesuts.data

// MODELO DE DATOS: ESTUDIANTE
// Esta clase representa la información académica del estudiante.
// Pertenece a la capa "data" de la arquitectura MVVM.

data class Estudiante(

    // Nombre ingresado por el estudiante.
    val nombre: String,

    // Código institucional del estudiante.
    val codigo: String,

    // Facultad seleccionada en el formulario.
    val facultad: String,

    // Correo institucional generado automáticamente por el ViewModel.
    val correoInstitucional: String
)
