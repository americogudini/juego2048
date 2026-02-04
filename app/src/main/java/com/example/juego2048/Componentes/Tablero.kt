package com.example.juego2048.Componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.GridView


@Preview(showBackground = true)
@Composable
fun  Juego (){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF8EF))
    ){
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Header()
            Spacer(modifier = Modifier.height(20.dp))
            Tablero()
            Spacer(modifier = Modifier.height(20.dp))
            ControlesAbajo()
        }
    }
}

@Composable
fun Header (){
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Menu",
                tint = Color(0xFF776E65),
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(8.dp)
                    .size(40.dp)
            )
            Text(
                text = "2048",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color= Color(0xFF5B4848),
                modifier = Modifier.align(Alignment.Center)


            )
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = "Refresh",
                tint = Color(0xFF776E5),
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(8.dp)
                    .size(40.dp)

            )
        }
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ScoreBox(titulo = "SCORE",valor= "1692",relleno= true)
            ScoreBox(titulo="BEST", valor="7000",relleno=false)
        }
    }
}

@Composable
fun ScoreBox (titulo:String, valor: String,relleno: Boolean){
    val fondo= if (relleno) Color(0xFFE3E0D6) else Color(0xFFFAF8EF)

    Box(
        modifier = Modifier
            .width(170.dp)
            .height(50.dp)
            .background(fondo,RoundedCornerShape(14.dp))
            .border(2.dp,Color(0xFFE3E0D6),RoundedCornerShape(14.dp))
            .padding(horizontal=14.dp),
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier= Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(titulo, color = Color(0xFFB0A79F), fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text(valor,color=Color(0xFF776E65), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun Tablero() {
    val board = listOf(
        listOf(4, 32, 8, 32),
        listOf(0, 16, 64, 4),
        listOf(0, 2, 128, 64),
        listOf(0, 0, 0, 0)
    )

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .background(Color(0xFF8F7A66), RoundedCornerShape(16.dp))
                .padding(10.dp)
        ) {
            board.forEach { row ->
                Row {
                    row.forEach { value ->
                        Casilla(valor = value)
                    }
                }
            }
        }
    }
}

@Composable
fun Casilla(valor: Int) {

    val color = when (valor) {
        0 -> Color(0xFFB9AFA6)
        2 -> Color(0xFFEDE6DB)
        4 -> Color(0xFFE6D4BF)
        8 -> Color(0xFFE9A66B)
        16 -> Color(0xFFE88D52)
        32 -> Color(0xFFE86C6C)
        64 -> Color(0xFFEC591F)
        128 -> Color(0xFFFFC308)
        else -> Color(0xFFB9AFA6)
    }

    Box(
        modifier = Modifier
            .size(78.dp)
            .padding(6.dp)
            .background(color, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        if (valor != 0) {
            Text(
                text = valor.toString(),
                fontSize = if (valor >= 128) 20.sp else 26.sp,
                fontWeight = FontWeight.Bold,
                color = if (valor <= 4) Color(0xFF5B4848) else Color.White
            )
        }
    }
}

@Composable
fun ControlesAbajo() {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {

        Column(
            modifier = Modifier
                .background(Color(0xFFE5E1D8), RoundedCornerShape(18.dp))
                .padding(18.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                BotonIcono(Icons.Default.Undo)
                BotonIcono(Icons.Default.Shuffle)
                BotonIcono(Icons.Default.GridView)
            }

            Spacer(modifier = Modifier.height(10.dp))


            Divider(color = Color(0xFFB0A79F), thickness = 2.dp)
        }
    }
}

@Composable
fun BotonIcono(icono: androidx.compose.ui.graphics.vector.ImageVector) {
    Box(
        modifier = Modifier
            .size(70.dp)
            .background(Color(0xFFAFA79F), RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(32.dp)
        )
    }
}
