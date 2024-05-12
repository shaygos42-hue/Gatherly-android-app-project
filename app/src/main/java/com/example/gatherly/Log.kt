package com.example.gatherly

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginEntry(onGoogleSignInRequested: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var signInSuccess by remember { mutableStateOf(false) }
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
                    emailError = getEmailValidationErrorForLogin(input)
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
                    passwordError = getPasswordValidationErrorForLogin(input)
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
                    emailError = getEmailValidationErrorForLogin(email)
                    passwordError = getPasswordValidationErrorForLogin(password)
                    if (emailError == null && passwordError == null) {
                        val userData = UserData(email = email, password = password)
                        storeSignInDetailsForLogin(userData)  // Store user data on successful sign-in
                        signInSuccess = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(CircleShape),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onTertiaryContainer)
            ) {
                Text("Login", style = MaterialTheme.typography.labelLarge.copy(color = MaterialTheme.colorScheme.onPrimary))
            }

            if (signInSuccess) {
                Text("Login successful!", color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 16.dp))
            }
        }
    }
}


fun storeSignInDetailsForLogin(userData: UserData) {
    // Hash the password for logging (simple example, replace with actual hashing in production)
    val hashedPassword = userData.password.hashCode().toString()
    println("Storing user details: Email = ${userData.email}, Password = ${userData.password}")
    // Log the information safely
    Log.d("SignInData", "User data stored with email: ${userData.email} and hashed password: $hashedPassword")

    // Replace the above with actual storage logic, such as saving to encrypted SharedPreferences or a database
}

fun getEmailValidationErrorForLogin(email: String): String? {
    if (!email.contains("@")) return "Email must contain '@'"
    if (!email.endsWith("@gmail.com")) return "Email must end with @gmail.com"
    return null
}

fun getPasswordValidationErrorForLogin(password: String): String? {
    if (password.length < 8) return "Password must be at least 8 characters"
    if (!password.any { it.isUpperCase() }) return "Password must contain at least one uppercase letter"
    if (!password.any { it.isDigit() }) return "Password must contain at least one digit"
    return null
}