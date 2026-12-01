package com.itevents.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import com.itevents.mobile.ui.navigation.AppNavigation
import com.itevents.mobile.ui.theme.TunisiaEventsTheme

class MainActivity : ComponentActivity() {

    private val localNetworkPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Needed on Android 17+ to reach devices on the local Wi-Fi (the PC running the API).
        localNetworkPermission.launch("android.permission.ACCESS_LOCAL_NETWORK")

        enableEdgeToEdge()

        setContent {
            TunisiaEventsTheme {
                AppNavigation()
            }
        }
    }
}