package com.example.gatherly.view

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.gatherly.entities.Group
import com.example.gatherly.viewmodel.GroupViewModel
import com.example.gatherly.viewmodel.UserViewModel


@SuppressLint("Range")
@Composable
fun CreateGroup(navController: NavController, userViewModel: UserViewModel, groupViewModel: GroupViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
        ,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        var name by remember { mutableStateOf("") }
        var emoji by remember { mutableStateOf("") }
        var color by remember { mutableStateOf("") }

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it},
                label = { Text("Group Name") },
                modifier = Modifier
                    .fillMaxWidth()
            )
            Row (){
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    label = {},
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color( 0xff3f51b5),
                        unfocusedContainerColor = Color( 0xff3f51b5),
                        disabledContainerColor = Color( 0xff3f51b5)
                    ),
                    modifier = Modifier.padding(end = 4.dp)
                )
                OutlinedTextField(
                    value = emoji,
                    onValueChange = { emoji = it},
                    label = { Text("Emoji") },
                )
            }


        }
        val group = Group(0, name, emoji, color)
        MemberList(navController, userViewModel, groupViewModel, group)

//        Button(onClick = { /*TODO*/ }) {
//            Text(text = "Create Group")
//        }
    }
}
