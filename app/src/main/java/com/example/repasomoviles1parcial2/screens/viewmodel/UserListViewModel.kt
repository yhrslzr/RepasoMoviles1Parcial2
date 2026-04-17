package com.example.repasomoviles1parcial2.screens.viewmodel

import com.example.repasomoviles1parcial2.model.User

class UserListViewModel {
    private val _users = mutableListOf<User>()
    val users: List<User> get() = _users

    init {
        _users.addAll(
            listOf(
                User(1, "María", 23),
                User(2, "Carlos", 46),
                User(3, "Sofía", 34)
            )
        )
    }

    fun addUser(name: String, age: Int) {
        val nextId = (_users.maxOfOrNull { it.id } ?: 0) + 1
        _users.add(User(nextId, name, age))
    }
}