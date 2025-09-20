package com.example.myapplication.ui.theme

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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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

@Preview
@Composable
fun LoginScreen(
    innerPadding: PaddingValues = PaddingValues(),
    onLogin: () -> Unit = {}
) {
    var stateEmail by remember { mutableStateOf("") }
    var statePassword by remember { mutableStateOf("") }

    var stateMessage by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .padding(5.dp)
            .fillMaxSize()
            .background(color = Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Filled.Person,
            contentDescription = "Icono de usuario",
            modifier = Modifier.size(150.dp)
        )

        Text(
            text = stringResource(R.string.inisiotect),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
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
            label = { Text(stringResource(R.string.fields_email)) }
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
        Button(
            onClick = {
                val users = UserRepository.readAll(context)
                val ok = users.any { it.email.equals(stateEmail, ignoreCase = true) && it.password == statePassword }
                if (ok) {
                    stateMessage = ""
                    onLogin()
                } else {
                    stateMessage = "Usuario o contraseña incorrecta"
                }
            }
        ) {
            Text(stringResource(R.string.login_screen_login_button))
        }
        Text(
            text = stateMessage
        )
    }
}