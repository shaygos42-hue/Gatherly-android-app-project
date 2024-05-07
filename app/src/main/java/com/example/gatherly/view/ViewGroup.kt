package com.example.gatherly.view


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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gatherly.Routes
import com.example.gatherly.entities.Group
import com.example.gatherly.viewmodel.EventViewModel

@Composable
fun ViewGroup(navController: NavController, eventViewModel: EventViewModel, group: Group, userId: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val events by eventViewModel.eventsByGroupIdUserId.observeAsState(emptyList())

        LaunchedEffect(group.groupId, userId) {
            eventViewModel.getEventsByGroupIdUserId(group.groupId, userId)
        }

        Button(onClick = { navController.navigate(Routes.GroupListPage.value) }) {
            Text(text = "Back")
        }
        Text("Group Events", style = MaterialTheme.typography.headlineSmall)
        LazyColumn() {
            items(events) { event ->
                EventComponents(event)
            }
        }
        Row(modifier = Modifier.padding(top = 6.dp)) {
            Button(onClick = {
                navController.navigate(Routes.CreateEvent.value)
            }) {
                Text("Add Event")
            }
        }
    }
}
