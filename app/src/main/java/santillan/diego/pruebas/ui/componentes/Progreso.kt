package santillan.diego.pruebas.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgresoScreen(
    onNavigateInicio: () -> Unit,
    onNavigateEjercicios: () -> Unit,
    onNavigatePerfil: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tu Evolución", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF001900))
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF001900)) {

                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateInicio,
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateEjercicios,
                    icon = { Icon(Icons.Default.FitnessCenter, contentDescription = "Ejercicios") },
                    label = { Text("Ejercicios") }
                )

                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Analytics, contentDescription = "Progreso") },
                    label = { Text("Progreso") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = onNavigatePerfil,
                    icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                    label = { Text("Perfil") }
                )
            }
        },
        containerColor = Color(0xFF001F0F)
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(Color(0xFF003D1F)),
                shape = MaterialTheme.shapes.medium
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Evolución del Peso Corporal", color = Color.White, fontSize = 18.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("78 kg", color = Color.White, fontSize = 32.sp)
                    Text("Último Mes: -2 kg", color = Color(0xFF7CFF8B))
                    Spacer(Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .background(Color(0xFF00552A))
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Text("Progreso en Ejercicios Clave", color = Color.White, fontSize = 18.sp)

            Spacer(Modifier.height(10.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ProgressMiniCard("Sentadilla", "Máx: 100 kg")
                ProgressMiniCard("Press Banca", "Máx: 80 kg")
            }

            Spacer(Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(Color(0xFF003D1F)),
                shape = MaterialTheme.shapes.medium
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Resumen Reciente", color = Color.White, fontSize = 18.sp)
                    Spacer(Modifier.height(12.dp))
                    SummaryItem("🔥", "Racha de 5 entrenamientos", "¡Sigue así!")
                    SummaryItem("🏆", "Nuevo récord: Sentadilla", "100 kg - ¡Impresionante!")
                    SummaryItem("✅", "10 entrenamientos este mes", "¡Constancia es la clave!")
                }
            }
        }
    }
}

@Composable
fun ProgressMiniCard(titulo: String, data: String) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(130.dp),
        colors = CardDefaults.cardColors(Color(0xFF004725))
    ) {
        Box(modifier = Modifier.fillMaxSize().padding(12.dp)) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .background(Color(0xFF00FF5A).copy(alpha = 0.4f))
                )
                Spacer(Modifier.height(8.dp))
                Text(titulo, color = Color.White, fontSize = 14.sp)
                Text(data, color = Color.LightGray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun SummaryItem(emoji: String, title: String, desc: String) {
    Column(Modifier.padding(vertical = 6.dp)) {
        Text("$emoji  $title", color = Color.White, fontSize = 15.sp)
        Text(desc, color = Color.LightGray, fontSize = 13.sp)
    }
}
