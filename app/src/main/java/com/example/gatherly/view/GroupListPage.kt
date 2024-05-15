package com.example.gatherly.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
//import com.example.gatherly.GroupItemData
import com.example.gatherly.GroupListPageTopBar
import com.example.gatherly.Routes
import com.example.gatherly.entities.Group
import com.example.gatherly.viewmodel.EventViewModel
import com.example.gatherly.viewmodel.GroupViewModel

@Composable
fun GroupListPage(navController: NavController, groupViewModel: GroupViewModel, userId: Int) {
    // Fetch user groups using LaunchedEffect
    LaunchedEffect(userId) {
        groupViewModel.getUserGroups(userId)
    }

    // Observe user groups
    val userGroups by groupViewModel.userGroups.observeAsState(emptyList())

    // Group List Page Layout
    GroupListPageTopBar { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(top = 10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                Button(
                    onClick = { navController.navigate(Routes.CreateGroup.value) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xff00538C),
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "Create Group", color = Color.White)
                }
                Button(
                    onClick = { navController.navigate(Routes.InvitePage.value)},
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xff00538C),
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "Invites", color = Color.White)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Your Groups",
                    style = MaterialTheme.typography.headlineSmall,
                    fontSize = 25.sp,
                    color = Color.Black
                )
            }

            // Display User Groups
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(userGroups) { group ->
                    GroupListItem(navController, group, groupViewModel)
                }
            }
        }
    }
}

@Composable
fun GroupListItem(navController: NavController, group: Group, groupViewModel: GroupViewModel) {
    val usersInGroup by groupViewModel.getUsersInGroup(group.groupId).observeAsState(emptyList())

    Card(
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navController.navigate(Routes.ViewGroup.value+"/${group.groupId}") }
            .padding(1.dp)
            .padding(horizontal = 10.dp)
    ) {
        Box(
            modifier = Modifier
                .background(Color(group.color.toLong(16).toInt()))
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = group.emoji + " " + group.groupName,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 4.dp) // Space between group name and members
                )
                Text(
                    text = usersInGroup.joinToString(", "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray,
                    maxLines = 1 // Display group members on one line
                )
            }
        }
    }
}