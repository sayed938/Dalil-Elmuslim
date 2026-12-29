package com.sayed.samir.dalil.moslm

import android.content.ComponentName
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.sayed.samir.dalil.core.route.AppRoutes
import com.sayed.samir.dalil.feature.QuranPlaybackService
import com.sayed.samir.dalil.moslm.ui.theme.DalilAlmoslmTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sessionToken = SessionToken(
            this,
            ComponentName(
                this,
                QuranPlaybackService::class.java
            )
        )

        val controllerFuture = MediaController.Builder(
            this,
            sessionToken
        ).buildAsync()

        setContent {
            val navController = rememberNavController()
            DalilAlmoslmTheme {
                NavHost(
                    navController = navController,
                    startDestination = AppRoutes.HomeScreen.route
                ) {
                    appNavigationGraph(navController,controllerFuture)
                }
            }
        }
    }
}
