package com.example.gatherly.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.gatherly.entities.Invite
import kotlinx.coroutines.flow.Flow

@Dao
interface InviteDAO {
    @Query("SELECT * FROM invites")
    fun getAllInvites(): Flow<List<Invite>>

    @Insert
    suspend fun insertInvite(invite: Invite)

    @Update
    suspend fun updateInvite(invite: Invite)

    @Delete
    suspend fun deleteInvite(invite: Invite)

    @Query("DELETE FROM invites")
    suspend fun deleteAllInvites()
}