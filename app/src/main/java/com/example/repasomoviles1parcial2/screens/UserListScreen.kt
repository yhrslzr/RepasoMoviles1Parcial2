package com.example.repasomoviles1parcial2.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.repasomoviles1parcial2.screens.viewmodel.UserListViewModel
import com.example.repasomoviles1parcial2.ui.components.UserItem

@Composable
fun UserListScreen(
    viewModel: UserListViewModel = viewModel(),
    onUserClick: (Int, String, Int) -> Unit = { _, _, _ -> }
) {
    val users = viewModel.users

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = {
            viewModel.addUser("Usuario ${users.size + 1}", 20 + users.size)
        }) {
            Text("Agregar Usuario")
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {
            items(users) { user ->
                UserItem(user) {
                    onUserClick(user.id, user.name, user.age)
                }
            }
        }
    }
}