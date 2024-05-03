package com.example.gatherly.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "event_calendar",
    foreignKeys = [
        ForeignKey(
            entity = Event::class,
            parentColumns = arrayOf("eventId"),
            childColumns = arrayOf("eventId"),
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Calendar::class,
            parentColumns = arrayOf("calendarId"),
            childColumns = arrayOf("calendarId"),
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["eventId","calendarId"])
    ]
)
data class EventCalendar(
    @PrimaryKey(autoGenerate = true)
    val ecId: Int = 0,
    val eventId: Int,
    val calendarId: Int
)
