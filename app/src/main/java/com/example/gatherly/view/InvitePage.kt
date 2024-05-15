package com.example.gatherly.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.currentCompositionLocalContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gatherly.Routes
import com.example.gatherly.dto.InviteWithGroup
import com.example.gatherly.entities.Invite
import com.example.gatherly.viewmodel.InviteViewModel

@Composable
fun InvitePage(navController: NavController, inviteViewModel: InviteViewModel, userId: Int) {
    val invites by inviteViewModel.invitesByUserId.observeAsState(emptyList())

    LaunchedEffect(userId) {
        inviteViewModel.getInvitesByUserId(userId)
    }

    Column (
        modifier = Modifier
            .fillMaxWidth()
            .padding(),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Button(onClick = {navController.navigate(Routes.GroupListPage.value)}) {
            Text("Back")
        }

        LazyColumn(modifier = Modifier
            .padding(20.dp))
        {
            items(invites) { invite ->
                InviteComponent(inviteViewModel, invite)
            }
        }
    }
}

@Composable
fun InviteComponent(inviteViewModel: InviteViewModel, invite: InviteWithGroup) {
    val context = LocalContext.current
    Box(modifier = Modifier.padding(8.dp)) {
        Surface(
            modifier = Modifier
                //                .background(Color( 0xffe1bee7))
                .padding(horizontal = 8.dp),
            shape = RoundedCornerShape(8.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xffe1bee7))
                    .padding(horizontal = 16.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            )
            {
                Text(
                    invite.group.groupName + " " + invite.group.emoji,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = {
                        val updatedInvite = invite.invite
                        updatedInvite.status = true
                        inviteViewModel.updateInvite(updatedInvite)

                        Toast.makeText(context, "Successfully accepted group.", Toast.LENGTH_SHORT).show()
                    }) {
                        Text("ACCEPT")
                    }
                    Button(onClick = {
                        inviteViewModel.deleteInvite(invite.invite)
                        Toast.makeText(context, "Successfully rejected group.", Toast.LENGTH_SHORT).show()
                    }) {
                        Text("REJECT")
                    }
                }
            }
        }
    }
}