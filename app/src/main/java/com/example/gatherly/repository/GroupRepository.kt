package com.example.gatherly.repository

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.example.gatherly.dao.GroupDAO
import com.example.gatherly.database.AppDatabase
import com.example.gatherly.entities.Group
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class GroupRepository (application: Application) {
    private var groupDao: GroupDAO = AppDatabase.getDatabase(application).groupDAO()
    val allGroups: Flow<List<Group>> = groupDao.getAllGroups()
    val group = MutableLiveData<List<Group>>()

    fun getGroupById(groupId: Int): Flow<Group> {
        return groupDao.getGroupById(groupId)
    }

    fun getUserGroups(userId: Int): List<Group> {
        return groupDao.getUserGroups(userId)
    }

    fun getUsersInGroup(groupId: Int): List<String> {
        return groupDao.getUsersInGroup(groupId)
    }

    suspend fun insert(group: Group): Long {
        return groupDao.insertGroup(group)
    }

    suspend fun delete(group: Group) {
        groupDao.deleteGroup(group)
    }

    suspend fun update(group: Group) {
        groupDao.updateGroup(group)
    }

    suspend fun deleteAllGroups() {
        groupDao.deleteAllGroups()
    }
}