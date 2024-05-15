package com.example.gatherly

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import com.example.gatherly.view.EventPieChart
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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

// @Composable
// fun Account(navController: NavHostController, userData: UserDataGoogle?) {
//     Box(
//         modifier = Modifier
//             .fillMaxSize()
//             .background(Color.White)
//             .padding(16.dp),
//         contentAlignment = Alignment.Center
//     ) {
//         Column(
//             horizontalAlignment = Alignment.CenterHorizontally,
//             verticalArrangement = Arrangement.Center
//         ) {
//             Image(
//                 painter = painterResource(id = R.drawable.gatherly),
//                 contentDescription = "Logo",
//                 modifier = Modifier
//                     .size(100.dp)
//                     .padding(bottom = 16.dp),
//                 contentScale = ContentScale.Crop
//             )
//             Text(
//                 text = "Profile Page",
//                 style = MaterialTheme.typography.headlineMedium.copy(fontSize = 24.sp),
//                 color = Color(0xFF6200EE) // Example color, adjust to your theme
//             )
//             Spacer(modifier = Modifier.size(30.dp))
//             Text(
//                 text = "Here you create a form for entering the user profile",
//                 style = MaterialTheme.typography.bodyLarge,
//                 color = Color.Gray
//             )
//             Spacer(modifier = Modifier.size(20.dp))
//             userData?.let {
//                 ProfileDetail(label = "Email", value = it.email)
//                 Spacer(modifier = Modifier.size(10.dp))
//                 ProfileDetail(label = "Full Name", value = it.fullName)
//                 Spacer(modifier = Modifier.size(10.dp))
//                 ProfileDetail(label = "Registration Date", value = it.registrationDate)
//             }
//             Spacer(modifier = Modifier.size(40.dp))
//             Button(
//                 onClick = { navController.navigate(Routes.InitialEntry.route) },
//                 colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE)),
//                 shape = CircleShape,
//                 modifier = Modifier
//                     .fillMaxWidth()
//                     .padding(horizontal = 16.dp)
//             ) {
//                 Text(text = "Sign Out", color = Color.White)

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.example.gatherly.entities.Event

@Composable
fun Account(navController: NavHostController) {
    var showPieChart by remember { mutableStateOf(true) } // State variable for showing pie chart
    var name by remember { mutableStateOf("") }

    // TODO remove placeholder dummy values
    // TODO update page navigations

    val dummyEvents = listOf(
        Event(
            eventId = 1,
            groupId = 1,
            title = "Annual Charity Marathon",
            date = "2024-06-01",
            time = "08:00",
            description = "A charity marathon to raise funds for local hospitals.",
            location = "City Park",
            activityType = "Marathon"
        ),
        Event(
            eventId = 2,
            groupId = 2,
            title = "Tech Expo 2024",
            date = "2024-06-15",
            time = "10:00",
            description = "A technology exposition showcasing the latest tech innovations.",
            location = "Convention Center",
            activityType = "Exposition"
        )
    )
    val dummyUsername = "Jane Doe"
    val dummyEmail = "janedo@jd.com"


    AccountTopBar(content = { innerPadding ->
        Box(modifier = Modifier.padding(top = 5.dp)) {
            if (showPieChart) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(innerPadding)
                        .padding(horizontal = 5.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Username & Email
                    Text(
                        text = dummyUsername,
                        fontSize = MaterialTheme.typography.headlineMedium.fontSize, // Larger font
                        color = Color(0xff00538C)
                    )
                    Text(
                        text = dummyEmail,
                        fontSize = MaterialTheme.typography.bodyLarge.fontSize, // Smaller font
                        color = Color(0xff00538C)
                    )

                    Spacer(modifier = Modifier.size(16.dp))

                    // Reporting
                    EventPieChart(
                        events = dummyEvents,
                        modifier = Modifier.fillMaxHeight(0.75f).fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.size(16.dp))

                    // Live location & Log out buttons
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(32.dp)
                    ) {
                        Button(
                            onClick = {navController.navigate(Routes.MapBoxPage.value)},
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xff00538C),
                                contentColor = Color.White
                            )
                        ) {
                            Text(text = "Live Location", color = Color.White)
                        }
                        Button(
                            onClick = { /* TODO */ },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFAF0C0C),
                                contentColor = Color.White
                            )
                        ) {
                            Text(text = "Log Out", color = Color.White)
                        }
                    }
                }
                
                */ TODO merge functionality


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
                
                
                */
            }
        }
       // might be a missing brack here     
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
