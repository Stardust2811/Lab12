package com.example.lab12.di.session

import dagger.hilt.DefineComponent
import dagger.hilt.components.SingletonComponent

@UserSessionScoped
@DefineComponent(parent = SingletonComponent::class)
interface UserSessionComponent {

    @DefineComponent.Builder
    interface Builder {
        fun build(): UserSessionComponent
    }
}
