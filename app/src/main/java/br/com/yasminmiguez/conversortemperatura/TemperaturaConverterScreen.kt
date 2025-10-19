package br.com.yasminmiguez.conversortemperatura

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import br.com.yasminmiguez.Header
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@Composable
fun TemperaturaConverterScreen() {

    var celsius by remember { mutableStateOf("") }
    var fahrenheit by remember { mutableStateOf("") }
    var kelvin by remember { mutableStateOf("") }

    //Column para organizar os elementos um abaixo do outro
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        //Chamando o cabeçalho - header
        Header()


        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = celsius,
            onValueChange = { celsius = it },
            label = { Icon(Icons.Default.Home, contentDescription = null) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(16.dp))

        //Botao para converter
        Button(
            onClick = {
                val celsiusValue = celsius.toFloatOrNull()
                if (celsiusValue != null) {
                    val f = celsiusValue * 9 / 5 + 32
                    val k = celsiusValue + 273.15

                    //formatando os resultados
                    fahrenheit = "%.2f".format(f)
                    kelvin = "%.2f".format(k)
                }
            }
        ) {
            Text("Converter")
        }
        Spacer(modifier = Modifier.height(8.dp))


        //Botão para limpar
        Button(
            onClick = {
                celsius = ""
                fahrenheit = ""
                kelvin = ""
            }

        ) {
            Text("Limpar")
        }
        Spacer(modifier = Modifier.height(16.dp))

        //Exibindo os resultados das conversões
        Text(text = "Fahrenheit: $fahrenheit ºF")
        Text(text = "Kelvin: $kelvin ºK")
    }
}