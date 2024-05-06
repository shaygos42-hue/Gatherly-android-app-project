package com.example.gatherly.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.navigation.NavController
import com.example.gatherly.Routes
import com.example.gatherly.entities.Group
import com.example.gatherly.entities.User
import com.example.gatherly.viewmodel.GroupViewModel
import com.example.gatherly.viewmodel.UserViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemberList(navController: NavController, userViewModel: UserViewModel, groupViewModel: GroupViewModel, group: Group) {
    val users by userViewModel.allUsers.observeAsState(emptyList())
    var selectedUsers by remember { mutableStateOf<List<User>>(emptyList()) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Create Group", style = MaterialTheme.typography.headlineSmall)
        SearchBar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            query = "",
            onQueryChange = {},
            onSearch = {},
            active= false,
            onActiveChange = {},
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) }
        ) { }
        val context = LocalContext.current

        LazyColumn(
            modifier = Modifier
                .padding(8.dp)
                .background(Color(0xffe1bee7))
                .weight(weight = 1f, fill = false)
        ) {
            items(users) { user ->
                MemberComponent(
                    user= user,
                    isChecked = user in selectedUsers,
                    onCheckChanged = { isChecked ->
                        selectedUsers = if (isChecked) {
                            selectedUsers + user
                        } else {
                            selectedUsers - user
                        }
                    }
                )
            }
        }

        Button(
            modifier = Modifier.padding(bottom = 8.dp),
            onClick = {
                groupViewModel.insertGroup(group, selectedUsers)
                Toast.makeText(context, "Group " + group.groupName + " created", Toast.LENGTH_SHORT).show()
                navController.navigate(Routes.GroupListPage.value)
            },
        ){
            Text("Create Group")
        }
    }

}

@Composable
fun MemberComponent(user: User, isChecked: Boolean, onCheckChanged: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            modifier = Modifier.padding(16.dp),
            text = user.firstName + ' ' + user.lastName
        )
        Checkbox(
            checked = isChecked,
            onCheckedChange = { isChecked -> onCheckChanged(isChecked) }
        )
    }
}