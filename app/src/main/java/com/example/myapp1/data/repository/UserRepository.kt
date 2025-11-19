package com.example.myapp1.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.myapp1.data.model.User
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class UserRepository {

    private lateinit var sharedPreferences: SharedPreferences
    private val gson = Gson()

    fun init(context: Context) {
        sharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    }

    fun registerUser(name: String, email: String, rut: String, address: String, password: String): Boolean {
        val users = getAllUsers().toMutableList()

        // Verificar si el email ya existe
        if (users.any { it.email == email }) {
            return false
        }

        val newUser = User(
            id = users.size + 1,
            name = name,
            email = email,
            address = address,
            rut = rut,
            password = password
        )

        users.add(newUser)
        saveUsers(users)
        saveCurrentUser(newUser)
        return true
    }

    fun login(email: String, password: String): User? {
        val users = getAllUsers()
        val user = users.find { it.email == email && it.password == password }

        if (user != null) {
            saveCurrentUser(user)
        }

        return user
    }

    fun getCurrentUser(): User? {
        val userJson = sharedPreferences.getString("current_user", null)
        return if (userJson != null) {
            gson.fromJson(userJson, User::class.java)
        } else {
            null
        }
    }

    fun updateUser(user: User): Boolean {
        val users = getAllUsers().toMutableList()
        val index = users.indexOfFirst { it.id == user.id }

        if (index != -1) {
            users[index] = user
            saveUsers(users)
            saveCurrentUser(user)
            return true
        }

        return false
    }

    fun logout() {
        sharedPreferences.edit().remove("current_user").apply()
    }

    private fun getAllUsers(): List<User> {
        val usersJson = sharedPreferences.getString("users", null)
        return if (usersJson != null) {
            val type = object : TypeToken<List<User>>() {}.type
            gson.fromJson(usersJson, type)
        } else {
            emptyList()
        }
    }

    private fun saveUsers(users: List<User>) {
        val usersJson = gson.toJson(users)
        sharedPreferences.edit().putString("users", usersJson).apply()
    }

    private fun saveCurrentUser(user: User) {
        val userJson = gson.toJson(user)
        sharedPreferences.edit().putString("current_user", userJson).apply()
    }
}