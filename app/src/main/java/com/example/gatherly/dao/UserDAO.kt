package com.example.gatherly.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.gatherly.dto.UserWithInviteStatus
import com.example.gatherly.entities.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDAO {
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    @Query("""
        SELECT u.*,
            (CASE
                WHEN i.status = 1 AND i.groupId = :groupId THEN 1
                ELSE 0
            END) AS hasAcceptedInvite
        FROM users u
        LEFT JOIN invites i ON u.userId = i.userId AND i.groupId = :groupId
    """)
    fun getUsersByGroupId(groupId: Int): List<UserWithInviteStatus>

    @Insert
    suspend fun insertUser(user: User)

    @Update
    suspend fun updateUser(user: User)

    @Delete
    suspend fun deleteUser(user: User)

    @Query("DELETE FROM users")
    suspend fun deleteAllUsers()
}