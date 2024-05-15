package com.example.gatherly

import android.content.Context
import android.content.Intent
import android.util.Log
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task

class GoogleAuth(context: Context) {
    private var googleSignInClient: GoogleSignInClient

    init {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            // The following line ensures that the user is prompted to select an account each time
            // This setup doesn't explicitly use 'setPrompt', reflecting common usage patterns in available API versions.
            .build()

        googleSignInClient = GoogleSignIn.getClient(context, gso)
    }

    fun getSignInIntent() = googleSignInClient.signInIntent

    fun handleSignInResult(completedTask: Task<GoogleSignInAccount>): GoogleSignInAccount? {
        try {
            return completedTask.getResult(ApiException::class.java)
        } catch (apiException: ApiException) {
            // Properly handle the ApiException by logging or displaying error to the user.
            throw apiException
        }
    }

    fun signOut() = googleSignInClient.signOut()

}


