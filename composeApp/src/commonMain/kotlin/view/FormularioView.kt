package view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import controller.AlumnoController

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun FormularioView(controller: AlumnoController) {
    var nombre by remember { mutableStateOf("") }
    var nota by remember { mutableStateOf("") }
    var modulo by remember { mutableStateOf("") }
    Card(
        modifier = Modifier.fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Añadiendo alumnado",
                fontSize = 18.sp
            )
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = {
                    Text("Nombre")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = nota,
                onValueChange = { nota = it },
                label = {
                    Text("Nota")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = modulo,
                onValueChange = { modulo = it },
                label = {
                    Text("Modulo")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            if (controller.mensajeError.isNotEmpty()) {
                Text(controller.mensajeError)
            }
            Button(
                onClick = {
                    val exito = controller.agregarAlumno(nombre, nota, modulo)
                    if (exito) {
                        nombre = ""
                        nota = ""
                        modulo = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Añadir alumno")
            }
        }
    }
}

