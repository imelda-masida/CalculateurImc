package com.example.calculateurimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculateurimc.ui.theme.CalculateurImcTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculateurImcTheme {
                ImcScreen()
            }
        }
    }
}

fun calculerIMC(poids: String, taille: String): Double {
    val p = poids.toDoubleOrNull() ?: 0.0
    val t = taille.toDoubleOrNull() ?: 0.0
    return if (t > 0) p / (t * t) else 0.0
}

fun obtenirInterpretation(imc: Double): Pair<String, Color> {
    return when {
        imc == 0.0 -> "" to Color.Gray
        imc < 18.5 -> "Insuffisance pondérale" to Color(0xFF03A9F4)
        imc < 25.0 -> "Poids normal" to Color(0xFF4CAF50)
        imc < 30.0 -> "Surpoids" to Color(0xFFFF9800)
        else -> "Obésité" to Color(0xFFF44336)
    }
}

@Composable
fun ChampSaisie(valeur: String, label: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = valeur,
        onValueChange = onValueChange,
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )
}
@Composable
fun ZoneAffichageResultat(imc: Double) {
    val (message, couleur) = obtenirInterpretation(imc)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = couleur.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Votre IMC est de", style = MaterialTheme.typography.bodyLarge)
            Text(
                text = if (imc > 0) "%.2f".format(imc) else "--",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = couleur
            )
            if (message.isNotEmpty()) {
                Text(
                    text = message.uppercase(),
                    fontWeight = FontWeight.ExtraBold,
                    color = couleur
                )
            }
        }
    }
}


@Composable
fun ImcScreen(modifier: Modifier = Modifier) {

    var poidsInput by remember { mutableStateOf("") }
    var tailleInput by remember { mutableStateOf("") }
    var imcResultat by remember { mutableStateOf(0.0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Calculateur d'IMC",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )


        ChampSaisie(valeur = poidsInput, label = "Poids (kg)") { poidsInput = it }

        ChampSaisie(valeur = tailleInput, label = "Taille (m)") { tailleInput = it }

        Button(
            onClick = { imcResultat = calculerIMC(poidsInput, tailleInput) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("CALCULER L'IMC", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(8.dp))
        ZoneAffichageResultat(imc = imcResultat)
    }
}

@Preview(showBackground = true)
@Composable
fun ImcPreview() {
    CalculateurImcTheme {
        ImcScreen()
    }
}