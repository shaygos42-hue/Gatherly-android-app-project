package com.example.gatherly

data class SignInResult(
    val data: UserData?,
    val errorMessage: String?
)

data class UserData(
    val email: String, // Added to store email
    val password: String // Added to store password, handle with care

)

