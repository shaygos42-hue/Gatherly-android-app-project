package com.example.gatherly

import GoogleAuth
import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.example.gatherly.ui.theme.GatherlyTheme
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException

class MainActivity : ComponentActivity() {
    private lateinit var googleAuth: GoogleAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        googleAuth = GoogleAuth(this)
        setContent {
            GatherlyTheme {
                var showLoginForm by remember { mutableStateOf(false) }
                var showRegistrationForm by remember { mutableStateOf(false) }

                if (!showLoginForm && !showRegistrationForm) {
                    Opening(
                        onRegisterClicked = { showRegistrationForm = true },
                        onSignInClicked = { showLoginForm = true }
                    )
                }
                else if (showLoginForm) {
                    LoginEntry { initiateGoogleSignIn() }
                }
                else if(showRegistrationForm)
                {
                    PassingRequest{ initiateGoogleSignIn() }
                }
            }
        }


    }

    private fun initiateGoogleSignIn() {
        val signInIntent = googleAuth.getSignInIntent()
        googleSignInLauncher.launch(signInIntent)
    }

    private val googleSignInLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            try {
                val account = googleAuth.handleSignInResult(GoogleSignIn.getSignedInAccountFromIntent(result.data))
                if (account != null) {
                    Toast.makeText(this, "Signed in as ${account.email}", Toast.LENGTH_SHORT).show()
                }
            } catch (apiException: ApiException) {
                Toast.makeText(this, "Sign in failed: ${apiException.statusCode}", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Sign-In Cancelled", Toast.LENGTH_SHORT).show()
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)///calling for home screen
@Composable
fun PassingRequest(onSignInRequested: () -> Unit) {
    FormEntry(onSignInRequested)
}


//class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState) setContent { EventMenuBar() } } }
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormEntry(onGoogleSignInRequested: () -> Unit) {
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
                        storeSignInDetails(userData)  // Store user data on successful sign-in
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
            }
        }
    }
}


fun storeSignInDetails(userData: UserData) {
    // Hash the password for logging (simple example, replace with actual hashing in production)
    val hashedPassword = userData.password.hashCode().toString()
    println("Storing user details: Email = ${userData.email}, Password = ${userData.password}")
    // Log the information safely
    Log.d("SignInData", "User data stored with email: ${userData.email} and hashed password: $hashedPassword")

    // Replace the above with actual storage logic, such as saving to encrypted SharedPreferences or a database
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