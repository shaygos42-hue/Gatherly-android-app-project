package com.example.gatherly.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gatherly.EventListTopBar
import com.example.gatherly.Routes
import com.example.gatherly.entities.Event
import com.example.gatherly.viewmodel.EventViewModel


@Composable
fun EventListPage(navController: NavController, eventViewModel: EventViewModel, userId: Int) {

    EventListTopBar { innerPadding ->

        val groupEvents by eventViewModel.getGroupEventsOfUser(userId).observeAsState(emptyList())

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("", style = MaterialTheme.typography.headlineSmall)
            val context = LocalContext.current

            LazyColumn(
                modifier = Modifier
                    .padding(8.dp)
                    .background(Color(0xffffffff))
                    .weight(weight = 1f, fill = false)
            ) {
                items(groupEvents) { event ->
                    EventComponents(
                        event = event,
                    )
                }
            }
            Text("You have " + groupEvents.size + " upcoming events.")
            Button(
                modifier = Modifier.padding(bottom = 8.dp),
                onClick = {
                    eventViewModel.getGroupEventsOfUser(userId)
                    Toast.makeText(context, "Page refreshed", Toast.LENGTH_SHORT).show()
                    navController.navigate(Routes.EventListPage.value)
                },
            ) {
                Text("Refresh Event List")
            }
        }
    }
}

@Composable
fun EventComponents(event: Event) {
    Card(
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle click on GroupItem */ }
            .padding(1.dp)
            .padding(horizontal = 10.dp)
    ) {
        Box(
            modifier = Modifier
                .background(Color(0xffE1EBEE))
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {  // Padding inside the column for spacing around text
                Text(
                    text = "Event Name: " + event.title,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = Color.Black
                )
                Text(
                    text = "Description: " + event.description,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = Color.Black
                )
                Text(
                    text = "Location: " + event.location,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = Color.Black
                )
                Text(text = "Date: " + event.date,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = Color.Black)

                Text(text = "Time: " + event.time,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = Color.Black)

                Text(
                    text = "Activity Type: " + event.activityType,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = Color.Black
                )
            }
        }
    }
}