package com.ng.empiretechlabs.sduconnect.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ng.empiretechlabs.sduconnect.data.DemoRepository
import com.ng.empiretechlabs.sduconnect.data.Models
import com.ng.empiretechlabs.sduconnect.ui.components.PersonAvatarMark
import com.ng.empiretechlabs.sduconnect.ui.components.SduLogo
import com.ng.empiretechlabs.sduconnect.ui.components.VerifiedBadgeIcon
import com.ng.empiretechlabs.sduconnect.ui.theme.SduBrand

@Composable
fun ProfileScreen(
    repository: DemoRepository,
    user: Models.SessionUser,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onEditProfile: () -> Unit,
    onLogout: () -> Unit,
    onOpenUpdates: () -> Unit,
) {
    val faculty = repository.facultyName(user.facultyId)
    val department = repository.departmentName(user.departmentId)
    val campusLine = listOf(
        faculty,
        department,
        if (user.levelCode.isNotBlank()) "${user.levelCode}L" else "",
    ).filter { it.isNotBlank() }.joinToString(" · ")
        .ifEmpty { "Add your faculty and department" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            IconButton(
                onClick = onEditProfile,
                modifier = Modifier.align(Alignment.TopEnd),
            ) {
                Icon(Icons.Outlined.Edit, contentDescription = "Edit profile")
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                PersonAvatarMark(name = user.displayName, online = true, size = 96.dp)
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(user.displayName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    if (user.verified) {
                        Spacer(Modifier.size(6.dp))
                        VerifiedBadgeIcon(size = 18.dp)
                    }
                }
                Text(
                    "@${user.username}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
                )
                Text(
                    text = user.bio.ifBlank { "Tap edit to add a mood and bio for classmates" },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp, start = 24.dp, end = 24.dp),
                )
                Text(
                    campusLine,
                    style = MaterialTheme.typography.labelSmall,
                    color = SduBrand,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }

        Spacer(Modifier.height(20.dp))
        SettingsSection("Campus") {
            SettingsRow(icon = { Icon(Icons.Outlined.School, null) }, label = "Faculty & department", value = if (faculty.isNotBlank()) "Set" else "Tap to add", onClick = onEditProfile)
        }
        SettingsSection("Appearance") {
            SettingsToggle(
                icon = { Icon(Icons.Outlined.DarkMode, null) },
                label = "Dark mode",
                description = "Use dark colors for map and night viewing",
                checked = darkTheme,
                onCheckedChange = onDarkThemeChange,
            )
        }
        SettingsSection("Notifications") {
            SettingsRow(
                icon = { Icon(Icons.Outlined.Shield, null) },
                label = "Notification center",
                value = "Updates",
                onClick = onOpenUpdates,
            )
        }
        SettingsSection("Account") {
            SettingsRow(
                icon = { Icon(Icons.AutoMirrored.Outlined.Logout, null) },
                label = "Log out",
                onClick = onLogout,
            )
        }

        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SduLogo(size = 16.dp)
            Text("SDU Connect", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.30f))
        }
        Text(
            "Demo build · Empire Tech Labs",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.25f),
            modifier = Modifier.padding(bottom = 24.dp, top = 4.dp),
        )
    }
}

@Composable
private fun SettingsSection(title: String, content: @Composable () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
        Text(
            title.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.30f),
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 8.dp),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.03f)),
        ) {
            content()
        }
    }
}

@Composable
private fun SettingsRow(
    icon: @Composable () -> Unit,
    label: String,
    value: String? = null,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(content = { icon() }, contentAlignment = Alignment.Center)
        Text(label, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
        if (value != null) {
            Text(value, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.20f))
    }
}

@Composable
private fun SettingsToggle(
    icon: @Composable () -> Unit,
    label: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        icon()
        Column(modifier = Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text(description, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.30f))
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
