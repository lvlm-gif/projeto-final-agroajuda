package com.example.agroajuda.ui.ui.features

import android.graphics.ImageDecoder
import android.os.Build
import android.provider.MediaStore
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.agroajuda.R
import com.example.agroajuda.model.Profissional
import com.example.agroajuda.model.Solicitacao
import com.example.agroajuda.ui.ui.theme.GreenDark
import com.example.agroajuda.ui.ui.theme.GreenLight
import com.example.agroajuda.ui.ui.theme.GreenPrimary
import com.example.agroajuda.ui.ui.theme.WhiteWarm
import com.example.agroajuda.ui.viewmodel.ProfissionalViewModel
import com.example.agroajuda.ui.viewmodel.SolicitacaoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaStatusSolicitacao(
    solicitacaoViewModel: SolicitacaoViewModel,
    profissionalViewModel: ProfissionalViewModel,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    val solicitacoes by solicitacaoViewModel.allSolicitacoes.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(end = 48.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.logo_agroajuda),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = GreenDark, fontWeight = FontWeight.Bold)) {
                                    append("Agro")
                                }
                                withStyle(style = SpanStyle(color = GreenPrimary, fontWeight = FontWeight.Bold)) {
                                    append("Ajuda")
                                }
                            },
                            fontSize = 20.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = GreenDark
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = GreenPrimary.copy(alpha = 0.1f)
                )
            )
        },
        containerColor = WhiteWarm
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GreenPrimary.copy(alpha = 0.1f))
                    .padding(bottom = 24.dp, top = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Minhas solicitações",
                        color = GreenDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Toque em um cartão para ver os detalhes",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (solicitacoes.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize().padding(top = 100.dp), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Nenhuma solicitação encontrada.",
                        color = Color.Gray,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    solicitacoes.forEach { solicitacao ->
                        CardSolicitacaoStatus(
                            solicitacao = solicitacao,
                            profissionalViewModel = profissionalViewModel
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun CardSolicitacaoStatus(
    solicitacao: Solicitacao,
    profissionalViewModel: ProfissionalViewModel
) {
    val profissional by profissionalViewModel.getProfissionalById(solicitacao.profissionalId).collectAsState(initial = null)
    var expanded by remember { mutableStateOf(false) }
    val rotationState by animateFloatAsState(targetValue = if (expanded) 180f else 0f, label = "rotation")
    
    val context = LocalContext.current
    val bitmap = remember(profissional?.fotoUri) {
        profissional?.fotoUri?.let { uriString ->
            try {
                val uri = uriString.toUri()
                if (Build.VERSION.SDK_INT < 28) {
                    @Suppress("DEPRECATION")
                    MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
                } else {
                    val source = ImageDecoder.createSource(context.contentResolver, uri)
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
            .clickable { expanded = !expanded }
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Foto do Profissional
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
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = GreenPrimary,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = profissional?.nome ?: "Carregando...",
                        color = GreenDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                    Text(
                        text = profissional?.tipo ?: "",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        color = when (solicitacao.status) {
                            "Aceita" -> Color(0xFFE8F5E9)
                            "Concluída" -> Color(0xFFE3F2FD)
                            else -> Color(0xFFFFF9C4)
                        },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = solicitacao.status,
                            color = when (solicitacao.status) {
                                "Aceita" -> Color(0xFF2E7D32)
                                "Concluída" -> Color(0xFF1976D2)
                                else -> Color(0xFFFBC02D)
                            },
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = if (expanded) "Recolher" else "Expandir",
                    tint = Color.LightGray,
                    modifier = Modifier.rotate(rotationState)
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 20.dp)) {
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "DESCRIÇÃO",
                        color = GreenPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = solicitacao.descricao.ifBlank { "Sem descrição fornecida." },
                        color = Color.DarkGray,
                        fontSize = 15.sp,
                        lineHeight = 22.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        InfoBox(
                            icon = Icons.Default.DateRange,
                            label = "Data",
                            value = solicitacao.data,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        InfoBox(
                            icon = Icons.Default.Call,
                            label = "Telefone",
                            value = profissional?.telefone ?: "N/D",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Andamento da solicitação",
                        color = GreenDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    val statusPendente = TimelineStatus.ACTIVE
                    val statusAceita = if (solicitacao.status == "Aceita" || solicitacao.status == "Concluída") TimelineStatus.ACTIVE else TimelineStatus.INACTIVE
                    val statusConcluida = if (solicitacao.status == "Concluída") TimelineStatus.ACTIVE else TimelineStatus.INACTIVE

                    TimelineItem(
                        title = "Pendente",
                        description = "Aguardando a confirmação do profissional.",
                        status = statusPendente,
                        isCurrent = solicitacao.status == "Pendente",
                        isLast = false
                    )
                    TimelineItem(
                        title = "Aceita",
                        description = "O profissional já aceitou a solicitação.",
                        status = statusAceita,
                        isCurrent = solicitacao.status == "Aceita",
                        isLast = false
                    )
                    TimelineItem(
                        title = "Concluída",
                        description = "O atendimento foi finalizado.",
                        status = statusConcluida,
                        isCurrent = solicitacao.status == "Concluída",
                        isLast = true
                    )
                }
            }
        }
    }
}

@Composable
fun InfoBox(icon: ImageVector, label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Color(0xFFF5F5F5),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(text = label, color = Color.Gray, fontSize = 11.sp)
                Text(text = value, color = GreenDark, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
    }
}

enum class TimelineStatus { ACTIVE, INACTIVE }

@Composable
fun TimelineItem(
    title: String,
    description: String,
    status: TimelineStatus,
    isCurrent: Boolean,
    isLast: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(32.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(if (status == TimelineStatus.ACTIVE) Color(0xFFFBC02D) else Color(0xFFE0E0E0)),
                contentAlignment = Alignment.Center
            ) {
                if (isCurrent) {
                    Icon(
                        imageVector = Icons.Default.DateRange, // Placeholder for a better icon
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                } else if (status == TimelineStatus.ACTIVE) {
                    Text(text = "✓", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(Color(0xFFE0E0E0))
                )
            }
        }
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(modifier = Modifier.padding(bottom = 20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = if (status == TimelineStatus.ACTIVE) GreenDark else Color.Gray
                )
                if (isCurrent) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        color = Color(0xFFFFF9C4),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = "ETAPA ATUAL",
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFFBC02D)
                        )
                    }
                }
            }
            Text(
                text = description,
                fontSize = 13.sp,
                color = if (status == TimelineStatus.ACTIVE) Color.DarkGray else Color.LightGray
            )
        }
    }
}
