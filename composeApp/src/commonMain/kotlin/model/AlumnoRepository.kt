package model

import kotlin.collections.remove
import kotlin.text.iterator

class AlumnoRepository {
    private var nextId: Int = 1
    private val _alumnos = mutableListOf<Alumno>()
    val alumnos: List<Alumno>
        get() = _alumnos

    fun agregar(nombre: String, nota: Double, modulo:String): Alumno {
        val alumno = Alumno(
            id = nextId++,
            nombre = nombre,
            nota = nota,
            modulo = modulo
        )
        _alumnos.add(alumno)
        return alumno
    }

    fun eliminar(id: Int) {
        for (alumno in _alumnos) {
            if (alumno.id == id) {
                _alumnos.remove(alumno)
                break
            }
        }
    }
}