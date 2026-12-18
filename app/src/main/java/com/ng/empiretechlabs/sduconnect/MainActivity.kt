package com.ng.empiretechlabs.sduconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.ng.empiretechlabs.sduconnect.nav.SduNavHost
import com.ng.empiretechlabs.sduconnect.ui.theme.SduConnectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as SduApp
        setContent {
            var dark by remember { mutableStateOf(app.sessionStore.isDarkMode()) }
            SduConnectTheme(darkTheme = dark) {
                SduNavHost(
                    app = app,
                    darkTheme = dark,
                    onDarkThemeChange = {
                        dark = it
                        app.sessionStore.setDarkMode(it)
                    },
                )
            }
        }
    }
}
