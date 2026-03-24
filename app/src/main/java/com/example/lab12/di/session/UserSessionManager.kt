package com.example.lab12.di.session

import javax.inject.Inject

@UserSessionScoped
class UserSessionManager @Inject constructor() {
    private var authToken: String? = null

    fun openSession(token: String) {
        authToken = token
    }

    fun closeSession() {
        authToken = null
    }

    fun isAuthorized(): Boolean = !authToken.isNullOrBlank()
}
