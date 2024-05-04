package com.example.gatherly.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.gatherly.entities.Event
import com.example.gatherly.entities.Group
import com.example.gatherly.entities.Invite
import com.example.gatherly.entities.User
import com.example.gatherly.repository.EventRepository
import com.example.gatherly.repository.GroupRepository
import com.example.gatherly.repository.InviteRepository
import com.example.gatherly.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EventViewModel(application: Application): AndroidViewModel(application) {
    private val eventRepository: EventRepository
    init {
        eventRepository = EventRepository(application)
    }

    val allEvents: LiveData<List<Event>> = eventRepository.allEvents.asLiveData()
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
