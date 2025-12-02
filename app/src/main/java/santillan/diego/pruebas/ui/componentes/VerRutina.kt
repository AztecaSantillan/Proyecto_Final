package santillan.diego.pruebas.ui.componentes

import santillan.diego.pruebas.data.RutinaViewModel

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import santillan.diego.pruebas.data.database.AppDatabase
import santillan.diego.pruebas.data.database.AppDatabaseRutinas
import santillan.diego.pruebas.ui.viewmodels.SelectorEViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RutinaScreen(
    fecha: String,
    onBackClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val db = remember { AppDatabaseRutinas.getDatabase(context) }
    val viewModel = remember { SelectorEViewModel(db, fecha) }

    LaunchedEffect(fecha) {
        viewModel.cargarRutina()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Rutina del $fecha") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(viewModel.listaRutina) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF004D00))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.FitnessCenter, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = item.ejercicio, color = Color.White, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}
