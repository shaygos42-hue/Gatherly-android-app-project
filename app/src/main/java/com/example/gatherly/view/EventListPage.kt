package com.example.gatherly.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gatherly.GroupPageTopBar
import com.example.gatherly.Routes
import com.example.gatherly.entities.Event
import com.example.gatherly.viewmodel.EventViewModel


@Composable
fun EventListPage(navController: NavController, eventViewModel: EventViewModel) {

    GroupPageTopBar { innerPadding ->

        val events by eventViewModel.allEvents.observeAsState(emptyList())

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
                items(events) { event ->
                    EventComponents(
                        event = event,
                    )
                }
            }

            Button(
                modifier = Modifier.padding(bottom = 8.dp),
                onClick = {
                    eventViewModel.getAllEvents(events)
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
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .background(Color(0xffADD8E6))
            .padding(horizontal = 10.dp)
    ) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)) {  // Padding inside the column for spacing around text
            Text(text = "Event Name: " + event.title, style = MaterialTheme.typography.bodyMedium)
            Text(text = "Description: " + event.description, style = MaterialTheme.typography.bodyMedium)
            Text(text = "Location: " + event.location, style = MaterialTheme.typography.bodyMedium)
            Text(text = "Date: " + event.date, style = MaterialTheme.typography.bodyMedium)
            Text(text = "Time: " + event.time, style = MaterialTheme.typography.bodyMedium)
            Text(text = "Activity Type: " + event.activityType , style = MaterialTheme.typography.bodyMedium)
        }
    }
}