package com.example.gatherly.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "events",
    foreignKeys = [ForeignKey(entity = Group::class,
        parentColumns = arrayOf("groupId"),
        childColumns = arrayOf("groupId"),
        onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["groupId"])])
data class Event(
    @PrimaryKey(autoGenerate = true)
    val eventId: Int,
    val groupId: Int,
    val title: String,
    val description: String,
    val location: String,
    val date: String,
    val activityType: String,
    val time: String,
)
