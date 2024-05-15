package com.example.gatherly
import android.media.Image
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

data class NavBarItem(
    val label : String = "",
    val icon : ImageVector = Icons.Filled.Home,
    val route : String = ""
) {
    fun NavBarItems(): List<NavBarItem> {
        return listOf(
            NavBarItem(
                label = "Home",
                icon = Icons.Filled.Home,
                //route = Routes.HomePage.route
                route = Routes.GroupListPage.value
            ),
            NavBarItem(
                label = "Events",
                icon = Icons.Filled.DateRange,
                //route = Routes.Calendar.route
                route = Routes.EventListPage.value
            ),
            NavBarItem(
                label = "Account",
                icon = Icons.Filled.AccountCircle,
                route = Routes.Account.route
            )
        )
    }
}