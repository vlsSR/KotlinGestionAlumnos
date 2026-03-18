package controller

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import model.Alumno
import model.AlumnoRepository

class AlumnoController {
    private val repository = AlumnoRepository()
    val alumnos = mutableStateListOf<Alumno>()
    var mensajeError: String by mutableStateOf("")
        private set

    fun agregarAlumno(
        nombre: String,
        notaTexto: String,
        modulo: String
    ): Boolean {
        if (nombre.isBlank()) {
            mensajeError = "El campo nombre no puede estar vacio"
            return false
        }
        if (modulo.isBlank()) {
            mensajeError = "El campo modulo no puede estar vacio"
        }

        val nota = notaTexto.trim().toDoubleOrNull()
        if (nota == null) {
            mensajeError = "El campo nota debe ser un numero"
            return false
        }

        if (nota !in 0.0..10.0) {
            mensajeError = "La nota debe ser un numero entre 0.0 y 10.0"
            return false
        }
        val new = repository.agregar(nombre, nota, modulo)
        alumnos.add(new)
        mensajeError = ""
        return true
    }

    fun eliminar(id: Int) {
        repository.eliminar(id)
        for (alumno in alumnos) {
            if (alumno.id == id) {
                alumnos.remove(alumno)
                break
            }
        }
    }

}