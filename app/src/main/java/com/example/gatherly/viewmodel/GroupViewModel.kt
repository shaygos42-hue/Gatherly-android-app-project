package com.example.gatherly.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.gatherly.entities.Group
import com.example.gatherly.entities.Invite
import com.example.gatherly.entities.User
import com.example.gatherly.repository.GroupRepository
import com.example.gatherly.repository.InviteRepository
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class GroupViewModel(application: Application): AndroidViewModel(application) {
    private val groupRepository: GroupRepository
    private val inviteRepository: InviteRepository
    init {
        groupRepository = GroupRepository(application)
        inviteRepository = InviteRepository(application)
    }
    val allGroups: LiveData<List<Group>> = groupRepository.allGroups.asLiveData()
    private val _userGroups = MutableLiveData<List<Group>>()
    val userGroups: LiveData<List<Group>> = _userGroups
    private val _group = MutableLiveData<Group?>()
    val group: LiveData<Group?> = _group

    fun getUserGroups(userId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val groups = groupRepository.getUserGroups(userId)
            _userGroups.postValue(groups)
        }
    }
    fun getUsersInGroup(groupId: Int): LiveData<List<String>> {
        val usersLiveData = MutableLiveData<List<String>>()
        viewModelScope.launch(Dispatchers.IO) {
            val users = groupRepository.getUsersInGroup(groupId)
            usersLiveData.postValue(users)
        }
        return usersLiveData
    }

    fun getGroupById(groupId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val group = groupRepository.getGroupById(groupId).firstOrNull()
            _group.postValue(group)
        }
    }

    fun insertGroup(group: Group, users: List<User>) = viewModelScope.launch(Dispatchers.IO) {
        val groupIdLong = groupRepository.insert(group)
        val groupId = groupIdLong.toInt()
        users.forEach { user ->
            val invite = Invite(0, user.userId, groupId, false)
            inviteRepository.insert(invite)
        }
    }
    fun updateGroup(group: Group) = viewModelScope.launch(Dispatchers.IO) {
        groupRepository.update(group)
    }
    fun deleteGroup(group: Group) = viewModelScope.launch(Dispatchers.IO) {
        groupRepository.delete(group)
    }

    fun deleteAllGroups() {
        viewModelScope.launch(Dispatchers.IO) {
            groupRepository.deleteAllGroups()
        }
    }
}