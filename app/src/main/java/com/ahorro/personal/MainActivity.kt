package com.ahorro.personal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background)
                ) {
                    AhorroScreen()
                }
            }
        }
    }
}

@Composable
fun AhorroScreen() {
    var nominaInput by remember { mutableStateOf("") }
    var totalNomina by remember { mutableStateOf(0.0) }

    val moneda = remember { NumberFormat.getCurrencyInstance(Locale("es", "MX")) }
    val gastos = totalNomina * 0.5
    val variables = totalNomina * 0.3
    val ahorro = totalNomina * 0.2

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Plan de ahorro 50/30/20",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nominaInput,
            onValueChange = { nominaInput = it },
            label = { Text("Monto de nómina") },
            placeholder = { Text("Ejemplo: 15000") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                totalNomina = nominaInput
                    .replace(",", ".")
                    .toDoubleOrNull() ?: 0.0
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Calcular")
        }

        Spacer(modifier = Modifier.height(20.dp))

        ResultadoItem(
            titulo = "50% Gastos fijos",
            monto = moneda.format(gastos),
            color = Color(0xFFFF9800)
        )
        ResultadoItem(
            titulo = "30% Variables",
            monto = moneda.format(variables),
            color = Color(0xFF4CAF50)
        )
        ResultadoItem(
            titulo = "20% Ahorro",
            monto = moneda.format(ahorro),
            color = Color(0xFF2196F3)
        )
    }
}

@Composable
fun ResultadoItem(titulo: String, monto: String, color: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.18f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = titulo, fontWeight = FontWeight.SemiBold)
            Text(text = monto, fontWeight = FontWeight.Bold, color = color)
        }
    }
}
