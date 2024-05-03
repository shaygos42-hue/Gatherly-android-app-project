package com.example.gatherly.entities
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.gatherly.entities.Group
import com.example.gatherly.entities.User

@Entity(tableName = "invites",
    foreignKeys = [ForeignKey(entity = User::class,
        parentColumns = arrayOf("userId"),
        childColumns = arrayOf("userId"),
        onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = Group::class,
            parentColumns = arrayOf("groupId"),
            childColumns = arrayOf("groupId"),
            onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["userId", "groupId"])]
)
data class Invite (
    @PrimaryKey(autoGenerate = true)
    val inviteId: Int,
    val userId: Int,
    val groupId: Int,
    val status: Boolean
)
