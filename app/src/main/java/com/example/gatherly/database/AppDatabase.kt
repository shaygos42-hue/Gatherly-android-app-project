package com.example.gatherly.database


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.gatherly.dao.UserDAO
import com.example.gatherly.dao.GroupDAO
import com.example.gatherly.dao.InviteDAO
import com.example.gatherly.dao.EventDAO
import com.example.gatherly.entities.BlockedDate
import com.example.gatherly.entities.Calendar
import com.example.gatherly.entities.Event
import com.example.gatherly.entities.EventCalendar
import com.example.gatherly.entities.User
import com.example.gatherly.entities.Group
import com.example.gatherly.entities.Invite
import com.example.gatherly.entities.Poll
import com.example.gatherly.entities.PollAnswer
import com.example.gatherly.utils.Converters

@Database(entities = [User::class, Group::class, Invite::class, BlockedDate::class,
                     Calendar::class, Event::class, EventCalendar::class, Poll::class,
                     PollAnswer::class],
    version = 4,
    exportSchema = false)
abstract class AppDatabase: RoomDatabase() {
    abstract fun userDAO(): UserDAO
    abstract fun groupDAO(): GroupDAO
    abstract fun inviteDAO(): InviteDAO
    abstract fun eventDAO(): EventDAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}