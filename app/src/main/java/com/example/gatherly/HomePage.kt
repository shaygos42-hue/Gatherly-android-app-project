package com.example.gatherly

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController

@Composable
fun YourGroupsPage(navController: NavHostController) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp) // Increased space between items
    ) {

        // New Groups and Invites Buttons Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(32.dp) // Increased space between buttons
        ) {
            Button(
                onClick = { /* Handle New Groups button click */ },
                modifier = Modifier.weight(1f),
            ) {
                Text(text = "Create Group", color = Color.White)
            }
            Button(
                onClick = { /* Handle Invites button click */ },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Invites", color = Color.White)
            }
        }

        // Your Groups Component
        YourGroupsComponent(
            groups = listOf(
                GroupItemData("🐶", Color(0xFFA5D6A7), "Walkers", "John, Alice, Bob"),
                GroupItemData("📚", Color(0xFFC5E1A5), "Matheson Crew", "Emma, Michael, Sophia"),
                GroupItemData("💪", Color(0xFFE6EE9C), "No Pain No Gain", "Oliver, Ella, Daniel, Ava"),
                GroupItemData("🍻", Color(0xFFF48FB1), "Friday Drinks", "William, Mia, James, Emily")
            )
        )

        // Live Location Button
        Button(
            onClick = { navController.navigate(Routes.Account.route) } // Navigate to the Account page
            ,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = "Live Location", color = Color.White)
        }
    }
}

data class GroupItemData(val emoji: String, val color: Color, val groupName: String, val groupMembers: String)

@Composable
fun YourGroupsComponent(groups: List<GroupItemData>) {
    Column(
        modifier = Modifier.padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Your Groups",
            style = MaterialTheme.typography.h5,
            color = Color.Black,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        groups.forEach { group ->
            GroupItem(group = group)
        }
    }
}

@Composable
fun GroupItem(group: GroupItemData) {
    Card(
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle click on GroupItem */ }
            .padding(1.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = group.emoji + " " + group.groupName,
                style = MaterialTheme.typography.body1.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
                modifier = Modifier.padding(bottom = 4.dp) // Space between group name and members
            )
            Text(
                text = group.groupMembers,
                style = MaterialTheme.typography.body1,
                color = Color.Gray,
                maxLines = 1 // Display group members on one line
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewYourGroupsPage() {
    //YourGroupsPage()
}

//package com.example.gatherly
//
//import androidx.compose.foundation.border
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.Button
//import androidx.compose.material.ButtonDefaults
//import androidx.compose.material.MaterialTheme
//import androidx.compose.material3.Card
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.SpanStyle
//import androidx.compose.ui.text.style.TextDecoration
//import androidx.compose.ui.text.withStyle
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.text.TextStyle
//import androidx.compose.ui.text.font.FontStyle
//import androidx.compose.ui.text.font.FontWeight
//
//@Composable
//fun YourGroupsPage() {
//    Column(
//        modifier = Modifier.padding(16.dp),
//        verticalArrangement = Arrangement.spacedBy(16.dp) // Increased space between items
//    ) {
//
//        // New Groups and Invites Buttons Row
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.spacedBy(32.dp) // Increased space between buttons
//        ) {
//            Button(
//                onClick = { /* Handle New Groups button click */ },
//                modifier = Modifier.weight(1f),
//            ) {
//                Text(text = "Create Group", color = Color.White)
//            }
//            Button(
//                onClick = { /* Handle Invites button click */ },
//                modifier = Modifier.weight(1f)
//            ) {
//                Text(text = "Invites", color = Color.White)
//            }
//        }
//
//        // Your Groups Component
//        YourGroupsComponent(
//            groups = listOf(
//                GroupItemData("🐶", Color(0xFFA5D6A7), "Walkers", "John, Alice, Bob"),
//                GroupItemData("📚", Color(0xFFC5E1A5), "Matheson Crew", "Emma, Michael, Sophia"),
//                GroupItemData("💪", Color(0xFFE6EE9C), "No Pain No Gain", "Oliver, Ella, Daniel, Ava"),
//                GroupItemData("🍻", Color(0xFFF48FB1), "Friday Drinks", "William, Mia, James, Emily")
//            )
//        )
//
//        // Live Location Button
//        Button(
//            onClick = { /* Handle Live Location button click */ },
//            modifier = Modifier.fillMaxWidth(),
//        ) {
//            Text(text = "Live Location", color = Color.White)
//        }
//    }
//}
//
//data class GroupItemData(val emoji: String, val color: Color, val groupName: String, val groupMembers: String)
//
//@Composable
//fun YourGroupsComponent(groups: List<GroupItemData>) {
//    Column(
//        modifier = Modifier.padding(8.dp),
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        Text(
//            text = "Your Groups",
//            style = MaterialTheme.typography.h5,
//            color = Color.Black,
//            modifier = Modifier.align(Alignment.CenterHorizontally)
//        )
//        groups.forEach { group ->
//            GroupItem(group = group)
//        }
//    }
//}
//
//@Composable
//fun GroupItem(group: GroupItemData) {
//    Card(
//        shape = RoundedCornerShape(8.dp),
//        modifier = Modifier
//            .fillMaxWidth()
//            .clickable { /* Handle click on GroupItem */ }
//            .padding(1.dp)
//    ) {
//        Column(
//            modifier = Modifier.padding(8.dp),
//            verticalArrangement = Arrangement.spacedBy(4.dp)
//        ) {
//            Text(
//                text = group.emoji + " " + group.groupName,
//                style = MaterialTheme.typography.body1.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
//                modifier = Modifier.padding(bottom = 4.dp) // Space between group name and members
//            )
//            Text(
//                text = group.groupMembers,
//                style = MaterialTheme.typography.body1,
//                color = Color.Gray,
//                maxLines = 1 // Display group members on one line
//            )
//        }
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewYourGroupsPage() {
//    YourGroupsPage()
//}
