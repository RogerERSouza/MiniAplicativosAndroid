package com.example.hubappscompose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.hubappscompose.ui.theme.HubAppsComposeTheme

enum class Tela {
    MENU, CONTADOR, CONVERSOR, DADO
}



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
// Inicializa a variável controladora de tela
            var telaAtual by remember { mutableStateOf(Tela.MENU) }
// Analisa o estado atual e desenha a tela correspondente
            when (telaAtual) {
                Tela.MENU -> TelaMenu(onNavegar = { destino -> telaAtual = destino })
                Tela.CONTADOR -> TelaContador(onVoltar = { telaAtual = Tela.MENU })
                Tela.CONVERSOR -> TelaConversor(onVoltar = { telaAtual = Tela.MENU })
                Tela.DADO -> TelaDado(onVoltar = { telaAtual = Tela.MENU })
            }
        }
    }
}

@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC)) // Fundo cinza azulado claro
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub de Exercícios Compose",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )
        Spacer(modifier = Modifier.height(32.dp))
// Botão para o App 1
        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("1. Contador de Cliques")
        }
        Spacer(modifier = Modifier.height(12.dp))
// Botão para o App 2
        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("2. Conversor de Temperatura")
        }
        Spacer(modifier = Modifier.height(12.dp))
// Botão para o App 3
        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
        ) {
            Text("3. Dado Virtual")
        }
    }
}

@Composable
fun TelaContador(onVoltar: () -> Unit) {
    var cliques by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Contador de Cliques", fontSize = 20.sp, fontWeight =
            FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Cliques: $cliques", fontSize = 36.sp, color = Color(0xFF3B82F6))
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { cliques++ }) {
            Text("Incrementar (+1)")
        }
        Spacer(modifier = Modifier.height(48.dp))
// Botão de navegação reversa
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaConversor(onVoltar: () -> Unit) {

    var celsius by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Conversor de Temperatura",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = celsius,
            onValueChange = { celsius = it },
            label = {
                Text("Digite Celsius")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                val valor = celsius.toDoubleOrNull()

                resultado = if (valor != null) {
                    val fahrenheit = (valor * 1.8) + 32
                    "$valor °C = %.2f °F".format(fahrenheit)
                } else {
                    "Digite um valor válido"
                }

            }
        ) {
            Text("Converter")
        }

        Spacer(modifier = Modifier.height(20.dp))


        Text(
            text = resultado,
            fontSize = 22.sp,
            color = Color(0xFF0284C7)
        )


        Spacer(modifier = Modifier.height(40.dp))


        OutlinedButton(
            onClick = onVoltar
        ) {
            Text("Voltar ao Menu")
        }
    }
}



@Composable
fun TelaDado(onVoltar: () -> Unit) {

    var numero by remember { mutableStateOf(1) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {


        Text(
            text = "Dado Virtual",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )


        Spacer(modifier = Modifier.height(30.dp))


        Text(
            text = numero.toString(),
            fontSize = 72.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF059669)
        )


        Spacer(modifier = Modifier.height(30.dp))


        Button(
            onClick = {
                numero = (1..6).random()
            }
        ) {
            Text("Rolar Dado")
        }


        Spacer(modifier = Modifier.height(20.dp))


        if (numero == 6) {
            Text(
                text = "🎉 Número máximo!",
                fontSize = 20.sp,
                color = Color.Red
            )
        }


        Spacer(modifier = Modifier.height(40.dp))


        OutlinedButton(
            onClick = onVoltar
        ) {
            Text("Voltar ao Menu")
        }

    }
}
