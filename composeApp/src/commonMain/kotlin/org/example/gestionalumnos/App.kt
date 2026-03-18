package org.example.gestionalumnos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import controller.AlumnoController
import view.FormularioView
import view.ListaView

@Composable
@Preview
fun App() {
    MaterialTheme {
        var controller = remember { AlumnoController() }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text (
                text = "Gestion de Alumnado",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
            )
            FormularioView(controller = controller)
            ListaView(controller = controller)
        }
    }
}