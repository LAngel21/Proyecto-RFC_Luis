package com.luisangel.rfc

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment

@Composable
fun App() {

    var nombre by remember { mutableStateOf("") }
    var apellidoP by remember { mutableStateOf("") }
    var apellidoM by remember { mutableStateOf("") }
    var fechaN by remember { mutableStateOf("") }

    val rfc = RFCGenerator.generarRFC(
        nombre,
        apellidoP,
        apellidoM,
        fechaN
    )

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Escribe tus datos para generar tu rfc")


            Text("RFC:")
            Text(rfc)

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre(s)") },
                modifier = Modifier.fillMaxWidth(0.7f)

            )

            OutlinedTextField(
                value = apellidoP,
                onValueChange = { apellidoP = it },
                label = { Text("Primer Apellido") },
                modifier = Modifier.fillMaxWidth(0.7f)
            )

            OutlinedTextField(
                value = apellidoM,
                onValueChange = { apellidoM = it },
                label = { Text("Segundo Apellido") },
                modifier = Modifier.fillMaxWidth(0.7f)
            )

            OutlinedTextField(
                value = fechaN,
                onValueChange = { fechaN = it },
                label = { Text("Fecha (YYYYMMDD)") },
                modifier = Modifier.fillMaxWidth(0.7f)
            )
        }
    }
}