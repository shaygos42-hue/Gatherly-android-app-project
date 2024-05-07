package com.example.gatherly.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.gatherly.entities.Event
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDAO {
    @Query("SELECT * FROM events")
    fun getAllEvents(): Flow<List<Event>>

    @Query("""
        SELECT e.*
        FROM events e
        JOIN invites i ON e.groupId = i.groupId
        WHERE i.userId = :userId AND i.status = 1 AND i.groupId = :groupId
    """)
    fun getEventsByGroupIdUserId(groupId: Int, userId: Int): List<Event>

    @Query("""
        SELECT e.*
        FROM events e
        JOIN invites i ON e.groupId = i.groupId
        WHERE i.userId = :userId AND i.status = 1
    """)
    fun getGroupEventsOfUser(userId: Int): Flow<List<Event>>

    @Insert
    suspend fun insertEvent(event: Event): Long

    @Update
    suspend fun updateEvent(event: Event)

    @Delete
    suspend fun deleteEvent(event: Event)

    @Query("DELETE FROM events")
    suspend fun deleteAllEvents()
}