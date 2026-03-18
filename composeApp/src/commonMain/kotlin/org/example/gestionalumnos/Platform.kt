package org.example.gestionalumnos

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform