package com.ng.empiretechlabs.sduconnect.ui.dashboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.ng.empiretechlabs.sduconnect.data.DemoRepository
import com.ng.empiretechlabs.sduconnect.data.Models

sealed interface DashboardOverlay {
    data object None : DashboardOverlay
    data object Updates : DashboardOverlay
    data class Channel(val channel: Models.Channel) : DashboardOverlay
    data class Dm(val thread: Models.DmThread) : DashboardOverlay
}

@Composable
fun DashboardScreen(
    repository: DemoRepository,
    user: Models.SessionUser,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onEditProfile: () -> Unit,
    onLogout: () -> Unit,
) {
    var tab by remember { mutableStateOf(DashboardTab.Campus) }
    var overlay by remember { mutableStateOf<DashboardOverlay>(DashboardOverlay.None) }

    when (val current = overlay) {
        is DashboardOverlay.Channel -> {
            ChannelChatScreen(
                repository = repository,
                user = user,
                channel = current.channel,
                onBack = { overlay = DashboardOverlay.None },
            )
            return
        }
        is DashboardOverlay.Dm -> {
            DmChatScreen(
                repository = repository,
                user = user,
                thread = current.thread,
                onBack = { overlay = DashboardOverlay.None },
            )
            return
        }
        DashboardOverlay.Updates -> {
            UpdatesScreen(
                repository = repository,
                onBack = { overlay = DashboardOverlay.None },
            )
            return
        }
        DashboardOverlay.None -> Unit
    }

    Scaffold(
        bottomBar = {
            SduBottomNav(tab = tab, onTabChange = { tab = it })
        },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            when (tab) {
                DashboardTab.Campus -> CampusScreen(
                    repository = repository,
                    user = user,
                    onOpenChannel = { overlay = DashboardOverlay.Channel(it) },
                    onOpenStudent = { student ->
                        overlay = DashboardOverlay.Dm(repository.startDm(student))
                    },
                    onOpenUpdates = { overlay = DashboardOverlay.Updates },
                )
                DashboardTab.Messages -> MessagesScreen(
                    repository = repository,
                    onOpenChannel = { overlay = DashboardOverlay.Channel(it) },
                    onOpenDm = { overlay = DashboardOverlay.Dm(it) },
                    onOpenUpdates = { overlay = DashboardOverlay.Updates },
                    onMessageStudent = { student ->
                        overlay = DashboardOverlay.Dm(repository.startDm(student))
                    },
                )
                DashboardTab.Profile -> ProfileScreen(
                    repository = repository,
                    user = user,
                    darkTheme = darkTheme,
                    onDarkThemeChange = onDarkThemeChange,
                    onEditProfile = onEditProfile,
                    onLogout = onLogout,
                    onOpenUpdates = { overlay = DashboardOverlay.Updates },
                )
            }
        }
    }
}
