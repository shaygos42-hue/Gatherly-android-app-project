package com.example.gatherly.repository

import android.app.Application
import com.example.gatherly.dao.EventDAO
import com.example.gatherly.database.AppDatabase
import com.example.gatherly.entities.Event
import com.example.gatherly.entities.Group
import kotlinx.coroutines.flow.Flow

class EventRepository (application: Application) {
    private var eventDao: EventDAO = AppDatabase.getDatabase(application).eventDAO()
    val allEvents: Flow<List<Event>> = eventDao.getAllEvents()

    fun getEventsByGroupIdUserId(groupId: Int, userId: Int): List<Event> {
        return eventDao.getEventsByGroupIdUserId(groupId, userId)
    }

    fun getGroupEventsOfUser(userId: Int): Flow<List<Event>> {
        return eventDao.getGroupEventsOfUser(userId)
    }

    suspend fun insert(event: Event): Long {
        return eventDao.insertEvent(event)
    }

    suspend fun delete(event: Event) {
        eventDao.deleteEvent(event)
    }

    suspend fun update(event: Event) {
        eventDao.updateEvent(event)
    }

    suspend fun deleteAllEvents() {
        eventDao.deleteAllEvents()
    }
}