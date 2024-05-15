package com.example.gatherly

import android.app.Activity
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.layout.BoxScopeInstance.align
//import androidx.compose.foundation.layout.ColumnScopeInstance.align
//import androidx.compose.foundation.layout.FlowColumnScopeInstance.align
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gatherly.ui.theme.GatherlyTheme
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException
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
    private lateinit var googleSignInHelper: GoogleSignInHelper

    private val mainViewModel: MainViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()
    private val groupViewModel: GroupViewModel by viewModels()
    private val inviteViewModel: InviteViewModel by viewModels()
    private val eventViewModel: EventViewModel by viewModels()

    @RequiresApi(Build.VERSION_CODES.O)

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        googleSignInHelper = GoogleSignInHelper(this)

        setContent {
            val navController = rememberNavController()
            val showLoginForm by mainViewModel.showLoginForm.collectAsState()
            val showRegistrationForm by mainViewModel.showRegistrationForm.collectAsState()
            val isSignedIn by mainViewModel.isSignedIn.collectAsState()
            val userData by mainViewModel.userData.collectAsState()

            GatherlyTheme {
                Navigation(
                    navController = navController,
                    showLoginForm = showLoginForm,
                    showRegistrationForm = showRegistrationForm,
                    isSignedIn = isSignedIn,
                    userData = userData,
                    onRegisterClicked = { mainViewModel.onRegisterClicked() },
                    onSignInClicked = { mainViewModel.onSignInClicked() },
                    onGoogleSignInRequested = { initiateGoogleSignIn() },
                    onSignOutClicked = { initiateGoogleSignOut { mainViewModel.onSignOut() } }
                )
            }
        }
    }

    private fun initiateGoogleSignIn() {
        val signInIntent = googleSignInHelper.getSignInIntent()
        googleSignInLauncher.launch(signInIntent)
    }

    private fun initiateGoogleSignOut(onSignOutComplete: () -> Unit) {
        googleSignInHelper.signOut(onSignOutComplete)
    }

    private val googleSignInLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val user = googleSignInHelper.handleSignInResult(result.data)
            if (user != null) {
                Toast.makeText(this, "Signed in as ${user.email}", Toast.LENGTH_SHORT).show()
                mainViewModel.onSignInSuccess(user) // Update the ViewModel state
            }
        } else {
            Toast.makeText(this, "Sign-In Cancelled", Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
fun Navigation(
    navController: NavHostController,
    showLoginForm: Boolean,
    showRegistrationForm: Boolean,
    isSignedIn: Boolean,
    userData: UserDataGoogle?,
    onRegisterClicked: () -> Unit,
    onSignInClicked: () -> Unit,
    onGoogleSignInRequested: () -> Unit,
    onSignOutClicked: () -> Unit
) {
    NavHost(navController, startDestination = Routes.HomePage.route) {
        composable(Routes.HomePage.route) {
            when {
                showLoginForm -> {
                    LoginEntry(
                        navController = navController,
                        onGoogleSignInRequested = onGoogleSignInRequested,
                        onSignOutClicked = onSignOutClicked
                    )
                }
                showRegistrationForm -> {
                    FormEntry(
                        onGoogleSignInRequested = onGoogleSignInRequested,
                        onNavigateToLogin = onSignInClicked,
                        onSignOutClicked = onSignOutClicked
                    )
                }
                else -> {
                    Opening(
                        onRegisterClicked = onRegisterClicked,
                        onSignInClicked = onSignInClicked
                    )
                }
            }
        }
        composable(Routes.Account.route) {
            Account(navController, userData)
        }
        composable(Routes.YourGroupsPage.route) {
            YourGroupsPage(navController)
        }
        composable(Routes.InitialEntry.route)
        {
            Opening(
                onRegisterClicked = { navController.navigate(Routes.HomePage.route) },
                onSignInClicked = { navController.navigate(Routes.HomePage.route) }
            )
        }
    }
}


@Composable
fun SignOutButton(onSignOutClicked: () -> Unit) {
    Button(
        onClick = onSignOutClicked,
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onTertiaryContainer),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Unlink Google account", style = MaterialTheme.typography.labelLarge.copy(color = MaterialTheme.colorScheme.onPrimary))
    }
}



//class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState) setContent { EventMenuBar() } } }
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormEntry(onGoogleSignInRequested: () -> Unit, onNavigateToLogin: () -> Unit, onSignOutClicked: () -> Unit) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var registerInSuccess by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())



    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),

        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                    )
                ,
                title = {
                    Text(
                        "HOME",
                        style = MaterialTheme.typography.headlineMedium.copy(color = MaterialTheme.colorScheme.tertiary)

                    )
                },

                actions = {

                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onGoogleSignInRequested,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onTertiaryContainer)
            ) {
                Text("Click to link Google account", style = MaterialTheme.typography.labelLarge.copy(color = MaterialTheme.colorScheme.onPrimary))
                Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                Icon(
                    painter = painterResource(id = R.drawable.google),
                    contentDescription = "Google Icon"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { input ->
                    email = input
                    emailError = getEmailValidationError(input)
                },
                label = { Text("Enter your gmail address") },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                isError = emailError != null
            )
            emailError?.let { error -> Text(error, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(start = 16.dp)) }

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { input ->
                    password = input
                    passwordError = getPasswordValidationError(input)
                },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                visualTransformation = PasswordVisualTransformation(),
                isError = passwordError != null
            )
            passwordError?.let { error -> Text(error, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(start = 16.dp)) }

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    emailError = getEmailValidationError(email)
                    passwordError = getPasswordValidationError(password)
                    if (emailError == null && passwordError == null) {
                        val userData = UserData(email = email, password = password)
                        storeSignInDetails(context, userData)  // Store user data on successful sign-in
                        registerInSuccess = true
                    }

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(CircleShape),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onTertiaryContainer)
            ) {
                Text("Register", style = MaterialTheme.typography.labelLarge.copy(color = MaterialTheme.colorScheme.onPrimary))
            }

            if (registerInSuccess) {
                Text("Registration successful!", color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 16.dp))
                Button(
                    onClick = onNavigateToLogin,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(CircleShape),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onTertiaryContainer)
                ) {

                    Text("Continue to sign in", style = MaterialTheme.typography.labelLarge.copy(color = MaterialTheme.colorScheme.onPrimary))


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
            SignOutButton(onSignOutClicked = onSignOutClicked)



        }
    }
}


fun storeSignInDetails(context: Context, userData: UserData) {
    val userPreferences = UserPreferences(context)
    userPreferences.saveUser(userData)
    Log.d("SignInData", "User data stored with email: ${userData.email}")
}

fun getEmailValidationError(email: String): String? {
    if (!email.contains("@")) return "Email must contain '@'"
    if (!email.endsWith("@gmail.com")) return "Email must end with @gmail.com"
    return null
}

fun getPasswordValidationError(password: String): String? {
    if (password.length < 8) return "Password must be at least 8 characters"
    if (!password.any { it.isUpperCase() }) return "Password must contain at least one uppercase letter"
    if (!password.any { it.isDigit() }) return "Password must contain at least one digit"
    return null
}




@OptIn(ExperimentalMaterial3Api::class)////home page
@Composable
fun EventContent(innerPadding: PaddingValues) {
    var eventTitle by remember { mutableStateOf("") }
    var eventDescription by remember { mutableStateOf("") }
    var eventLocation by remember { mutableStateOf("") }
    val activityType = listOf("On-campus", "Social/Fun", "Study", "Exercise")
    var isExpanded by remember { mutableStateOf(false) }
    var selectedActivity by remember { mutableStateOf(activityType[0]) }
    var pollTitle by remember { mutableStateOf("") }
    var isTitleEnabled by remember { mutableStateOf(false) }
    var timeSlotList by remember { mutableStateOf(listOf("")) }
    isTitleEnabled = timeSlotList.size > 1
    var eventDate by remember { mutableStateOf("") }
    val datePickerState = rememberDatePickerState()
    var showDatePicker by remember { mutableStateOf(false) }

    Spacer(modifier = Modifier.height(20.dp))
    //FormEntry()

}

/*@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        HomeMenuBar()
    }
}*/


