package com.example.gatherly

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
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

class MainActivity : ComponentActivity() {
    private lateinit var googleSignInHelper: GoogleSignInHelper

    private val mainViewModel: MainViewModel by viewModels()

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


