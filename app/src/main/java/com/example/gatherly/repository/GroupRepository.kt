package com.example.gatherly.repository

import android.app.Application
import com.example.gatherly.dao.GroupDAO
import com.example.gatherly.database.AppDatabase
import com.example.gatherly.entities.Group
import kotlinx.coroutines.flow.Flow

class GroupRepository (application: Application) {
    private var groupDao: GroupDAO = AppDatabase.getDatabase(application).groupDAO()
    val allGroups: Flow<List<Group>> = groupDao.getAllGroups()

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