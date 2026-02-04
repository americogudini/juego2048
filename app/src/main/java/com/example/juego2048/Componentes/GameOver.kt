package com.example.juego2048.Componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun GameOverOverlay() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xCCFAF8EF)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Game Over",
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF776E65)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "7000 points scored in 476 moves. 2 powerups used:",
                fontSize = 16.sp,
                color = Color(0xFF776E65)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                IconContador(Icons.Default.Undo, "3")
                IconContador(Icons.Default.Shuffle, "2")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Tablero()

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB0A79F)
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Play Again", color = Color.White)
                }

                OutlinedButton(
                    onClick = {},
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Undo", color = Color(0xFFB0A79F))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "You're out of undos!",
                fontSize = 14.sp,
                color = Color(0xFFB0A79F)
            )
        }
    }
}

@Composable
fun IconContador(icon: ImageVector, count: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(Color(0xFFB0A79F), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = count,
            color = Color(0xFF776E65),
            fontWeight = FontWeight.Bold
        )
    }
}