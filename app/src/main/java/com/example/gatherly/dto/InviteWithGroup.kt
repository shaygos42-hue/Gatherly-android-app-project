package com.example.gatherly.dto

import androidx.room.Embedded
import com.example.gatherly.entities.Group
import com.example.gatherly.entities.Invite

data class InviteWithGroup(
    @Embedded val group: Group,
    @Embedded(prefix = "invite_") val invite: Invite
)
