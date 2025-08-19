package com.tanveer.jetpackcompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tanveer.jetpackcompose.data.local.entity.User
import com.tanveer.jetpackcompose.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainViewModel  @Inject constructor(  private val repository: UserRepository
) : ViewModel(){
    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users


fun fetchUsers() {
    viewModelScope.launch {
        repository.getAllUsers().collect { userList ->
            _users.value = userList
        }
    }
}


    fun insertUser(user: User) {
        viewModelScope.launch {
            repository.insertUser(user)
            fetchUsers() // Refresh the list after insert
          }
    }

}