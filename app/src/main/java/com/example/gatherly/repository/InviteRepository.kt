package com.example.gatherly.repository

import android.app.Application
import com.example.gatherly.dao.InviteDAO
import com.example.gatherly.database.AppDatabase
import com.example.gatherly.dto.InviteWithGroup
import com.example.gatherly.entities.Invite
import kotlinx.coroutines.flow.Flow

class InviteRepository (application: Application) {
    private var inviteDao: InviteDAO = AppDatabase.getDatabase(application).inviteDAO()
    val allInvites: Flow<List<Invite>> = inviteDao.getAllInvites()

    fun getInvitesByUserId(userId: Int): List<InviteWithGroup> {
        return inviteDao.getInvitesByUserId(userId)
    }

    suspend fun insert(invite: Invite) {
        inviteDao.insertInvite(invite)
    }

    suspend fun delete(invite: Invite) {
        inviteDao.deleteInvite(invite)
    }

    suspend fun update(invite: Invite) {
        inviteDao.updateInvite(invite)
    }

    suspend fun deleteAllInvites() {
        inviteDao.deleteAllInvites()
    }
}