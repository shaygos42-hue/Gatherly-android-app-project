package com.example.gatherly

import android.content.Context
import android.content.SharedPreferences

class UserPreferences(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveUser(userData: UserData) {
        val editor = prefs.edit()
        editor.putString("email", userData.email)
        editor.putString("password", userData.password)
        editor.apply()
    }

    fun getUser(): UserData? {
        val email = prefs.getString("email", null)
        val password = prefs.getString("password", null)
        return if (email != null && password != null) {
            UserData(email, password)
        } else {
            null
        }
    }
}
