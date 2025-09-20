package com.example.myapplication.ui.theme

import android.content.Context

data class User(
    val email: String,
    val password: String,
    val nombre: String = "",
    val carnet: String = "",
    val carrera: String = ""
)

object UserRepository {
    private const val FILE_NAME = "users.txt"

    fun readAll(context: Context): List<User> {
        return try {
            context.openFileInput(FILE_NAME).bufferedReader().useLines { lines ->
                lines.mapNotNull { line ->
                    val parts = line.split(",")
                    when {
                        parts.size >= 5 -> User(
                            email = parts[0],
                            password = parts[1],
                            nombre = parts[2],
                            carnet = parts[3],
                            carrera = parts[4]
                        )
                        parts.size >= 2 -> User(
                            email = parts[0],
                            password = parts[1]
                        )
                        else -> null
                    }
                }.toList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun add(context: Context, user: User) {
        // avoid duplicates by email
        val users = readAll(context)
        if (users.any { it.email.equals(user.email, ignoreCase = true) }) return
        context.openFileOutput(FILE_NAME, Context.MODE_APPEND).use {
            it.write("${user.email},${user.password},${user.nombre},${user.carnet},${user.carrera}\n".toByteArray())
        }
    }

    fun update(context: Context, originalEmail: String, updated: User) {
        val users = readAll(context)
        val newUsers = users.map { if (it.email == originalEmail) updated else it }
        writeAll(context, newUsers)
    }

    fun delete(context: Context, email: String) {
        val users = readAll(context)
        val newUsers = users.filterNot { it.email == email }
        writeAll(context, newUsers)
    }

    private fun writeAll(context: Context, users: List<User>) {
        context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE).use { out ->
            users.forEach { user ->
                out.write("${user.email},${user.password},${user.nombre},${user.carnet},${user.carrera}\n".toByteArray())
            }
        }
    }
}
