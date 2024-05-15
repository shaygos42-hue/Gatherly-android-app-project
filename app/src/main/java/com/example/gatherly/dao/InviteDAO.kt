package com.example.gatherly.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.gatherly.dto.InviteWithGroup
import com.example.gatherly.entities.Invite
import kotlinx.coroutines.flow.Flow

@Dao
interface InviteDAO {
    @Query("SELECT * FROM invites")
    fun getAllInvites(): Flow<List<Invite>>
    @Query("""
        SELECT g.groupId, g.groupName, g.emoji, g.color,
               i.inviteId AS invite_inviteId, i.userId AS invite_userId, 
               i.groupId AS invite_groupId, i.status AS invite_status
        FROM groups g
        JOIN invites i ON g.groupId = i.groupId
        WHERE i.userId = :userId AND i.status = 0
    """)
    fun getInvitesByUserId(userId: Int): List<InviteWithGroup>

    @Insert
    suspend fun insertInvite(invite: Invite)

    @Update
    suspend fun updateInvite(invite: Invite)

    @Delete
    suspend fun deleteInvite(invite: Invite)

    @Query("DELETE FROM invites")
    suspend fun deleteAllInvites()
}