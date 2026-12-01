package com.example.agroajuda.ui.ui.features

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.agroajuda.R
import com.example.agroajuda.ui.ui.theme.GreenDark
import com.example.agroajuda.ui.ui.theme.GreenPrimary
import com.example.agroajuda.ui.ui.theme.WhiteWarm

@Composable
fun TelaCadastroCliente(
    onCadastroFinalizado: () -> Unit,
    onBackClick: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var senhaVisivel by remember { mutableStateOf(false) }
    var descricao by remember { mutableStateOf("") }
    var mensagemErro by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteWarm)
    ) {
        LoginBackground() // Fundo com colinas e cores do projeto

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // Logo AgroAjuda com sombra e arredondamento
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White)
                    .shadow(elevation = 2.dp, shape = RoundedCornerShape(24.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_agroajuda),
                    contentDescription = "Logo AgroAjuda",
                    modifier = Modifier.size(70.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Crie sua conta de cliente",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = GreenDark,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Cadastre-se para solicitar assistência técnica para sua produção",
                fontSize = 15.sp,
                color = Color.DarkGray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp).padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Formulário estilizado com as cores e padrões do projeto
            Column(modifier = Modifier.fillMaxWidth()) {
                CadastroClienteLabel("Nome")
                CadastroClienteTextField(
                    value = nome,
                    onValueChange = { nome = it; mensagemErro = "" },
                    placeholder = "Digite seu nome completo"
                )

                Spacer(modifier = Modifier.height(16.dp))

                CadastroClienteLabel("Telefone")
                CadastroClienteTextField(
                    value = telefone,
                    onValueChange = { telefone = it; mensagemErro = "" },
                    placeholder = "(XX) XXXXX-XXXX"
                )

                Spacer(modifier = Modifier.height(16.dp))

                CadastroClienteLabel("E-mail")
                CadastroClienteTextField(
                    value = email,
                    onValueChange = { email = it; mensagemErro = "" },
                    placeholder = "seu@email.com"
                )

                Spacer(modifier = Modifier.height(16.dp))

                CadastroClienteLabel("Senha")
                OutlinedTextField(
                    value = senha,
                    onValueChange = { senha = it; mensagemErro = "" },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Crie sua senha", color = Color.Gray) },
                    shape = RoundedCornerShape(12.dp),
                    visualTransformation = if (senhaVisivel) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { senhaVisivel = !senhaVisivel }) {
                            Icon(
                                imageVector = if (senhaVisivel) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = if (senhaVisivel) "Ocultar senha" else "Mostrar senha",
                                tint = GreenPrimary
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        focusedBorderColor = GreenPrimary,
                        unfocusedBorderColor = Color(0xFFE0E0E0),
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                CadastroClienteLabel("Descrição")
                CadastroClienteTextField(
                    value = descricao,
                    onValueChange = { descricao = it; mensagemErro = "" },
                    placeholder = "Descreva sua necessidade",
                    singleLine = false
                )
            }

            if (mensagemErro.isNotEmpty()) {
                Text(
                    text = mensagemErro,
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    if (nome.isBlank() || telefone.isBlank() || email.isBlank() || senha.isBlank() || descricao.isBlank()) {
                        mensagemErro = "Preencha todos os campos obrigatórios."
                    } else {
                        onCadastroFinalizado()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Cadastrar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(40.dp))
        }

        // Seta de voltar movida para o final do Box para garantir que fique no topo da hierarquia de camadas
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .padding(8.dp)
                .align(Alignment.TopStart)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Voltar",
                tint = GreenDark
            )
        }
    }
}

@Composable
fun CadastroClienteLabel(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.Medium,
        color = GreenDark,
        modifier = Modifier.padding(bottom = 6.dp)
    )
}

@Composable
fun CadastroClienteTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .fillMaxWidth()
            .then(if (singleLine) Modifier.height(56.dp) else Modifier.heightIn(min = 100.dp)),
        placeholder = { Text(placeholder, color = Color.Gray) },
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            focusedBorderColor = GreenPrimary,
            unfocusedBorderColor = Color(0xFFE0E0E0),
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black
        ),
        singleLine = singleLine
    )
}
