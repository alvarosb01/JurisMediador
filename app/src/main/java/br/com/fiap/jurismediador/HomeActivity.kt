package br.com.fiap.jurismediador
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.jurismediador.ui.theme.JurisMediadorTheme



class HomeActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JurisMediadorTheme {
                HomeScreen()
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Olá, Dra Eduarda Lucivan", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("Mediador(a)", fontSize = 14.sp, color = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { /* notificações */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notificações", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1976D2))
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(selected = selectedTab == 0, onClick = { selectedTab = 0 }, icon = {
                    Icon(Icons.Default.Home, contentDescription = "Home")
                }, label = { Text("Home") })

                NavigationBarItem(selected = selectedTab == 1, onClick = { selectedTab = 1 }, icon = {
                    Icon(Icons.Default.Refresh, contentDescription = "Atualizações")
                }, label = { Text("Atualizações") })

                NavigationBarItem(selected = selectedTab == 2, onClick = { selectedTab = 2 }, icon = {
                    Icon(Icons.Default.List, contentDescription = "Histórico")
                }, label = { Text("Histórico") })

                NavigationBarItem(selected = selectedTab == 3, onClick = { selectedTab = 3 }, icon = {
                    Icon(Icons.Default.Person, contentDescription = "Perfil")
                }, label = { Text("Perfil") })
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.White)
        ) {
            when (selectedTab) {
                0 -> Column(modifier = Modifier.padding(16.dp)) {
                    WelcomeCard()
                    Spacer(modifier = Modifier.height(16.dp))
                    DestaquesSection()
                }
                1 -> AtualizacoesScreen()
                2 -> HistoricoScreen()
                3 -> PerfilScreen()
            }
        }
    }
}

@Composable
fun WelcomeCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Bem-vindo ao JurisMediador", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Consulte jurisprudências e súmulas atualizadas do sistema judicial brasileiro para embasar suas mediações e conciliações com maior segurança jurídica.",
                fontSize = 14.sp,
                color = Color.Black
            )
        }
    }
}

@Composable
fun DestaquesSection() {
    Column {
        Text("Em Destaque", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
        Spacer(modifier = Modifier.height(8.dp))

        DestaqueItem(
            tipo = "Jurisprudência",
            titulo = "Nova jurisprudência sobre mediação digital",
            descricao = "STF reconhece validade de acordos firmados em plataformas digitais",
            isNovo = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        DestaqueItem(
            tipo = "Súmula",
            titulo = "Súmula 650 - Mediação prévia obrigatória",
            descricao = "Estabelece diretrizes para mediação prévia em conflitos familiares"
        )

        Spacer(modifier = Modifier.height(10.dp))

        DestaqueItem(
            tipo = "Jurisprudência",
            titulo = "TJSP reforça papel do mediador em conflitos empresariais",
            descricao = "Decisão destaca a importância da mediação na resolução de litígios societários"
        )

        Spacer(modifier = Modifier.height(10.dp))

        DestaqueItem(
            tipo = "Súmula",
            titulo = "Súmula 712 - Validade de mediação extrajudicial",
            descricao = "Reconhece a eficácia jurídica de acordos celebrados fora do ambiente judicial"
        )

        Spacer(modifier = Modifier.height(10.dp))

        DestaqueItem(
            tipo = "Notícia",
            titulo = "CNJ lança plataforma nacional de mediação online",
            descricao = "Ferramenta permitirá agendamento e acompanhamento de sessões de mediação virtual",
            isNovo = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        DestaqueItem(
            tipo = "Jurisprudência",
            titulo = "STJ decide sobre confidencialidade em mediações",
            descricao = "Confirma que informações compartilhadas em sessões são protegidas por sigilo legal"
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(onClick = { /* Ver mais */ }) {
            Text("Ver mais destaques", color = Color(0xFF1976D2))
        }
    }
}

@Composable
fun DestaqueItem(tipo: String, titulo: String, descricao: String, isNovo: Boolean = false) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(tipo, fontWeight = FontWeight.Bold, color = Color.Black)
                if (isNovo) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Novo", color = Color.Red, fontSize = 12.sp)
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(titulo, fontWeight = FontWeight.SemiBold, color = Color.Black)
            Text(descricao, fontSize = 12.sp, color = Color.DarkGray)
        }
    }
}

@Composable
fun AtualizacoesScreen() {
    val atualizacoes = listOf(
        "Nova súmula sobre conciliação trabalhista",
        "Atualização no código de processo civil",
        "Jurisprudência sobre mediação digital",
        "Mudança na lei de mediação familiar"
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Atualizações Recentes", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(atualizacoes) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(item, fontWeight = FontWeight.SemiBold, color = Color.Black)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Clique para ver detalhes", fontSize = 12.sp, color = Color(0xFF1976D2))
                    }
                }
            }
        }
    }
}

data class Mediacao(
    val tipo: String,
    val data: String,
    val descricao: String,
    val status: String
)

@Composable
fun HistoricoScreen() {
    val historico = listOf(
        HistoricoItem(
            tipo = "Mediação Familiar",
            titulo = "Acordo firmado entre as partes",
            descricao = "Sessão realizada em 28/08/2025 com resultado positivo"
        ),
        HistoricoItem(
            tipo = "Mediação Trabalhista",
            titulo = "Conciliação parcial",
            descricao = "Sessão de 26/08/2025 com acordo em parte das demandas"
        ),
        HistoricoItem(
            tipo = "Mediação Cível",
            titulo = "Sem acordo",
            descricao = "Sessão de 24/08/2025 encerrada sem consenso"
        )
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Histórico de Mediações", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(historico) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(item.tipo, fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(item.titulo, fontWeight = FontWeight.SemiBold, color = Color.Black)
                        Text(item.descricao, fontSize = 12.sp, color = Color.DarkGray)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(onClick = { /* ação de ver mais */ }) {
            Text("Ver mais registros", color = Color(0xFF1976D2))
        }
    }
}

data class HistoricoItem(val tipo: String, val titulo: String, val descricao: String)



@Composable
fun PerfilScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Foto de perfil (ícone genérico)
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Foto de perfil",
            modifier = Modifier
                .size(100.dp)
                .padding(8.dp),
            tint = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Nome e especialidade
        Text("Dra Eduarda Lucivan", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Text("Especialidade: Mediação Familiar", fontSize = 16.sp, color = Color.DarkGray)

        Spacer(modifier = Modifier.height(24.dp))

        // Informações detalhadas
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                InfoItem(label = "Email", value = "eduarda.lucivan@jurismediador.com")
                InfoItem(label = "Telefone", value = "(81) 99999-1234")
                InfoItem(label = "Cidade", value = "Recife - PE")
                InfoItem(label = "Número da OAB", value = "PE123456")
                InfoItem(label = "Inscrição Nacional", value = "CNM-987654")
                InfoItem(label = "Último acesso", value = "30/08/2025 às 13:42")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Botão de logout
        Button(
            onClick = { /* ação de logout */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sair da conta", color = Color.White)
        }
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(label, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color.Black)
        Text(value, fontSize = 14.sp, color = Color.DarkGray)
    }
}