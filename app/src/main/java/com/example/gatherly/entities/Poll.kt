package com.example.gatherly.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Date

@Entity(
    tableName = "polls",
    foreignKeys = [
        ForeignKey(
            entity = Event::class,
            parentColumns = arrayOf("eventId"),
            childColumns = arrayOf("eventId"),
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Group::class,
            parentColumns = arrayOf("groupId"),
            childColumns = arrayOf("groupId"),
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["eventId", "groupId"])]
)
data class Poll(
    @PrimaryKey(autoGenerate = true)
    val pollId: Int,
    val createdDate: String,
    val title: String,
    val status: Boolean,
    val eventId: Int,
    val groupId: Int
)
