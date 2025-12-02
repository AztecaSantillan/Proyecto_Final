package santillan.diego.pruebas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import santillan.diego.pruebas.ui.componentes.AppNavigation
import santillan.diego.pruebas.ui.componentes.ChatScreenContent
import santillan.diego.pruebas.ui.componentes.FitnessLevelScreen
import santillan.diego.pruebas.ui.componentes.SeleccionDiasScreen
import santillan.diego.pruebas.ui.componentes.EjerciciosScreen
import santillan.diego.pruebas.ui.componentes.Entrenador
import santillan.diego.pruebas.ui.componentes.ProfilEntrenador
import santillan.diego.pruebas.ui.componentes.ProfilScreen
import santillan.diego.pruebas.ui.componentes.ProgresoScreen
import santillan.diego.pruebas.ui.componentes.RutinaScreen
import santillan.diego.pruebas.ui.componentes.Seleccion
import santillan.diego.pruebas.ui.componentes.SelectorE

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavi()
        }
    }
}

@Composable
fun AppNavi() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Inicio"
    ) {
        // Pantalla de seleccion entre entrenador y usuario
        composable("Inicio") {
            Seleccion (
                onBeginnerClick = { navController.navigate("fitnessLevel") },
                onAdvancedClick = { navController.navigate("EntrenadorApp") }
            )
        }
        // Pantalla de seleccion de nivel
        composable("fitnessLevel") {
            FitnessLevelScreen(
                onBackClick = { navController.navigate("Inicio") },
                onBeginnerClick = { navController.navigate("seleccionDias") },
                onAdvancedClick = { navController.navigate("AppNavigation") }
            )
        }

        // Pantalla (Principiante) de seleccion de dias
        composable("seleccionDias") {
            SeleccionDiasScreen(
                onBackClick = { navController.popBackStack() },
                onNextClick = { diasSeleccionados ->
                    diasSeleccionados?.let {
                        navController.navigate("ejercicios/$it")
                    }
                }
            )
        }

        // Pantalla (Principiante) de ejercicios con los dias seleccionados
        composable("ejercicios/{dias}") { backStackEntry ->
            val dias = backStackEntry.arguments?.getString("dias") ?: "0"
            EjerciciosScreen(
                dias = dias.toInt(),
                onBackClick = { navController.popBackStack() },
                onNextClick = { navController.navigate("AppNavigation") }
            )

        }
        // Pantalla Inicio de app
        composable("AppNavigation") { backStackEntry ->
            AppNavigation(navController)
        }

        // Pantalla 6
        composable("EntrenadorApp") { backStackEntry ->
            Entrenador(navController,onNavigateToChat = { navController.navigate("Chat") })

        }
        // Pantalla de seleccion de ejercicios
        composable("SelectorE/{fecha}") {
            val fecha = it.arguments?.getString("fecha") ?: ""
            SelectorE(
                fecha = fecha,
                onBackClick = { navController.popBackStack() },
                addClick = { navController.navigate("AppNavigation") }
            )
        }
        //Perfil
        composable("Perfil") { backStackEntry ->
            ProfilScreen(
                onNavigateInicio = { navController.navigate("AppNavigation") },
                onNavigateEjercicios = { navController.navigate("SelectorE") },
                onNavigateProgreso = { navController.navigate("Progreso") }
            )
        }
        //Progreso
        composable("Progreso") {
            ProgresoScreen(
                onNavigateInicio = { navController.navigate("AppNavigation") },
                onNavigateEjercicios = { navController.navigate("SelectorE") },
                onNavigatePerfil = { navController.navigate("Perfil") }
            )
        }
        //Pantalla de entrenador
        composable("PerfilEntrenador") { backStackEntry ->
            ProfilEntrenador(
                onNavigateInicio = { navController.navigate("EntrenadorApp") },
                onNavigatePersonas = { navController.navigate("") }
            )
        }
        //chat
        composable("Chat") { backStackEntry ->
            ChatScreenContent(onBackClick = { navController.popBackStack() })
        }

        //Ver ejercicios
        composable("rutina/{fecha}") { backStackEntry ->
            val fecha = backStackEntry.arguments?.getString("fecha") ?: ""
            RutinaScreen(
                fecha = fecha,
                onBackClick = { navController.popBackStack() }
            )
        }





    }

}
