package com.example.gatherly.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Date

@Entity(
    tableName = "poll_answers",
    foreignKeys = [
        ForeignKey(
            entity = Poll::class,
            parentColumns = arrayOf("pollId"),
            childColumns = arrayOf("pollId"),
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = User::class,
            parentColumns = arrayOf("userId"),
            childColumns = arrayOf("userId"),
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["pollId", "userId"])]
)
data class PollAnswer(
    @PrimaryKey(autoGenerate = true)
    val pAId: Int = 0,
    val dateTime: String,
    val pollId: Int,
    val userId: Int
)
