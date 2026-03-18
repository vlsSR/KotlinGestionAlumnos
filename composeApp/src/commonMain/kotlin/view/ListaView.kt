package view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import controller.AlumnoController
import model.Alumno

@Composable
fun ListaView(controller: AlumnoController) {
    Card (
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Alumnado registrados (${controller.alumnos.size})",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }
        HorizontalDivider()
        if (controller.alumnos.isEmpty()) {
            Text(
                text = "Todavía no hay alumnado registrado",
            )
        } else {
            LazyColumn (
                modifier = Modifier.fillMaxWidth()
            ) {
                items(controller.alumnos) { alumno ->
                    FilaAlumno(alumno = alumno, controller = controller)
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
fun FilaAlumno(controller: AlumnoController, alumno: Alumno) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = alumno.id.toString(),
            modifier = Modifier.weight(0.5f)
        )
        Text(
            text = alumno.nombre,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = alumno.nota.toString(),
            modifier = Modifier.weight(0.5f)
        )
        Text(
            text = alumno.modulo,
            modifier = Modifier.weight(1f)
        )
        Button(
            onClick = {
                controller.eliminar(alumno.id)
            }
        ) {
            Text("Eliminar")
        }
    }
}