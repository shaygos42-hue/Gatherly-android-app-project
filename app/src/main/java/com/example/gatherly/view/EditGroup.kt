package com.example.gatherly.view

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.gatherly.Routes
import com.example.gatherly.entities.Group
import com.example.gatherly.viewmodel.GroupViewModel
import com.example.gatherly.viewmodel.UserViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.Main
import kotlinx.coroutines.launch

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun EditGroup(navController: NavController, userViewModel: UserViewModel, groupViewModel: GroupViewModel, groupId: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {


        val currentGroup by groupViewModel.group.observeAsState()
        LaunchedEffect(groupId) {
            groupViewModel.getGroupById(groupId)
        }

        val users by userViewModel.usersByGroupId.observeAsState()
        LaunchedEffect(groupId) {
            userViewModel.getUsersByGroupId(groupId)
        }

        var name by remember { mutableStateOf("") }
        var emoji by remember { mutableStateOf("") }
        var color by remember { mutableStateOf("") }

        LaunchedEffect(currentGroup) {
            currentGroup?.let {
                name = it.groupName
                emoji = it.emoji
                color = it.color
            }
        }
//        if(currentGroup != null) {
//            Toast.makeText(LocalContext.current, "Group: " + (currentGroup!!.groupName), Toast.LENGTH_SHORT).show()
//        }

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Group Name") },
                modifier = Modifier
                    .fillMaxWidth()
            )
            Row() {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    label = {},
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xff3f51b5),
                        unfocusedContainerColor = Color(0xff3f51b5),
                        disabledContainerColor = Color(0xff3f51b5)
                    ),
                    modifier = Modifier.padding(end = 4.dp)
                )
                OutlinedTextField(
                    value = emoji,
                    onValueChange = { emoji = it },
                    label = { Text("Emoji") },
                )
            }
            val context = LocalContext.current
            Text("members")
            LazyColumn {
                users?.let {
                    Toast.makeText(context, "User:" + it.size, Toast.LENGTH_SHORT).show()
                    items(it) { user ->

//                        Text("${user.firstName} ${user.lastName}")
                    }
                }
            }

        }
        val group = Group(groupId, name, emoji, color)
        MemberList(navController, userViewModel, groupViewModel, group)

        val context = LocalContext.current
        Button(
            modifier = Modifier.padding(bottom = 8.dp),
            onClick = {
                groupViewModel.updateGroup(group)
                Toast.makeText(context, "Group " + group.groupName + " updated", Toast.LENGTH_SHORT).show()
                navController.navigate(Routes.GroupListPage.value)
            },
        ){
            Text("Edit Group")
        }
    }
}