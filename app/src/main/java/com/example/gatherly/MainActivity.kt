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

//                    val events = listOf(
//                        Event(
//                            eventId = 1,
//                            groupId = 1,
//                            title = "Annual Charity Marathon",
//                            date = "2024-06-01",
//                            time = "08:00",
//                            description = "A charity marathon to raise funds for local hospitals.",
//                            location = "City Park",
//                            activityType = "Marathon"
//                        ),
//                        Event(
//                            eventId = 2,
//                            groupId = 2,
//                            title = "Tech Expo 2024",
//                            date = "2024-06-15",
//                            time = "10:00",
//                            description = "A technology exposition showcasing the latest tech innovations.",
//                            location = "Convention Center",
//                            activityType = "Exposition"
//                        ),
//                        Event(
//                            eventId = 3,
//                            groupId = 1,
//                            title = "Community Cleanup Drive",
//                            date = "2024-07-10",
//                            time = "09:00",
//                            description = "A volunteer event to clean up the local community.",
//                            location = "Main Street",
//                            activityType = "Volunteer"
//                        ),
//                        Event(
//                            eventId = 4,
//                            groupId = 3,
//                            title = "Music Festival 2024",
//                            date = "2024-08-22",
//                            time = "14:00",
//                            description = "A summer music festival featuring top bands and artists.",
//                            location = "Open Air Amphitheater",
//                            activityType = "Festival"
//                        ),
//                        Event(
//                            eventId = 5,
//                            groupId = 2,
//                            title = "Startup Pitch Day",
//                            date = "2024-09-05",
//                            time = "09:30",
//                            description = "A day where startups pitch their innovative ideas to investors.",
//                            location = "Business Incubator Hub",
//                            activityType = "Pitch"
//                        ),
//                        Event(
//                            eventId = 6,
//                            groupId = 1,
//                            title = "Local Food Fair",
//                            date = "2024-09-25",
//                            time = "11:00",
//                            description = "A fair celebrating the best local food and cuisine.",
//                            location = "Town Square",
//                            activityType = "Fair"
//                        ),
//                        Event(
//                            eventId = 7,
//                            groupId = 4,
//                            title = "Art and Craft Exhibition",
//                            date = "2024-10-12",
//                            time = "12:00",
//                            description = "An exhibition showcasing local artists and their crafts.",
//                            location = "Gallery Hall",
//                            activityType = "Exhibition"
//                        ),
//                        Event(
//                            eventId = 8,
//                            groupId = 3,
//                            title = "Autumn Hiking Trip",
//                            date = "2024-10-18",
//                            time = "07:30",
//                            description = "A guided hiking trip through the scenic autumn forest.",
//                            location = "Mountain Base Camp",
//                            activityType = "Hiking"
//                        ),
//                        Event(
//                            eventId = 9,
//                            groupId = 4,
//                            title = "Holiday Gift Market",
//                            date = "2024-11-30",
//                            time = "10:00",
//                            description = "A market where vendors sell unique holiday gifts.",
//                            location = "Marketplace Hall",
//                            activityType = "Market"
//                        ),
//                        Event(
//                            eventId = 10,
//                            groupId = 5,
//                            title = "New Year's Eve Gala",
//                            date = "2024-12-31",
//                            time = "20:00",
//                            description = "A grand gala to celebrate New Year's Eve.",
//                            location = "Grand Ballroom",
//                            activityType = "Gala"
//                        )
//                    )
//                    userViewModel.deleteAllUsers()
//                    groupViewModel.deleteAllGroups()
//                    inviteViewModel.deleteAllInvites()

                        //users.forEach { userViewModel.insertUser(it) }

//                    Navigation()
                    val userId = users.firstOrNull()?.userId ?: 1 // TODO: Change
                    BottomNavigationBar(eventViewModel, userViewModel, groupViewModel, inviteViewModel, userId = 1 )
//                    MemberListComponent(userViewModel,groupViewModel,"Create Group", false)
                }
            }
        }
    }
}