package com.example.lab12.di.session

import dagger.hilt.EntryPoints
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserSessionComponentManager @Inject constructor(
    private val sessionComponentBuilder: UserSessionComponent.Builder
) {
    private var sessionComponent: UserSessionComponent? = null

    fun login(token: String) {
        val component = sessionComponentBuilder.build()
        sessionComponent = component
        EntryPoints.get(component, UserSessionEntryPoint::class.java)
            .userSessionManager()
            .openSession(token)
    }

    fun logout() {
        sessionComponent?.let { component ->
            EntryPoints.get(component, UserSessionEntryPoint::class.java)
                .userSessionManager()
                .closeSession()
        }
        sessionComponent = null
    }

    fun currentSessionOrNull(): UserSessionManager? {
        val component = sessionComponent ?: return null
        return EntryPoints.get(component, UserSessionEntryPoint::class.java)
            .userSessionManager()
    }
}
