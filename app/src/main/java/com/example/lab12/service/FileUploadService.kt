package com.example.lab12.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import com.example.lab12.data.remote.ApiClient
import com.example.lab12.data.repository.UserRepository
import com.example.lab12.di.session.UserSessionComponentManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class FileUploadService : Service() {

    @Inject
    lateinit var userRepository: UserRepository

    @Inject
    lateinit var apiClientFactory: ApiClient.Factory

    @Inject
    lateinit var userSessionComponentManager: UserSessionComponentManager

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        serviceScope.launch {
            val session = userSessionComponentManager.currentSessionOrNull()
            if (session?.isAuthorized() == true) {
                val dynamicApiClient = apiClientFactory.create("https://files.example.com/")
                dynamicApiClient.createRetrofit()
                userRepository.refreshUsers()
                Log.d("FileUploadService", "Background upload/sync completed")
            } else {
                Log.d("FileUploadService", "User is not authorized, skipping upload")
            }
            stopSelf(startId)
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        serviceScope.cancel()
        super.onDestroy()
    }
}
