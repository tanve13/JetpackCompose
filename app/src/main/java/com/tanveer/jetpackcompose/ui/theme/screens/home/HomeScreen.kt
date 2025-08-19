package com.tanveer.jetpackcompose.ui.theme.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tanveer.jetpackcompose.viewmodel.MainViewModel

@Composable
fun HomeScreen(viewModel: MainViewModel) {
    val userList by viewModel.users.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchUsers()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
    ) {
        Text("Welcome!", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Text("Users stored in Room DB:")
        Spacer(modifier = Modifier.height(8.dp))

        userList.forEach { user ->
            Text("- ${user.name}")
        }
    }
}