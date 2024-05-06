package com.example.gatherly

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.gatherly.entities.Event
import com.example.gatherly.entities.User
import com.example.gatherly.ui.theme.GatherlyTheme
import com.example.gatherly.view.CreateGroup
//import com.example.gatherly.view.DisplayEvents
import com.example.gatherly.viewmodel.EventViewModel
import com.example.gatherly.viewmodel.InviteViewModel
import com.example.gatherly.viewmodel.GroupViewModel
import com.example.gatherly.viewmodel.UserViewModel
import java.util.Date

class MainActivity : ComponentActivity() {
    private val userViewModel: UserViewModel by viewModels()
    private val groupViewModel: GroupViewModel by viewModels()
    private val inviteViewModel: InviteViewModel by viewModels()
    private val eventViewModel: EventViewModel by viewModels()

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContent {
            GatherlyTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    val users = listOf(
                        User(firstName = "John", lastName = "Doe", dateOfBirth = "1990-01-01", emailAddress = "john.doe@example.com"),
                        User(firstName = "Jane", lastName = "Smith", dateOfBirth = "1985-05-15", emailAddress = "jane.smith@example.com"),
                        User(firstName = "Michael", lastName = "Johnson", dateOfBirth = "1982-09-20", emailAddress = "michael.johnson@example.com"),
                        User(firstName = "Emily", lastName = "Brown", dateOfBirth = "1993-11-30", emailAddress = "emily.brown@example.com"),
                        User(firstName = "David", lastName = "Jones", dateOfBirth = "1978-03-10", emailAddress = "david.jones@example.com"),
                        User(firstName = "Emma", lastName = "Garcia", dateOfBirth = "1998-07-25", emailAddress = "emma.garcia@example.com"),
                        User(firstName = "Daniel", lastName = "Martinez", dateOfBirth = "1989-02-14", emailAddress = "daniel.martinez@example.com"),
                        User(firstName = "Olivia", lastName = "Miller", dateOfBirth = "1995-08-18", emailAddress = "olivia.miller@example.com"),
                        User(firstName = "James", lastName = "Davis", dateOfBirth = "1980-12-05", emailAddress = "james.davis@example.com"),
                        User(firstName = "Sophia", lastName = "Taylor", dateOfBirth = "1987-06-22", emailAddress = "sophia.taylor@example.com")
                    )
//                    userViewModel.deleteAllUsers()
//                    groupViewModel.deleteAllGroups()
//                    inviteViewModel.deleteAllInvites()
                    users.forEach { userViewModel.insertUser(it) }
//                    Navigation()
                    val userId = users.firstOrNull()?.userId ?: 1
                    BottomNavigationBar(eventViewModel, userViewModel, groupViewModel, userId = 1 )
//                    MemberListComponent(userViewModel,groupViewModel,"Create Group", false)
                }
            }
        }
    }
}