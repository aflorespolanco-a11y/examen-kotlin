package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
data class Producto(
    val nombre: String,
    val codigo: String,
    val categoria: String,
    val venta: String,
    val costo: String,
    val minimo: String,
    val stock: String
)
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            App()

        }
    }
}

@Composable
fun App() {

    var pantalla by remember {

        mutableStateOf("Inventario")

    }

    var ver by remember {

        mutableStateOf<Producto?>(null)

    }

    val lista = remember {

        mutableStateListOf(

            Producto(
                "Laptop",
                "LAP01",
                "Tecnologia",
                "4500",
                "3800",
                "2",
                "5"
            ),

            Producto(
                "Mouse",
                "MOU01",
                "Accesorios",
                "150",
                "90",
                "3",
                "10"
            )
        )
    }

    Scaffold(

        bottomBar = {

            BottomAppBar {

                TextButton(
                    onClick = {

                        pantalla = "Inventario"

                    },
                    modifier = Modifier.weight(1f)
                ) {

                    Text("Inventario")

                }

                TextButton(
                    onClick = {

                        pantalla = "agregar"

                    },
                    modifier = Modifier.weight(1f)
                ) {

                    Text("Agregar")

                }

                TextButton(
                    onClick = {

                        pantalla = "configuracion"

                    },
                    modifier = Modifier.weight(1f)
                ) {

                    Text("Configuracion")

                }
            }
        }

    ) { espacio ->

        when (pantalla) {

            "Inventario" -> {

                Column(

                    modifier = Modifier
                        .padding(espacio)
                        .padding(20.dp)

                ) {

                    Text(

                        "Inventario",
                        style = MaterialTheme.typography.headlineMedium

                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    LazyColumn {

                        items(lista) { item ->

                            Card(

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 10.dp)
                                    .clickable {

                                        ver = item
                                        pantalla = "detalle"

                                    }

                            ) {

                                Column(

                                    modifier = Modifier.padding(15.dp)

                                ) {

                                    Text("Nombre: ${item.nombre}")
                                    Text("Categoria: ${item.categoria}")
                                    Text("Venta: Q${item.venta}")
                                    Text("Stock: ${item.stock}")

                                }
                            }
                        }
                    }
                }
            }

            "agregar" -> {

                var nombre by remember { mutableStateOf("") }
                var codigo by remember { mutableStateOf("") }
                var categoria by remember { mutableStateOf("") }
                var venta by remember { mutableStateOf("") }
                var costo by remember { mutableStateOf("") }
                var minimo by remember { mutableStateOf("") }
                var stock by remember { mutableStateOf("") }

                Column(

                    modifier = Modifier
                        .padding(espacio)
                        .padding(20.dp)

                ) {

                    Text(

                        "Nuevo producto",
                        style = MaterialTheme.typography.headlineMedium

                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { nombre = it },
                        label = { Text("Nombre") }
                    )

                    OutlinedTextField(
                        value = codigo,
                        onValueChange = { codigo = it },
                        label = { Text("Codigo") }
                    )

                    OutlinedTextField(
                        value = categoria,
                        onValueChange = { categoria = it },
                        label = { Text("Categoria") }
                    )

                    OutlinedTextField(
                        value = venta,
                        onValueChange = { venta = it },
                        label = { Text("Precio venta") }
                    )

                    OutlinedTextField(
                        value = costo,
                        onValueChange = { costo = it },
                        label = { Text("Precio costo") }
                    )

                    OutlinedTextField(
                        value = minimo,
                        onValueChange = { minimo = it },
                        label = { Text("Stock minimo") }
                    )

                    OutlinedTextField(
                        value = stock,
                        onValueChange = { stock = it },
                        label = { Text("Stock actual") }
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Button(

                        onClick = {

                            lista.add(

                                Producto(
                                    nombre,
                                    codigo,
                                    categoria,
                                    venta,
                                    costo,
                                    minimo,
                                    stock
                                )

                            )

                            pantalla = "Inventario"

                        },

                        modifier = Modifier.fillMaxWidth()

                    ) {

                        Text("Guardar")

                    }
                }
            }

            "detalle" -> {

                Column(

                    modifier = Modifier
                        .padding(espacio)
                        .padding(20.dp)

                ) {

                    Text(

                        "Detalle",
                        style = MaterialTheme.typography.headlineMedium

                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text("Nombre: ${ver?.nombre}")
                    Text("Codigo: ${ver?.codigo}")
                    Text("Categoria: ${ver?.categoria}")
                    Text("Venta: Q${ver?.venta}")
                    Text("Costo: Q${ver?.costo}")
                    Text("Minimo: ${ver?.minimo}")
                    Text("Stock: ${ver?.stock}")

                    Spacer(modifier = Modifier.height(15.dp))

                    Button(

                        onClick = {

                            pantalla = "Inventario"

                        }

                    ) {

                        Text("Volver")

                    }
                }
            }

            "configuracion" -> {

                Column(

                    modifier = Modifier
                        .padding(espacio)
                        .padding(20.dp)

                ) {

                    Text(

                        "Configuracion",
                        style = MaterialTheme.typography.headlineMedium

                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("Necesito de su conocimieno para poder ganar este curso el pueblo necesita puntos ")

                }
            }
        }
    }
}