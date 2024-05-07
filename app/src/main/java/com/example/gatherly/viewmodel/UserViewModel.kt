package com.example.gatherly.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.gatherly.dto.UserWithInviteStatus
import com.example.gatherly.entities.User
import com.example.gatherly.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class UserViewModel(application: Application): AndroidViewModel(application) {
    private val userRepository: UserRepository
    init {
        userRepository = UserRepository(application)
    }

    val allUsers: LiveData<List<User>> = userRepository.allUsers.asLiveData()
    val usersByGroupId: MutableLiveData<List<UserWithInviteStatus>> = MutableLiveData()

    fun getUsersByGroupId(groupId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val users = userRepository.getUsersByGroupId(groupId)
            usersByGroupId.postValue(users)
        }
    }
    fun insertUser(user: User) = viewModelScope.launch(Dispatchers.IO) {
        userRepository.insert(user)
    }
    fun updateUser(user: User) = viewModelScope.launch(Dispatchers.IO) {
        userRepository.update(user)
    }
    fun deleteUser(user: User) = viewModelScope.launch(Dispatchers.IO) {
        userRepository.delete(user)
    }

    fun deleteAllUsers() {
        viewModelScope.launch(Dispatchers.IO) {
            userRepository.deleteAllUsers()
        }
    }

}