package com.ng.empiretechlabs.sduconnect.ui.setup

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ng.empiretechlabs.sduconnect.data.DemoData
import com.ng.empiretechlabs.sduconnect.data.DemoRepository
import com.ng.empiretechlabs.sduconnect.data.Models
import com.ng.empiretechlabs.sduconnect.ui.components.AuthField
import com.ng.empiretechlabs.sduconnect.ui.components.PrimaryPillButton

@Composable
fun SetupScreen(
    repository: DemoRepository,
    user: Models.SessionUser,
    onComplete: (Models.SessionUser) -> Unit,
) {
    var displayName by remember { mutableStateOf(user.displayName) }
    var bio by remember { mutableStateOf(user.bio ?: "") }
    var facultyId by remember { mutableIntStateOf(if (user.facultyId == 0) 5 else user.facultyId) }
    var departmentId by remember {
        mutableIntStateOf(if (user.departmentId == 0) 10 else user.departmentId)
    }
    var level by remember { mutableStateOf(user.levelCode.ifEmpty { "200" }) }
    var error by remember { mutableStateOf<String?>(null) }

    val faculties = remember { repository.getFaculties() }
    val departments = remember(facultyId) { repository.departmentsForFaculty(facultyId) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("Your SDU profile", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(
            "Add faculty, department, and level so classmates recognize you.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f),
        )

        Spacer(Modifier.height(8.dp))
        AuthField(value = displayName, onValueChange = { displayName = it }, placeholder = "Display name")
        AuthField(value = bio, onValueChange = { bio = it }, placeholder = "Short bio (optional)")

        SimpleDropdown(
            label = "Faculty",
            selected = faculties.firstOrNull { it.id == facultyId }?.name.orEmpty(),
            options = faculties.map { it.name },
            onSelect = { name ->
                val f = faculties.first { it.name == name }
                facultyId = f.id
                departmentId = repository.departmentsForFaculty(f.id).firstOrNull()?.id ?: 0
            },
        )
        SimpleDropdown(
            label = "Department",
            selected = departments.firstOrNull { it.id == departmentId }?.name.orEmpty(),
            options = departments.map { it.name },
            onSelect = { name ->
                departmentId = departments.first { it.name == name }.id
            },
        )
        SimpleDropdown(
            label = "Level",
            selected = "${level}L",
            options = DemoData.LEVELS.map { "${it}L" },
            onSelect = { label -> level = label.removeSuffix("L") },
        )

        if (error != null) {
            Text(error!!, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(Modifier.height(8.dp))
        PrimaryPillButton(
            text = "Continue to campus",
            onClick = {
                if (displayName.isBlank() || facultyId == 0 || departmentId == 0 || level.isBlank()) {
                    error = "Complete faculty, department, and level"
                    return@PrimaryPillButton
                }
                onComplete(user.withProfile(facultyId, departmentId, level, displayName.trim(), bio.trim()))
            },
        )
    }
}

@Composable
private fun SimpleDropdown(
    label: String,
    selected: String,
    options: List<String>,
    onSelect: (String) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true },
            enabled = false,
            colors = OutlinedTextFieldDefaults.colors(
                disabledTextColor = MaterialTheme.colorScheme.onSurface,
                disabledBorderColor = MaterialTheme.colorScheme.outline,
                disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            ),
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    },
                )
            }
        }
    }
}
