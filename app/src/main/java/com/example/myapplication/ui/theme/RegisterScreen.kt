package com.example.myapplication.ui.theme

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.ui.theme.UserRepository
import com.example.myapplication.ui.theme.User

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun RegisterScreen(onBack: () -> Unit = {}) {

    var stateNombre by remember { mutableStateOf("") }
    var stateCarnet by remember { mutableStateOf("") }
    var stateCarrera by remember { mutableStateOf("") }
    var stateEmail by remember { mutableStateOf("") }
    var statePassword by remember { mutableStateOf("") }
    var stateConfirmPassword by remember { mutableStateOf("") }
    var stateMessage by remember { mutableStateOf("") }

    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "icon register"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 32.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                imageVector = Icons.Default.Person,
                contentDescription = "icon login",
                modifier = Modifier.size(100.dp)
            )
            Text(
                text = stringResource(R.string.register_screen_text),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(
                modifier = Modifier.height(20.dp)
            )
            OutlinedTextField(
                value = stateNombre,
                onValueChange = { stateNombre = it },
                label = { Text("Nombre") }
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = stateCarnet,
                onValueChange = { stateCarnet = it },
                label = { Text("Carnet") }
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = stateCarrera,
                onValueChange = { stateCarrera = it },
                label = { Text("Carrera") }
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = stateEmail,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Email,
                        contentDescription = "email icon"
                    )
                },
                onValueChange = { stateEmail = it },
                label = { Text(stringResource(R.string.fields_email)) },
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = statePassword,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = "password icon"
                    )
                },
                onValueChange = { statePassword = it },
                label = { Text(stringResource(R.string.fields_password)) }
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = stateConfirmPassword,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = "confirm password icon"
                    )
                },
                onValueChange = { stateConfirmPassword = it },
                label = { Text(stringResource(R.string.fields_confirm_password)) }
            )
            Button(
                onClick = {
                    if (statePassword == stateConfirmPassword && stateEmail.isNotEmpty()) {
                        try {
                            UserRepository.add(
                                context,
                                User(
                                    email = stateEmail,
                                    password = statePassword,
                                    nombre = stateNombre,
                                    carnet = stateCarnet,
                                    carrera = stateCarrera
                                )
                            )
                            stateMessage = "Registro guardado correctamente"
                        } catch (e: Exception) {
                            stateMessage = "Error al guardar: ${e.message}"
                        }
                    } else {
                        stateMessage = "Las contraseñas no coinciden o el email está vacío"
                    }
                },
            ) {
                Text(stringResource(R.string.register_screen_register_button))
            }
            Spacer(modifier = Modifier.height(10.dp))

            Text(text = stateMessage, color = Color.Red)
        }

    }

}