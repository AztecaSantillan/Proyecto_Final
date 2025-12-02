package santillan.diego.pruebas.ui.componentes


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun EntrenadorApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {



        composable("home") {
            Entrenador(navController)
        }

        composable("ejercicios/{fecha}") { backStackEntry ->
            val fecha = backStackEntry.arguments?.getString("fecha") ?: ""
            Ejercicios(navController, fecha)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Entrenador(navController: NavController,onNavigateToChat: () -> Unit = {}) {
    val datePickerState = rememberDatePickerState()

    Scaffold(
        bottomBar = { Navigation(navController) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()

                .background(Color(0xFF001A00))
                .padding(padding)
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Santillan",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                IconButton(onClick = onNavigateToChat) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Chat,
                        contentDescription = "Chat",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                colors = CardDefaults.cardColors(containerColor = Color.DarkGray)
            ) {
                Box {
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .background(Color(0xAA000000))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "Recomendación del día",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Guía para principiantes de entrenamiento de fuerza",
                            fontSize = 12.sp,
                            color = Color.LightGray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Column(
                modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                DatePicker(state = datePickerState)

                Spacer(modifier = Modifier.height(16.dp))

                val fechaSeleccionada = datePickerState.selectedDateMillis

                Button(
                    enabled = fechaSeleccionada != null,
                    onClick = {
                        navController.navigate("ejercicios/${fechaSeleccionada.toString()}")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44))
                ) {
                    Text("Ir a ejercicios")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Ejercicios(navController: NavController, fecha: String) {
    var ejercicios by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ejercicios del día") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF001900))
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Fecha seleccionada: $fecha", color = Color.White)

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = ejercicios,
                onValueChange = { ejercicios = it },
                label = { Text("Escribe los ejercicios") },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { /* Guardar ejercicios en DB o memoria */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44))
            ) {
                Text("Guardar Ejercicios")
            }
        }
    }
}

@Composable
fun Navigation(navController: NavController) {
    NavigationBar(containerColor = Color(0xFF001900)) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") },
            selected = true,
            onClick = {}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Add, contentDescription = "Rutina") },
            label = { Text("Personas") },
            selected = false,
            onClick = {}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("Perfil") },
            selected = false,
            onClick = {navController.navigate("PerfilEntrenador")}
        )
    }
}
