package com.example.gatherly.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "groups")
data class Group(
    @PrimaryKey(autoGenerate = true)
    val groupId: Int,
    val groupName: String,
    val emoji: String,
    val color: String
)
