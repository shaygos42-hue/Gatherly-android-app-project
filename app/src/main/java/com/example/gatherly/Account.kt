package com.example.gatherly

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@Composable
fun Account(navController: NavHostController, userData: UserDataGoogle?) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.gatherly),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(100.dp)
                    .padding(bottom = 16.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = "Profile Page",
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 24.sp),
                color = Color(0xFF6200EE) // Example color, adjust to your theme
            )
            Spacer(modifier = Modifier.size(30.dp))
            Text(
                text = "Here you create a form for entering the user profile",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.size(20.dp))
            userData?.let {
                ProfileDetail(label = "Email", value = it.email)
                Spacer(modifier = Modifier.size(10.dp))
                ProfileDetail(label = "Full Name", value = it.fullName)
                Spacer(modifier = Modifier.size(10.dp))
                ProfileDetail(label = "Registration Date", value = it.registrationDate)
            }
            Spacer(modifier = Modifier.size(40.dp))
            Button(
                onClick = { navController.navigate(Routes.InitialEntry.route) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE)),
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(text = "Sign Out", color = Color.White)
            }
        }
    }
}

@Composable
fun ProfileDetail(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, style = MaterialTheme.typography.labelLarge, color = Color.Gray)
        Text(text = value, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAccount() {
    val navController = rememberNavController()
    Account(navController, UserDataGoogle("example@gmail.com", "John Doe", "2024-05-15"))
}
