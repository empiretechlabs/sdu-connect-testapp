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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ng.empiretechlabs.sduconnect.data.DemoRepository
import com.ng.empiretechlabs.sduconnect.data.Models
import com.ng.empiretechlabs.sduconnect.ui.components.PersonAvatarMark
import com.ng.empiretechlabs.sduconnect.ui.components.VerifiedBadgeIcon
import com.ng.empiretechlabs.sduconnect.ui.theme.SduBrand

@Composable
fun MessagesScreen(
    repository: DemoRepository,
    onOpenChannel: (Models.Channel) -> Unit,
    onOpenDm: (Models.DmThread) -> Unit,
    onOpenUpdates: () -> Unit,
    onMessageStudent: (Models.Student) -> Unit,
) {
    var place by remember { mutableStateOf("chats") }
    var query by remember { mutableStateOf("") }
    val groups = remember { repository.getChannels() }
    val threads = remember { repository.getDmThreads() }
    val people = remember(query) { repository.searchStudents(query) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 8.dp),
            contentAlignment = Alignment.Center,
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(4.dp),
            ) {
                Segment("Chats", place == "chats") { place = "chats"; query = "" }
                Segment("People", place == "people") { place = "people"; query = "" }
            }
        }

        if (place == "chats") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Chats", style = MaterialTheme.typography.headlineMedium)
                Row {
                    IconButton(onClick = onOpenUpdates) {
                        Icon(Icons.Outlined.NotificationsNone, contentDescription = "Notifications")
                    }
                    IconButton(
                        onClick = { place = "people" },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                    ) {
                        Icon(Icons.Outlined.Edit, contentDescription = "New chat", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            }
            SearchField(query = query, onQueryChange = { query = it }, placeholder = "Search chats")
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
            ) {
                val filteredGroups = groups.filter {
                    query.isBlank() || it.name.contains(query, ignoreCase = true)
                }.sortedBy {
                    when (it.kind) {
                        "faculty" -> 0
                        "department" -> 1
                        else -> 2
                    }
                }
                if (filteredGroups.isNotEmpty()) {
                    item {
                        Text(
                            "Groups",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                        )
                    }
                    items(filteredGroups, key = { it.id }) { group ->
                        GroupRow(group) { onOpenChannel(group) }
                    }
                }
                val filteredThreads = threads.filter {
                    query.isBlank()
                        || it.peerName.contains(query, ignoreCase = true)
                        || it.peerUsername.contains(query.removePrefix("@"), ignoreCase = true)
                }
                if (filteredThreads.isNotEmpty()) {
                    item {
                        Text(
                            "Direct chats",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                        )
                    }
                    items(filteredThreads, key = { it.id }) { thread ->
                        DmRow(thread) { onOpenDm(thread) }
                    }
                }
                if (filteredGroups.isEmpty() && filteredThreads.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 64.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Icon(
                                Icons.Outlined.ChatBubbleOutline,
                                contentDescription = null,
                                modifier = Modifier.size(48.dp),
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.15f),
                            )
                            Spacer(Modifier.height(12.dp))
                            Text("No chats yet", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.50f))
                            Text(
                                "Start one from People, or find a course mate on campus.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f),
                            )
                        }
                    }
                }
            }
        } else {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text("People", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Course mates and friends. Search a name or @username and start chatting.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                    modifier = Modifier.padding(top = 4.dp, bottom = 12.dp),
                )
            }
            SearchField(query = query, onQueryChange = { query = it }, placeholder = "Search name or @username")
            LazyColumn(modifier = Modifier.padding(horizontal = 8.dp)) {
                item {
                    Text(
                        "Your contacts",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                    )
                }
                items(people, key = { it.id }) { student ->
                    PeopleRow(student) { onMessageStudent(student) }
                }
                if (people.isEmpty()) {
                    item {
                        Text(
                            "No one matches that. Try another name or @username.",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 40.dp),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Segment(label: String, active: Boolean, onClick: () -> Unit) {
    Text(
        text = label,
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
            .clickable(onClick = onClick)
            .padding(horizontal = 28.dp, vertical = 8.dp),
        color = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.bodyMedium,
    )
}

@Composable
private fun SearchField(query: String, onQueryChange: (String) -> Unit, placeholder: String) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        singleLine = true,
        placeholder = { Text(placeholder, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f)) },
        leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
        shape = RoundedCornerShape(999.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    )
}

@Composable
private fun GroupRow(group: Models.Channel, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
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
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(group.name, fontWeight = FontWeight.Bold, maxLines = 1, modifier = Modifier.weight(1f))
                Text(formatListDay(group.lastAtMillis), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f))
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    group.lastBody,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                    maxLines = 1,
                    modifier = Modifier.weight(1f),
                )
                KindPill(kindLabel(group.kind))
            }
        }
    }
}

@Composable
private fun DmRow(thread: Models.DmThread, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        PersonAvatarMark(name = thread.peerName, online = isRecentlyActive(thread.peerLastSeenMillis))
        Column(modifier = Modifier.weight(1f)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (!thread.peerMood.isNullOrBlank()) {
                        Text(thread.peerMood + " ", fontSize = 14.sp)
                    }
                    Text(thread.peerName, fontWeight = FontWeight.Bold, maxLines = 1)
                    if (thread.peerVerified) {
                        Spacer(Modifier.size(4.dp))
                        VerifiedBadgeIcon()
                    }
                }
                Text(
                    formatListDay(thread.lastAtMillis),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (thread.unreadCount > 0) FontWeight.Bold else FontWeight.Normal,
                    color = if (thread.unreadCount > 0) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f)
                    },
                )
            }
            if (thread.campusLine.isNotBlank()) {
                Text(thread.campusLine, style = MaterialTheme.typography.labelSmall, color = SduBrand, maxLines = 1)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    thread.lastBody,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = if (thread.unreadCount > 0) FontWeight.Medium else FontWeight.Normal,
                    color = if (thread.unreadCount > 0) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    },
                    maxLines = 1,
                    modifier = Modifier.weight(1f),
                )
                if (thread.unreadCount > 0) {
                    Text(
                        text = thread.unreadCount.toString(),
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(MaterialTheme.colorScheme.primary)
                            .padding(horizontal = 6.dp, vertical = 1.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

@Composable
private fun PeopleRow(student: Models.Student, onMessage: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        PersonAvatarMark(name = student.displayName, online = isRecentlyActive(student.lastSeenMillis))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (!student.mood.isNullOrBlank()) Text(student.mood + " ")
                Text(student.displayName, fontWeight = FontWeight.Bold)
                if (student.verified) {
                    Spacer(Modifier.size(4.dp))
                    VerifiedBadgeIcon()
                }
            }
            Text("@${student.username}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f))
            Text(student.campusLine(), style = MaterialTheme.typography.labelSmall, color = SduBrand, maxLines = 1)
        }
        Text(
            text = "Message",
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .clickable(onClick = onMessage)
                .padding(horizontal = 14.dp, vertical = 8.dp),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}
