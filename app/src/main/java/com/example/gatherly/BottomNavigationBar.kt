package com.example.gatherly
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.gatherly.view.CreateEvent
import com.example.gatherly.view.CreateGroup
import com.example.gatherly.view.EventListPage
import com.example.gatherly.view.GroupListPage
import com.example.gatherly.viewmodel.EventViewModel
import com.example.gatherly.view.InvitePage
import com.example.gatherly.view.MapScreen
import com.example.gatherly.view.ViewGroup
import com.example.gatherly.viewmodel.GroupViewModel
import com.example.gatherly.viewmodel.InviteViewModel
import com.example.gatherly.viewmodel.UserViewModel


@RequiresApi(Build.VERSION_CODES.O)


@Composable
fun BottomNavigationBar(eventViewModel: EventViewModel, userViewModel: UserViewModel, groupViewModel: GroupViewModel, inviteViewModel: InviteViewModel, userId: Int) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.LightGray
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                NavBarItem().NavBarItems().forEach { navItem ->
                    NavigationBarItem(
                        icon = { Icon(navItem.icon, contentDescription = null) },
                        label = { Text(text = navItem.label) },
                        selected = currentDestination?.hierarchy?.any {
                            it.route == navItem.route
                        } == true,
                        onClick = {
                            navController.navigate(navItem.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) {
        paddingValues ->
        NavHost(
            navController,
            startDestination = Routes.GroupListPage.value,
            Modifier.padding(paddingValues)
        ) {
            composable(Routes.GroupListPage.value) {
                GroupListPage(navController, groupViewModel, userId = userId)
            }
            composable(Routes.EventListPage.value) {
                EventListPage(navController, eventViewModel, userId)
            }
            //composable(Routes.Calendar.value) {
                //Calendar(navController)
            //}
            composable(Routes.Account.route){
                Account(navController, userData)
            }
            composable(Routes.CreateGroup.value) {
                CreateGroup(navController, userViewModel, groupViewModel)
//                EditGroup(navController, userViewModel, groupViewModel, 1)
            }
            composable(Routes.ViewGroup.value+"/{groupId}") { backStackEntry ->
                val groupIdString = backStackEntry.arguments?.getString("groupId")
                val groupId = groupIdString!!.toInt()
                ViewGroup(navController, eventViewModel, groupId, userId)
            }
            composable(Routes.CreateEvent.value+"/{groupId}") {backStackEntry ->
                val groupIdString = backStackEntry.arguments?.getString("groupId")
                val groupId = groupIdString!!.toInt()
                CreateEvent(navController, eventViewModel, groupId)
            }
            composable(Routes.InvitePage.value) {
                InvitePage(navController, inviteViewModel, userId)
            }
            composable(Routes.MapBoxPage.value) {
                MapScreen(navController)
            }
        }
    }
}