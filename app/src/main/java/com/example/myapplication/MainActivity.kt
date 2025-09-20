package com.example.myapplication


import android.os.Bundle
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.LoginScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.RegisterScreen
import com.example.myapplication.ui.theme.UserFormScreen
import com.example.myapplication.ui.theme.UsersScreen
import com.example.myapplication.ui.theme.WelcomeScreen
import com.example.myapplication.ui.theme.UsersReadOnlyScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = "welcome"
                    ) {
                        composable("welcome") {
                            WelcomeScreen(
                                onGoToLogin = { navController.navigate("login") },
                                onGoToRegister = { navController.navigate("register") },
                                onGoToUsersReadOnly = { navController.navigate("users_readonly") }
                            )
                        }
                        composable("login") {
                            LoginScreen(
                                innerPadding = PaddingValues(),
                                onLogin = { navController.navigate("users") }
                            )
                        }
                        composable("register") {
                            RegisterScreen(
                                onBack = { navController.navigateUp() }
                            )
                        }
                        composable("users_readonly") {
                            UsersReadOnlyScreen(
                                onBack = { navController.navigateUp() }
                            )
                        }
                        composable("users") {
                            UsersScreen(
                                onBack = { navController.navigateUp() },
                                onAdd = { navController.navigate("userForm") },
                                onEdit = { email, password, nombre, carnet, carrera ->
                                    val e = Uri.encode(email)
                                    val p = Uri.encode(password)
                                    val n = Uri.encode(nombre)
                                    val c = Uri.encode(carnet)
                                    val ca = Uri.encode(carrera)
                                    navController.navigate("userForm?email=$e&password=$p&nombre=$n&carnet=$c&carrera=$ca")
                                }
                            )
                        }
                        composable(
                            route = "userForm?email={email}&password={password}&nombre={nombre}&carnet={carnet}&carrera={carrera}",
                            arguments = listOf(
                                navArgument("email") { type = NavType.StringType; nullable = true; defaultValue = null },
                                navArgument("password") { type = NavType.StringType; nullable = true; defaultValue = null },
                                navArgument("nombre") { type = NavType.StringType; nullable = true; defaultValue = null },
                                navArgument("carnet") { type = NavType.StringType; nullable = true; defaultValue = null },
                                navArgument("carrera") { type = NavType.StringType; nullable = true; defaultValue = null }
                            )
                        ) { backStackEntry ->
                            val email = backStackEntry.arguments?.getString("email")
                            val password = backStackEntry.arguments?.getString("password")
                            val nombre = backStackEntry.arguments?.getString("nombre")
                            val carnet = backStackEntry.arguments?.getString("carnet")
                            val carrera = backStackEntry.arguments?.getString("carrera")
                            UserFormScreen(
                                initialEmail = email,
                                initialPassword = password,
                                initialNombre = nombre,
                                initialCarnet = carnet,
                                initialCarrera = carrera,
                                onClose = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
