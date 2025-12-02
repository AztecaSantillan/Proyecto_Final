package santillan.diego.pruebas.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
import santillan.diego.pruebas.ui.MyApp
import java.text.SimpleDateFormat
import java.util.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll


@Composable
fun AppNavigation(navController: NavController) {
    HomeScreen(
        onNavigateRutina = { fecha -> navController.navigate("Rutina/$fecha") },
        onNavigateProgreso = { navController.navigate("Progreso") },
        onNavigatePerfil = { navController.navigate("Perfil") },
        onNavigateToChat = { navController.navigate("Chat") },
        onAgregar = { fecha -> navController.navigate("SelectorE/$fecha") },
        onVerRutina = { fecha -> navController.navigate("Rutina/$fecha") }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateRutina: (String) -> Unit,
    onNavigateProgreso: () -> Unit,
    onNavigatePerfil: () -> Unit,
    onNavigateToChat: () -> Unit = {},
    onAgregar: (String) -> Unit,
    onVerRutina: (String) -> Unit
) {
    val datePickerState = rememberDatePickerState()
    val fechaSeleccionada = datePickerState.selectedDateMillis?.let {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        sdf.format(Date(it))
    }

    val fechaActual = remember {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        sdf.format(Date())
    }

    val rutinaDao = MyApp.db.rutinaDao()
    var rutinaExiste by remember { mutableStateOf(false) }


    LaunchedEffect(fechaSeleccionada) {
        if (fechaSeleccionada != null) {
            rutinaExiste = rutinaDao.getRutinasByFecha(fechaSeleccionada).isNotEmpty()
        }
    }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                fechaActual = fechaActual,
                RClick = onNavigateRutina,
                PClick = onNavigateProgreso,
                PerClick = onNavigatePerfil
            )
        },
        floatingActionButton = {
            if (fechaSeleccionada != null) {

                FloatingActionButton(
                    onClick = {
                        if (rutinaExiste) {
                            onVerRutina(fechaSeleccionada)
                        } else {
                            onAgregar(fechaSeleccionada)
                        }
                    },
                    containerColor = if (rutinaExiste) Color(0xFF009933) else Color(0xFF00CC44)
                ) {
                    Icon(
                        imageVector = if (rutinaExiste) Icons.Default.Visibility else Icons.Default.Add,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }
        }
        ,
        floatingActionButtonPosition = FabPosition.End
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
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
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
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

            DatePicker(
                state = datePickerState,
                showModeToggle = false
            )

            if (fechaSeleccionada != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = if (rutinaExiste) "Esta fecha ya tiene una rutina guardada" else "Puedes agregar ejercicios para este día",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}
@Composable
fun BottomNavigationBar(
    fechaActual: String,
    RClick: (String) -> Unit,
    PClick: () -> Unit = {},
    PerClick: () -> Unit = {}
) {
    NavigationBar(containerColor = Color(0xFF001900)) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") },
            selected = true,
            onClick = {}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.FitnessCenter, contentDescription = "Ejercicios") },
            label = { Text("Ejercicios") },
            selected = false,
            onClick = {RClick(fechaActual)}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Analytics, contentDescription = "Progreso") },
            label = { Text("Progreso") },
            selected = false,
            onClick = PClick
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("Perfil") },
            selected = false,
            onClick = PerClick
        )
    }
}
