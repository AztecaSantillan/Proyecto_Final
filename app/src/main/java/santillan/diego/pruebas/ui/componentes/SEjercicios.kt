package santillan.diego.pruebas.ui.componentes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import santillan.diego.pruebas.data.database.AppDatabaseRutinas
import santillan.diego.pruebas.ui.viewmodels.SelectorEViewModel
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorE(
    fecha: String,
    onBackClick: () -> Unit = {},
    addClick: (List<String>) -> Unit = {}
) {
    val context = LocalContext.current
    val db = remember { AppDatabaseRutinas.getDatabase(context) }
    val viewModel = remember { SelectorEViewModel(db, fecha) }
    var searchText by remember { mutableStateOf(TextFieldValue("")) }

    val ejercicios = listOf(
        "Press de banca", "Sentadillas", "Dominadas", "Peso muerto",
        "Press militar", "Curl de bíceps", "Extensión de tríceps",
        "Elevaciones laterales", "Abdominales", "Zancadas"
    )

    var selectedEjercicios by remember { mutableStateOf(listOf<String>()) }

    val ejerciciosFiltrados = ejercicios.filter {
        it.contains(searchText.text, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Buscar ejercicios", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF004D00))
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    viewModel.guardarEjercicios(selectedEjercicios)
                    addClick(selectedEjercicios)
                },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44)),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Agregar", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize()
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                label = { Text("Buscar ejercicio") }
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ejerciciosFiltrados) { ejercicio ->
                    val isSelected = selectedEjercicios.contains(ejercicio)
                    Card(
                        modifier = Modifier.fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                selectedEjercicios =
                                    if (isSelected) selectedEjercicios - ejercicio
                                    else selectedEjercicios + ejercicio
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(0xFF00CC44) else Color(0xFF003300)
                        )
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(Icons.Default.FitnessCenter, null, tint = Color.White)
                            Spacer(Modifier.width(12.dp))
                            Text(ejercicio, fontSize = 18.sp, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
