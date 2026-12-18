package com.ng.empiretechlabs.sduconnect.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ng.empiretechlabs.sduconnect.data.DemoRepository
import com.ng.empiretechlabs.sduconnect.data.Models
import com.ng.empiretechlabs.sduconnect.ui.components.PersonAvatarMark
import com.ng.empiretechlabs.sduconnect.ui.theme.SduBrand
import com.ng.empiretechlabs.sduconnect.ui.theme.SduPrimary

@Composable
fun CampusScreen(
    repository: DemoRepository,
    user: Models.SessionUser,
    onOpenChannel: (Models.Channel) -> Unit,
    onOpenStudent: (Models.Student) -> Unit,
    onOpenUpdates: () -> Unit,
) {
    val nearby = remember { repository.getStudents() }
    val channels = remember { repository.getChannels() }
    val updates = remember { repository.getUpdates() }
    val faculty = repository.facultyName(user.facultyId).ifEmpty { "Faculty of Computing" }

    Box(modifier = Modifier.fillMaxSize()) {
        // Stylized campus map plane (demo — matches web map tab atmosphere)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(
                            Color(0xFFDCE9FF),
                            Color(0xFFE8F5F1),
                            Color(0xFFF5F7FB),
                        ),
                    ),
                ),
        )
        // Soft “roads”
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth(0.7f)
                .height(10.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(Color.White.copy(alpha = 0.55f)),
        )
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 80.dp)
                .size(120.dp, 10.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(Color.White.copy(alpha = 0.45f)),
        )

        // Nearby markers
        nearby.forEachIndexed { index, student ->
            val x = listOf(0.22f, 0.55f, 0.70f, 0.35f, 0.78f)[index % 5]
            val y = listOf(0.28f, 0.36f, 0.48f, 0.55f, 0.42f)[index % 5]
            Box(
                modifier = Modifier
                    .fillMaxSize(1f)
                    .padding(
                        start = (x * 320).dp,
                        top = (y * 520).dp,
                    ),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PersonAvatarMark(
                        name = student.displayName,
                        online = isRecentlyActive(student.lastSeenMillis),
                        size = 36.dp,
                    )
                    Text(
                        text = student.displayName.split(" ").first(),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.70f),
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.background.copy(alpha = 0.88f),
                ) {
                    Text(
                        text = "SDU Campus",
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                IconButton(
                    onClick = onOpenUpdates,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.background.copy(alpha = 0.88f)),
                ) {
                    Icon(Icons.Outlined.NotificationsNone, contentDescription = "Updates")
                }
            }

            Surface(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth(0.85f),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.background.copy(alpha = 0.88f),
                tonalElevation = 0.dp,
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("You're near $faculty", fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        "${nearby.size} classmates nearby · ${updates.size} campus updates",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                color = MaterialTheme.colorScheme.background,
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("Channels", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f))
                            Icon(Icons.Outlined.MyLocation, contentDescription = null, tint = SduPrimary, modifier = Modifier.size(18.dp))
                        }
                    }
                    items(channels, key = { it.id }) { channel ->
                        ChannelRow(channel = channel, onClick = { onOpenChannel(channel) })
                    }
                    item {
                        Text(
                            "Nearby",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                        )
                    }
                    items(nearby, key = { it.id }) { student ->
                        NearbyRow(student = student, onClick = { onOpenStudent(student) })
                    }
                }
            }
        }
    }
}

@Composable
private fun ChannelRow(channel: Models.Channel, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(SduBrand.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center,
        ) {
            Text("#", fontWeight = FontWeight.Bold, color = SduBrand)
        }
        Column(modifier = Modifier.weight(1f)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(channel.name, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(
                    formatListDay(channel.lastAtMillis),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    channel.lastBody,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                    maxLines = 1,
                    modifier = Modifier.weight(1f),
                )
                KindPill(kindLabel(channel.kind))
            }
        }
    }
}

@Composable
private fun NearbyRow(student: Models.Student, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        PersonAvatarMark(name = student.displayName, online = isRecentlyActive(student.lastSeenMillis))
        Column(modifier = Modifier.weight(1f)) {
            Text(student.displayName, fontWeight = FontWeight.Bold)
            Text(
                student.campusLine(),
                style = MaterialTheme.typography.labelSmall,
                color = SduBrand,
                maxLines = 1,
            )
        }
        Text("Message", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 12.sp)
    }
}

@Composable
fun KindPill(label: String) {
    val bg = when (label) {
        "Department" -> Color(0xFFFFF3C4)
        "Campus" -> Color(0xFFEDE9FE)
        else -> Color(0xFFCCFBF1)
    }
    val fg = when (label) {
        "Department" -> Color(0xFF92400E)
        "Campus" -> Color(0xFF5B21B6)
        else -> Color(0xFF115E59)
    }
    Text(
        text = label,
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 2.dp),
        fontSize = 10.sp,
        fontWeight = FontWeight.SemiBold,
        color = fg,
    )
}
