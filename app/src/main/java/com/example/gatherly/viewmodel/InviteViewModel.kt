package com.example.gatherly.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.gatherly.dto.InviteWithGroup
import com.example.gatherly.entities.Event
import com.example.gatherly.entities.Invite
import com.example.gatherly.repository.InviteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class InviteViewModel(application: Application): AndroidViewModel(application)  {
    private val inviteRepository: InviteRepository
    init {
        inviteRepository = InviteRepository(application)
    }

    val allInvites: LiveData<List<Invite>> = inviteRepository.allInvites.asLiveData()
    val invitesByUserId: MutableLiveData<List<InviteWithGroup>> = MutableLiveData()
    fun getInvitesByUserId(userId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val invites = inviteRepository.getInvitesByUserId(userId)
            invitesByUserId.postValue(invites)
        }
    }
    fun insertInvite(invite: Invite) = viewModelScope.launch(Dispatchers.IO) {
        inviteRepository.insert(invite)
    }
    fun updateInvite(invite: Invite) = viewModelScope.launch(Dispatchers.IO) {
        inviteRepository.update(invite)
    }
    fun deleteInvite(invite: Invite) = viewModelScope.launch(Dispatchers.IO) {
        inviteRepository.delete(invite)
    }

    fun deleteAllInvites() {
        viewModelScope.launch(Dispatchers.IO) {
            inviteRepository.deleteAllInvites()
        }
    }

}