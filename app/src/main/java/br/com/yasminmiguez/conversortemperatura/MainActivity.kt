package br.com.yasminmiguez.conversortemperatura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.yasminmiguez.conversortemperatura.ui.theme.ConversorTemperaturaTheme

class MainActivity : ComponentActivity() {

    // O método onCreate é chamado quando o app é aberto
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent é onde dizemos ao Android o que será desenhado na tela
        setContent {
            // Surface define o fundo e o estilo do app (usando o MaterialTheme)
            Surface (
                color = MaterialTheme.colorScheme.background
            ) {
                // Aqui chamamos a função principal da tela do app
                TemperaturaConverterScreen()
            }
        }
    }
}

// Essa anotação é usada para visualizar o app no Android Studio
@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    TemperaturaConverterScreen()
}