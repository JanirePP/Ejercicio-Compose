package org.example.project

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import javax.swing.Box


enum class Pantalla { EJ1, EJ2, EJ3, EJ4, EJ5, EJ6 }


@Composable
@Preview
fun App() {
    var pantalla by remember { mutableStateOf<Pantalla?>(null) }


    if (pantalla == null) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Menú de Ejercicios", style = MaterialTheme.typography.h5)
            Pantalla.values().forEach {
                Button(onClick = { pantalla = it }, modifier = Modifier.padding(4.dp)) {
                    Text(it.name)
                }
            }
        }
    } else {
        Column(modifier = Modifier.padding(16.dp)) {
            Button(onClick = { pantalla = null }) { Text("Volver al menú") }
            Spacer(Modifier.height(16.dp))
            when (pantalla) {
                Pantalla.EJ1 -> Ejercicio1()
                Pantalla.EJ2 -> Ejercicio2()
                Pantalla.EJ3 -> Ejercicio3()
                Pantalla.EJ4 -> Ejercicio4()
                Pantalla.EJ5 -> Ejercicio5()
                Pantalla.EJ6 -> Ejercicio6()
                null -> {}
            }
        }
    }
}

@Composable
fun Ejercicio1() {
    Text("Al hacer clic, cambiamos el texto del botón")

    var pulsado by remember { mutableStateOf(false) }

    Button(onClick = {
        pulsado = !pulsado
    }) {
        Text(if (pulsado) "¡Has pulsado el botón!" else "Pulsa este botón")
    }
}



@Composable
fun Ejercicio2() {

    Text("Podemos visualizar o no un texto")
    var mostrar by remember { mutableStateOf(false) }
    Column {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp))  {
            Button(onClick = {
                mostrar = true
            }) {
                Text("Mostrar")
            }
            Button(onClick = {
                mostrar = false
            }) {
                Text("Ocultar")
            }
        }
        if (mostrar) {
            Text("Texto visible")
        }

  }
}

enum class Pantalla2 {
    MENU, PANTALLA1, PANTALLA2
}

@Composable
fun Ejercicio3() {
    var pantalla by remember { mutableStateOf(Pantalla2.MENU) }
    when (pantalla) {
        Pantalla2.MENU -> {
            Column {
                Text("Experimentamos creando una especie de submenu basado en botones")
                Button(onClick = { pantalla = Pantalla2.PANTALLA1 }) {
                    Text("Ir a la Opción 1")
                }
                Button(onClick = { pantalla = Pantalla2.PANTALLA2 }) {
                    Text("Ir a la Opción 2")
                }
            }
        }
        Pantalla2.PANTALLA1 -> {
            Column {
                Text("Pantalla Opción1")

                Button(onClick = { pantalla = Pantalla2.MENU }) {
                    Text("Volver")
                }
            }
        }
        Pantalla2.PANTALLA2 -> {
            Column {
                Text("Pantalla Opción2")

                Button(onClick = { pantalla = Pantalla2.MENU }) {
                    Text("Volver")
                }
            }
        }
}
}


@Composable
fun Ejercicio4() {

    Text("Típico ejemplo de incremento de contador")
    var numero by remember { mutableStateOf(0) }
    Column {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp))  {
            Button(onClick = {
                numero += 1
            }) {
                Text("Incrementar")
            }
            Button(onClick = {
                numero = 0
            }) {
                Text("Reiniciar")
            }
        }

            Text("Contador: $numero")


    }

}


@Composable
fun Ejercicio5() {

    Text("Practicamos con el TextField")

    var texto by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var mostrar by remember { mutableStateOf(false) }

    Column {
        TextField(
            value = texto,
            onValueChange = { nuevoTexto ->
                texto = nuevoTexto
            },
            label = { Text("Introduce tu nombre:") }
        )
        Button(onClick = {
            nombre = texto
            mostrar = true
        }) {
            Text("Saludar")
        }

        if(mostrar) {
            Text("¡Hola, $nombre!")
        }

    }
}



@Composable
fun Ejercicio6() {


    Text("\"Dibujamos un tablero de 3x3. Cada elemento del tablero es un box y es clickeable. Al hacer clic en cada celda colocamos una marca  '\\\\u2714' \"")

    val tablero = remember {
        List(3) { List(3) { mutableStateOf("") } }
    }

    Column {
        Spacer(modifier = Modifier.height(8.dp))
        for (fila in 0..2) {
            Row {
                for (columna in 0..2) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .border(1.dp, Color.Black)
                            .clickable {
                                if (tablero[fila][columna].value.isEmpty()) {
                                    tablero[fila][columna].value = "\u2714"
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {

                        Text(tablero[fila][columna].value)
                    }
                }
            }
        }
    }
}


