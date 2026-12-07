
package com.example.agroajuda.ui.ui.features

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import android.graphics.ImageDecoder
import android.os.Build
import android.provider.MediaStore
import com.example.agroajuda.R
import com.example.agroajuda.model.Profissional
import com.example.agroajuda.ui.ui.theme.GreenDark
import com.example.agroajuda.ui.ui.theme.GreenLight
import com.example.agroajuda.ui.ui.theme.GreenPrimary
import com.example.agroajuda.ui.ui.theme.WhiteWarm
import com.example.agroajuda.ui.viewmodel.ProfissionalViewModel

@Composable
fun TelaPrincipal(
    profissionalViewModel: ProfissionalViewModel,
    onCadastrarClick: () -> Unit,
    onProfissionalClick: (Int) -> Unit,
    onStatusClick: () -> Unit = {}
) {
    val profissionais by profissionalViewModel.allProfissionais.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteWarm)
    ) {
        LandscapeBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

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

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = GreenDark,
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append("Agro")
                    }
                    withStyle(
                        style = SpanStyle(
                            color = GreenPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append("Ajuda")
                    }
                },
                fontSize = 36.sp,
                letterSpacing = (-1).sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Assistência técnica para\najudar sua produção",
                textAlign = TextAlign.Center,
                color = Color.DarkGray,
                fontSize = 17.sp,
                lineHeight = 24.sp,
                modifier = Modifier.padding(horizontal = 40.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onCadastrarClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = GreenPrimary
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .height(48.dp)
                    .widthIn(min = 200.dp)
            ) {
                Text(
                    text = "Cadastrar",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(100.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shape = RoundedCornerShape(
                    topStart = 32.dp,
                    topEnd = 32.dp
                ),
                shadowElevation = 16.dp
            ) {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 24.dp, vertical = 32.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = "Profissionais disponíveis",
                        color = GreenDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Mensagem exibida quando não existem profissionais cadastrados.
                    if (profissionais.isEmpty()) {
                        Text(
                            text = "Nenhum profissional cadastrado no momento. Volte em breve!",
                            color = Color.Gray,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 24.dp)
                        )
                    } else {
                        profissionais.forEach { profissional ->
                            ItemProfissional(profissional) {
                                onProfissionalClick(profissional.id)
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 12.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = GreenDark,
                shape = RoundedCornerShape(
                    topStart = 12.dp,
                    bottomStart = 12.dp,
                    bottomEnd = 12.dp
                ),
                shadowElevation = 4.dp
            ) {
                Text(
                    text = stringResource(R.string.ver_status_solicitacao),
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            IconButton(
                onClick = onStatusClick
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = stringResource(
                        R.string.ver_status_solicitacao
                    ),
                    tint = GreenDark,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}

@Composable
fun LandscapeBackground() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(500.dp)
    ) {
        val width = size.width
        val height = size.height

        val path1 = Path().apply {
            moveTo(0f, height * 0.7f)
            quadraticBezierTo(
                width * 0.25f,
                height * 0.6f,
                width * 0.5f,
                height * 0.75f
            )
            quadraticBezierTo(
                width * 0.75f,
                height * 0.9f,
                width,
                height * 0.7f
            )
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }

        drawPath(path1, GreenLight.copy(alpha = 0.2f))

        val path2 = Path().apply {
            moveTo(0f, height * 0.8f)
            quadraticBezierTo(
                width * 0.4f,
                height * 0.7f,
                width * 0.7f,
                height * 0.85f
            )
            quadraticBezierTo(
                width * 0.9f,
                height * 0.95f,
                width,
                height * 0.8f
            )
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }

        drawPath(path2, GreenLight.copy(alpha = 0.4f))

        fun drawLeaf(x: Float, y: Float, scale: Float) {
            val leafPath = Path().apply {
                moveTo(x, y)
                quadraticBezierTo(
                    x + 15 * scale,
                    y - 30 * scale,
                    x + 30 * scale,
                    y
                )
                quadraticBezierTo(
                    x + 15 * scale,
                    y + 30 * scale,
                    x,
                    y
                )
                close()
            }

            drawPath(leafPath, GreenLight.copy(alpha = 0.3f))
        }

        drawLeaf(width * 0.15f, height * 0.68f, 1.2f)
        drawLeaf(width * 0.85f, height * 0.75f, 1.5f)
        drawLeaf(width * 0.55f, height * 0.82f, 1.0f)
    }
}

@Composable
fun ItemProfissional(
    profissional: Profissional,
    onClick: () -> Unit
) {
    val context = LocalContext.current

    val bitmap = remember(profissional.fotoUri) {
        profissional.fotoUri?.let { uriString ->
            try {
                val uri = uriString.toUri()

                if (Build.VERSION.SDK_INT < 28) {
                    @Suppress("DEPRECATION")
                    MediaStore.Images.Media.getBitmap(
                        context.contentResolver,
                        uri
                    )
                } else {
                    val source = ImageDecoder.createSource(
                        context.contentResolver,
                        uri
                    )
                    ImageDecoder.decodeBitmap(source)
                }
            } catch (_: Exception) {
                null
            }
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(GreenLight.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                if (bitmap != null) {
                    Image(
                        bitmap = bitmap.asImageBitmap(),
                        contentDescription = "Foto de ${profissional.nome}",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = profissional.nome,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = GreenDark
                )

                Text(
                    text = profissional.tipo,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = Color.LightGray,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}
