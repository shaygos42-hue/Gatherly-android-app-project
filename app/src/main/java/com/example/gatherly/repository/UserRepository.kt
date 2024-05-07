package com.example.gatherly.repository

import android.app.Application
import com.example.gatherly.dao.UserDAO
import com.example.gatherly.database.AppDatabase
import com.example.gatherly.dto.UserWithInviteStatus
import com.example.gatherly.entities.User
import kotlinx.coroutines.flow.Flow

class UserRepository (application: Application) {
    private var userDao: UserDAO = AppDatabase.getDatabase(application).userDAO()
    val allUsers: Flow<List<User>> = userDao.getAllUsers()

    fun getUsersByGroupId(groupId: Int): List<UserWithInviteStatus> {
        return userDao.getUsersByGroupId(groupId)
    }

    suspend fun insert(user: User) {
        userDao.insertUser(user)
    }

    suspend fun delete(user: User) {
        userDao.deleteUser(user)
    }

    suspend fun update(user: User) {
        userDao.updateUser(user)
    }

    suspend fun deleteAllUsers() {
        userDao.deleteAllUsers()
    }
}