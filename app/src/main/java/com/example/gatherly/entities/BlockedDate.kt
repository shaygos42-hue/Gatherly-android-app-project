package com.example.gatherly.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "blocked_dates",
    foreignKeys = [ForeignKey(
        entity = Calendar::class,
        parentColumns = arrayOf("calendarId"),
        childColumns = arrayOf("calendarId"),
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["calendarId"])]
)
data class BlockedDate(
    @PrimaryKey(autoGenerate = true)
    val blockedDateId: Int = 0,
    val calendarId: Int
)
