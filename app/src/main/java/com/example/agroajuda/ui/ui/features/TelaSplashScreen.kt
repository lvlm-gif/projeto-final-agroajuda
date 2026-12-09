package com.example.agroajuda.ui.ui.features

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.agroajuda.R
import com.example.agroajuda.ui.ui.theme.GreenDark
import com.example.agroajuda.ui.ui.theme.WhiteWarm
import kotlinx.coroutines.delay

@Composable
fun TelaSplashScreen(onTimeout: () -> Unit) {
    // Timer de 2 segundos para transição automática para a próxima tela
    LaunchedEffect(Unit) {
        delay(2000L)
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteWarm),
        contentAlignment = BiasAlignment(0f, -0.2f) // Posiciona os elementos um pouco acima do centro vertical
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo AgroAjuda - Tamanho reduzido para melhor proporção
            Image(
                painter = painterResource(id = R.drawable.logo_agroajuda),
                contentDescription = null,
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Nome do App - Utilizando headlineMedium para consistência com a tipografia do projeto
            Text(
                text = "AgroAjuda",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = GreenDark,
                    letterSpacing = (-1).sp
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Frase de efeito - Tamanho reduzido e texto centralizado
            Text(
                text = stringResource(id = R.string.splash_phrase),
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = GreenDark.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.padding(horizontal = 40.dp)
            )
        }
    }
}
