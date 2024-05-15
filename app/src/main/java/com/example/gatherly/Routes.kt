package com.example.gatherly


sealed class Routes(val route: String) {
    object InitialEntry : Routes("InitialEntry")
    object HomePage : Routes("HomePage")
    object Account : Routes("Account")
    object YourGroupsPage : Routes("YourGroupsPage")
    // object Calendar: Routes("Calendar")
    object Calendar : Routes("Calender")
    // object Calendar: Routes("Calendar")
}
