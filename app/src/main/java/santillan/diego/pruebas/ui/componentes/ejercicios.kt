package santillan.diego.pruebas.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector


@Composable
fun EjerciciosScreen(
    dias: Int,
    onBackClick: () -> Unit = {},
    onNextClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF001A00))
            .padding(16.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
            tint = Color.White,
            modifier = Modifier.size(28.dp).clickable { onBackClick() }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Has seleccionado entrenar $dias días a la semana",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        var selectedDay by remember { mutableStateOf<Int?>(null) }
        val backgroundColor = if (selectedDay != null) Color(0xFF00CC44) else Color(0xFF003300)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF001900))
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Este es el entrenamiento para los dias seleccionado",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                if (dias == 1) {

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            ,
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = backgroundColor)

                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Back",
                                tint = Color(0xFF001A00),
                                modifier = Modifier)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                        ,
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = backgroundColor)

                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Back",
                                tint = Color(0xFF001A00),
                                modifier = Modifier)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                        ,
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = backgroundColor)

                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Back",
                                tint = Color(0xFF001A00),
                                modifier = Modifier)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                        ,
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = backgroundColor)

                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Back",
                                tint = Color(0xFF001A00),
                                modifier = Modifier)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                        ,
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = backgroundColor)

                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Back",
                                tint = Color(0xFF001A00),
                                modifier = Modifier)
                        }
                    }
                }
                else if (dias == 2) {

                    val backgroundColor = Color(0xFF1E1E1E)

                    // En lugar de imágenes, se usan íconos
                    val ejerciciosDia1: List<Pair<String, ImageVector>> = listOf(
                        "Press banca 4×8–12" to Icons.Default.Person,
                        "Dominadas/jalón 4×8–12" to Icons.Default.Person,
                        "Press militar 3×8–12" to Icons.Default.Person,
                        "Curl bíceps + fondos 3×12" to Icons.Default.Favorite
                    )

                    val ejerciciosDia2: List<Pair<String, ImageVector>> = listOf(
                        "Sentadillas 4×8–12" to Icons.Default.ArrowDropDown,
                        "Peso muerto rumano 3×10" to Icons.Default.Star,
                        "Zancadas 3×12 por pierna" to Icons.Default.Build,
                        "Abdominales 3×15–20" to Icons.Default.Check
                    )

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            "Entrenamiento para 2 días",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        )

                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Día 1
                            item {
                                Text(
                                    "Día 1 – Tren superior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia1) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            // Día 2
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 2 – Tren inferior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia2) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                        }

                        // Botón abajo
                        Button(
                            onClick = { onNextClick() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .padding(top = 8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44)),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("Siguiente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                else if (dias == 3) {

                    val backgroundColor = Color(0xFF1E1E1E)

                    // En lugar de imágenes, se usan íconos
                    val ejerciciosDia1: List<Pair<String, ImageVector>> = listOf(
                        "Press militar 4×8–12" to Icons.Default.Person,
                        "Press banca 4×8–12" to Icons.Default.Person,
                        "Remo con barra 3×8–12" to Icons.Default.Person,
                        "Curl bíceps + fondos 3×12" to Icons.Default.Favorite
                    )

                    val ejerciciosDia2: List<Pair<String, ImageVector>> = listOf(
                        "Peso muerto 4×8–12" to Icons.Default.ArrowDropDown,
                        "Sentadilla 3×10" to Icons.Default.Star,
                        "Gemelos 3x8-12" to Icons.Default.Build,
                        "Abdominales 3×15–20" to Icons.Default.Check
                    )

                    val ejerciciosDia3: List<Pair<String, ImageVector>> = listOf(
                        "Press inclinado 4×8–12" to Icons.Default.ArrowDropDown,
                        "Dominadas 3×10" to Icons.Default.Star,
                        "Laterales 3x8-12" to Icons.Default.Build,
                        "Triceps polea 3×15–20" to Icons.Default.Check
                    )

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            "Entrenamiento para 3 días",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        )

                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Día 1
                            item {
                                Text(
                                    "Día 1 – Tren superior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia1) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            // Día 2
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 2 – Tren inferior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia2) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                            //Dia 3
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 3 – Tren superior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia3) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                        }

                        // Botón abajo
                        Button(
                            onClick = { onNextClick() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .padding(top = 8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44)),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("Siguiente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }


                } else if (dias == 4) {

                    val backgroundColor = Color(0xFF1E1E1E)

                    // En lugar de imágenes, se usan íconos
                    val ejerciciosDia1: List<Pair<String, ImageVector>> = listOf(
                        "Press militar 4×8–12" to Icons.Default.Person,
                        "Press banca 4×8–12" to Icons.Default.Person,
                        "Remo con barra 3×8–12" to Icons.Default.Person,
                        "Curl bíceps + fondos 3×12" to Icons.Default.Favorite
                    )

                    val ejerciciosDia2: List<Pair<String, ImageVector>> = listOf(
                        "Peso muerto 4×8–12" to Icons.Default.ArrowDropDown,
                        "Sentadilla 3×10" to Icons.Default.Star,
                        "Gemelos 3x8-12" to Icons.Default.Build,
                        "Abdominales 3×15–20" to Icons.Default.Check
                    )

                    val ejerciciosDia3: List<Pair<String, ImageVector>> = listOf(
                        "Press inclinado 4×8–12" to Icons.Default.ArrowDropDown,
                        "Dominadas 3×10" to Icons.Default.Star,
                        "Laterales 3x8-12" to Icons.Default.Build,
                        "Triceps polea 3×15–20" to Icons.Default.Check
                    )

                    val ejerciciosDia4: List<Pair<String, ImageVector>> = listOf(
                        "Peso muerto 4×8–12" to Icons.Default.ArrowDropDown,
                        "Zancadas 3×10" to Icons.Default.Star,
                        "Hip thrust 3x8-12" to Icons.Default.Build,
                        "Abdominales 3×15–20" to Icons.Default.Check
                    )

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            "Entrenamiento para 3 días",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        )

                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Día 1
                            item {
                                Text(
                                    "Día 1 – Tren superior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia1) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            // Día 2
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 2 – Tren inferior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia2) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                            //Dia 3
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 3 – Tren superior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia3) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            //Dia 4
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 4 – Tren inferior",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia4) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                        }

                        // Botón abajo
                        Button(
                            onClick = { onNextClick() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .padding(top = 8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44)),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("Siguiente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }


                } else if (dias == 5) {

                    val backgroundColor = Color(0xFF1E1E1E)

                    // En lugar de imágenes, se usan íconos
                    val ejerciciosDia1: List<Pair<String, ImageVector>> = listOf(
                        "Press militar 4×8–12" to Icons.Default.Person,
                        "Press banca 4×8–12" to Icons.Default.Person,
                        "fondso 3×8–12" to Icons.Default.Person,
                        "elevaciones laterales 3×12" to Icons.Default.Favorite
                    )

                    val ejerciciosDia2: List<Pair<String, ImageVector>> = listOf(
                        "Dominadas 4×8–12" to Icons.Default.ArrowDropDown,
                        "Remo 3×10" to Icons.Default.Star,
                        "Face pull 3x8-12" to Icons.Default.Build,
                        "Curp de biceps 3×15–20" to Icons.Default.Check
                    )

                    val ejerciciosDia3: List<Pair<String, ImageVector>> = listOf(
                        "Sentadilla 4×8–12" to Icons.Default.ArrowDropDown,
                        "Peso muerto rumano 3×10" to Icons.Default.Star,
                        "Zancadas 3x8-12" to Icons.Default.Build,
                        "Gemelos 3×15–20" to Icons.Default.Check
                    )

                    val ejerciciosDia4: List<Pair<String, ImageVector>> = listOf(
                        "Press militar 4×8" to Icons.Default.Person,
                        "Press banca 4×8" to Icons.Default.Person,
                        "fondso 3×8" to Icons.Default.Person,
                        "elevaciones laterales 3×12" to Icons.Default.Favorite
                    )

                    val ejerciciosDia5: List<Pair<String, ImageVector>> = listOf(
                        "Dominadas 4×8–12" to Icons.Default.ArrowDropDown,
                        "Remo 3×10" to Icons.Default.Star,
                        "Face pull 3x8-12" to Icons.Default.Build,
                        "Curp de biceps 3×15–20" to Icons.Default.Check
                    )

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            "Entrenamiento para 3 días",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        )

                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Día 1
                            item {
                                Text(
                                    "Día 1 – Push",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia1) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            // Día 2
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 2 – Pull",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia2) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                            //Dia 3
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 3 – Pierna",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia3) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            //Dia 4
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 4 – Push ligero",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia4) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            //Dia 5
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 4 – Pull ligero",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia5) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                        }

                        // Botón abajo
                        Button(
                            onClick = { onNextClick() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .padding(top = 8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44)),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("Siguiente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                } else if (dias == 6) {

                    val backgroundColor = Color(0xFF1E1E1E)

                    // En lugar de imágenes, se usan íconos
                    val ejerciciosDia1: List<Pair<String, ImageVector>> = listOf(
                        "Press banca inclinado 4×8–12" to Icons.Default.Person,
                        "Press banca 4×8–12" to Icons.Default.Person,
                        "fondos 3×8–12" to Icons.Default.Person,
                        "press militar en maquina 3×12" to Icons.Default.Favorite
                    )

                    val ejerciciosDia2: List<Pair<String, ImageVector>> = listOf(
                        "Dominadas 4×8–12" to Icons.Default.ArrowDropDown,
                        "Remo 3×10" to Icons.Default.Star,
                        "Curp de biceps barra z 3x8-12" to Icons.Default.Build,
                        "Curp de biceps 3×15–20" to Icons.Default.Check
                    )

                    val ejerciciosDia3: List<Pair<String, ImageVector>> = listOf(
                        "Sentadilla 4×8–12" to Icons.Default.ArrowDropDown,
                        "Peso muerto rumano 3×10" to Icons.Default.Star,
                        "Peso muerto 3x8-12" to Icons.Default.Build,
                        "Sentadilla bulgara 3×12" to Icons.Default.Check
                    )

                    val ejerciciosDia4: List<Pair<String, ImageVector>> = listOf(
                        "Press en maquina 4×8" to Icons.Default.Person,
                        "Aperturas 4×8" to Icons.Default.Person,
                        "Press militar 3×8" to Icons.Default.Person,
                        "Fondos 3×12" to Icons.Default.Favorite
                    )

                    val ejerciciosDia5: List<Pair<String, ImageVector>> = listOf(
                        "Jalon al pecho 4×8–12" to Icons.Default.ArrowDropDown,
                        "Remo con mancuernas 3×10" to Icons.Default.Star,
                        "Curp de biceps 3x8-12" to Icons.Default.Build,
                        "Curp de biceps martillo 3×12" to Icons.Default.Check
                    )

                    val ejerciciosDia6: List<Pair<String, ImageVector>> = listOf(
                        "Sentadilla goblet 4×8–12" to Icons.Default.ArrowDropDown,
                        "Zancada 3×10" to Icons.Default.Star,
                        "Hip thrust 3x8-12" to Icons.Default.Build,
                        "Gemelos 3×12" to Icons.Default.Check
                    )

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            "Entrenamiento para 3 días",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        )

                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Día 1
                            item {
                                Text(
                                    "Día 1 – Push Pesado",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia1) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            // Día 2
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 2 – Pull Pesado",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia2) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                            //Dia 3
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 3 – Pierna Pesado",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia3) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            //Dia 4
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 4 – Push ligero",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia4) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            //Dia 5
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 5 – Pull ligero",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia5) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            //Dia 6
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    "Día 6 – Pierna ligero",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(ejerciciosDia6) { (nombre, icono) ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = backgroundColor)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = icono,
                                            contentDescription = nombre,
                                            tint = Color(0xFF00CC44),
                                            modifier = Modifier
                                                .size(60.dp)
                                                .padding(end = 16.dp)
                                        )
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                        }

                        // Botón abajo
                        Button(
                            onClick = { onNextClick() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .padding(top = 8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44)),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("Siguiente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick =  {onNextClick()},
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00CC44)),
                    shape = RoundedCornerShape(50)

                ) {
                    Text("Siguiente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }

            }
        }
    }
}
