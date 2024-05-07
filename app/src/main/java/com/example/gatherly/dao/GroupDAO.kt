package com.example.gatherly.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.gatherly.entities.Group
import kotlinx.coroutines.flow.Flow

@Dao
interface GroupDAO {

    @Query("SELECT * FROM groups")
    fun getAllGroups(): Flow<List<Group>>

    @Query("SELECT * FROM groups WHERE groupId = :groupId")
    fun getGroupById(groupId: Int): Flow<Group>

    @Insert
    suspend fun insertGroup(group: Group): Long

    @Update
    suspend fun updateGroup(group: Group)

    @Delete
    suspend fun deleteGroup(group: Group)

    @Query("DELETE FROM groups")
    suspend fun deleteAllGroups()

    @Query("SELECT * FROM groups WHERE groupId IN (SELECT groupId FROM invites WHERE userId = :userId AND status = 1)")
    fun getUserGroups(userId: Int): List<Group> //gets all user's groups

    @Query("""
        SELECT u.firstName
        FROM users AS u
        INNER JOIN invites AS i ON u.userId = i.userId
        WHERE i.groupId = :groupId AND i.status = 1
    """)
    fun getUsersInGroup(groupId: Int): List<String> //gets members of a group
}