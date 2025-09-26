

package br.com.fiap.jurismediador

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.jurismediador.ui.theme.JurisMediadorTheme
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JurisMediadorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Aqui passamos corretamente o contexto da Activity
                    LoginScreen {
                        startActivity(Intent(this@LoginActivity, HomeActivity::class.java))
                        finish() // remove LoginActivity da pilha
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var selectedTab by rememberSaveable { mutableStateOf(0) }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF1565C0), Color(0xFF0D47A1)))),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 64.dp)
        ) {
            Text(
                text = "JurisMediador",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Consulta inteligente de jurisprudências para\nmediadores e conciliadores",
                fontSize = 18.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .padding(top = 220.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            val scrollState = rememberScrollState()

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
            ) {
                TabRow(selectedTabIndex = selectedTab ) {
                    Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Entrar") })
                    Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Cadastrar") })
                }

                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (selectedTab == 0) {
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Email") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Senha") },
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = onLoginSuccess,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Entrar", color = Color.White)
                        }
                    } else {
                        var nome by rememberSaveable { mutableStateOf("") }
                        var idade by rememberSaveable { mutableStateOf("") }
                        var sexo by rememberSaveable { mutableStateOf("Masculino") }
                        var emailCadastro by rememberSaveable { mutableStateOf("") }
                        var oab by rememberSaveable { mutableStateOf("") }
                        var inscricao by rememberSaveable { mutableStateOf("") }

                        OutlinedTextField(
                            value = nome,
                            onValueChange = { nome = it },
                            label = { Text("Nome completo") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = idade,
                            onValueChange = { idade = it },
                            label = { Text("Idade") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = "Sexo",
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(end = 16.dp)
                            )

                            RadioButton(
                                selected = sexo == "Masculino",
                                onClick = { sexo = "Masculino" }
                            )
                            Text("Masculino", modifier = Modifier.padding(end = 16.dp))

                            RadioButton(
                                selected = sexo == "Feminino",
                                onClick = { sexo = "Feminino" }
                            )
                            Text("Feminino")

                        }
                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = emailCadastro,
                            onValueChange = { emailCadastro = it },
                            label = { Text("Email") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = oab,
                            onValueChange = { oab = it },
                            label = { Text("Número da OAB") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = inscricao,
                            onValueChange = { inscricao = it },
                            label = { Text("Inscrição no Cadastro Nacional") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = {
                                onLoginSuccess()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Finalizar Cadastro", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
