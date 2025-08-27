package com.LuisLee241203.lab6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity  : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            lab6()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun lab6() {
    //Se utiliza la funcon de remember para guardar el numero en el que se encuentra actualmente.
    var contador by rememberSaveable { mutableStateOf(0) }
    var incrementosTotal by rememberSaveable { mutableStateOf(0) }
    var decrementosTotal by rememberSaveable { mutableStateOf(0) }
    var maxValor by rememberSaveable { mutableStateOf(0) }
    var minValor by rememberSaveable { mutableStateOf(0) }
    val cambiosTotales = decrementosTotal + incrementosTotal

    // Colores para chips de historial (HEX)
    val verde = Color(0xFF4CAF50)
    val rojo = Color(0xFFF44336)

    //Guarda el valor resultante y se va incrementando o decrementando
    val historialValores = rememberSaveable(
        saver = listSaver(
            save = { it.toList() },
            restore = { it.toMutableStateList() }
        )
    ) { mutableStateListOf<Int>() }

    val historialFueIncremento = rememberSaveable(
        saver = listSaver(
            save = { list -> list.map { if (it) 1 else 0 } },
            restore = { list -> list.map { it != 0 }.toMutableStateList() }
        )
    ) { mutableStateListOf<Boolean>() }


    //Funcion de incrementar, incremento total y valor maximo.
    fun Incrementar() {
        contador++
        incrementosTotal++
        if (contador > maxValor) maxValor = contador
        historialValores.add(contador)
        historialFueIncremento.add(true)
    }

    //Funcion para decrementar, decremento total y valor minimo.
    fun Decrementar() {
        contador--
        decrementosTotal++
        if (contador < minValor) minValor = contador
        historialValores.add(contador)
        historialFueIncremento.add(false)
    }

    val historialCambios = rememberSaveable(
        saver = listSaver(
            save = { it.toList() },
            restore = { it.toMutableStateList() }
        )
    ) { mutableStateListOf<Int>() }

    //Funcion de reinicio
    fun Reiniciar() {
        contador = 0
        incrementosTotal = 0
        decrementosTotal = 0
        maxValor = 0
        minValor = 0
        historialValores.clear()
        historialFueIncremento.clear()
    }

    //Interfaz de usuario
    Column (
        Modifier.fillMaxSize()
    ) {

        Spacer(Modifier.height(20.dp))

        //Fila del nombre
        Row (
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "Luis Alfredo Lee Hsu",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
                
            )
        }

        Spacer(Modifier.height(50.dp))

        //Fila de botones de incremento y decremento con el numero.
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            //Boton de decremento
            Button(
                //Llama a la funcion de Decrementar.
                onClick = {
                    Decrementar()
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF247596)
                )
            ) {
                Text(
                    text = "-",
                    fontSize = 30.sp
                )
            }

            //Contador
            Text(
                text = "$contador",
                fontSize = 60.sp

            )

            //Boton de incremento
            Button(
                //Llama a la funcion de Incrementar
                onClick = {
                    Incrementar()
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF248593)
                )
            ) {
                Text (
                    text = "+",
                    fontSize = 30.sp
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        //Card donde se muestran las estadisticas del contador
        Card(
            Modifier.width(400.dp)
                .height(160.dp),

            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Column (
                Modifier.fillMaxWidth()
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text("Total incrementos: $incrementosTotal")
                Text("Total decrementos: $decrementosTotal")
                Text("Valor maximo: $maxValor")
                Text("Valor minimo: $minValor")
                Text("Total cambios: $cambiosTotales")
            }
        }

        Spacer(Modifier.height(15.dp))

        //Titulo de historial
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Historial: ",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }

        // FlowRow con wrap y máximo 5 columnas
        HistorialFlowNumeros(
            valores = historialValores,
            fueIncremento = historialFueIncremento,
            colorInc = verde,
            colorDec = rojo
        )


        Spacer(Modifier.height(20.dp))

        //Boton de reinicio de contador.
        Row (
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ){

            Button(
                //Llama a la funcion de Decrementar.
                onClick = {
                    Reiniciar()
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF247596)
                )
            ) {
                Text(
                    text = "Reiniciar",
                )
            }
        }

    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HistorialFlowNumeros(
    //Atributos de la funcion.
    valores: List<Int>,
    fueIncremento: List<Boolean>,
    colorInc: Color,
    colorDec: Color
) {
    //Se utiliza FlowRow para realizar este tipo de layout
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        //Limite de solumnas.
        maxItemsInEachRow = 5, // máximo 5 columnas por fila
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        //Ciclo for para recorer indices y leer los datos en paralelo de valores/fueIncremento
        for (i in valores.indices) {
            val bg = if (fueIncremento[i]) colorInc else colorDec
            ChipNumero(valor = valores[i], bg = bg)
        }
    }
}

@Composable
//Genera la ficha del incremento/decremento para registrarlo en la pantalla.
fun ChipNumero(valor: Int, bg: Color) {
    Surface(
        color = bg,
        contentColor = Color.White,
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 14.dp, vertical = 8.dp)
                .defaultMinSize(minWidth = 36.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = valor.toString(), fontSize = 18.sp)
        }
    }
}