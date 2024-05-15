package com.example.gatherly.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.gatherly.entities.Event
import com.example.gatherly.repository.EventRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EventViewModel(application: Application): AndroidViewModel(application) {
    private val eventRepository: EventRepository
    init {
        eventRepository = EventRepository(application)
    }

    val allEvents: LiveData<List<Event>> = eventRepository.allEvents.asLiveData()
    val eventsByGroupIdUserId: MutableLiveData<List<Event>> = MutableLiveData()
    fun getAllEvents(event: List<Event>) = viewModelScope.launch(Dispatchers.IO) {
        eventRepository.allEvents
    }
    fun getEventsByGroupIdUserId(groupId: Int, userId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val events = eventRepository.getEventsByGroupIdUserId(groupId, userId)
            eventsByGroupIdUserId.postValue(events)
        }
    }

    fun getGroupEventsOfUser(userId: Int): LiveData<List<Event>> {
        return eventRepository.getGroupEventsOfUser(userId).asLiveData()
    }

    fun insertEvent(event: Event) = viewModelScope.launch(Dispatchers.IO) {
        eventRepository.insert(event)
    }
    fun updateEvent(event: Event) = viewModelScope.launch(Dispatchers.IO) {
        eventRepository.update(event)
    }
    fun deleteEvent(event: Event) = viewModelScope.launch(Dispatchers.IO) {
        eventRepository.delete(event)
    }

    fun deleteAllEvents() {
        viewModelScope.launch(Dispatchers.IO) {
            eventRepository.deleteAllEvents()
        }
    }
}
