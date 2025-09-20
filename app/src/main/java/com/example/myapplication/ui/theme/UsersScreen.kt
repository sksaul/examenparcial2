package com.example.myapplication.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.Add
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun UsersScreen(
    onBack: () -> Unit = {},
    onAdd: () -> Unit = {},
    onEdit: (email: String, password: String, nombre: String, carnet: String, carrera: String) -> Unit = { _, _, _, _, _ -> }
) {
    val context = LocalContext.current
    val users = remember { mutableStateListOf<User>() }
    val lifecycleOwner = LocalLifecycleOwner.current

    fun reload() {
        users.clear()
        users.addAll(UserRepository.readAll(context))
    }

    LaunchedEffect(Unit) { reload() }
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                reload()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Estudiantes") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onAdd) {
                        Icon(imageVector = Icons.Filled.Add, contentDescription = "Agregar estudiante")
                    }
                }
            )
        }
    ) { innerPadding ->
        UsersList(
            users = users,
            innerPadding = innerPadding,
            onDelete = { email ->
                UserRepository.delete(context, email)
                users.removeAll { it.email == email }
            },
            onEdit = onEdit
        )
    }
}

@Composable
private fun UsersList(
    users: List<User>,
    innerPadding: PaddingValues,
    onDelete: (email: String) -> Unit,
    onEdit: (email: String, password: String, nombre: String, carnet: String, carrera: String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(users) { user ->
            ListItem(
                headlineContent = { Text(text = if (user.nombre.isNotBlank()) user.nombre else user.email) },
                supportingContent = {
                    Text(text = "Email: ${user.email}\nCarnet: ${user.carnet}\nCarrera: ${user.carrera}")
                },
                trailingContent = {
                    Row {
                        TextButton(onClick = { onEdit(user.email, user.password, user.nombre, user.carnet, user.carrera) }) {
                            Text(text = "Editar")
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        IconButton(onClick = { onDelete(user.email) }) {
                            Icon(imageVector = Icons.Filled.Delete, contentDescription = "Eliminar")
                        }
                    }
                }
            )
        }
    }
}
