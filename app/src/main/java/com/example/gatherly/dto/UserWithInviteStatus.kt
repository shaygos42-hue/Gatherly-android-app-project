package com.example.gatherly.dto

import androidx.room.Embedded
import com.example.gatherly.entities.User

data class UserWithInviteStatus(
    @Embedded val user: User,
    val hasAcceptedInvite: Boolean
)
