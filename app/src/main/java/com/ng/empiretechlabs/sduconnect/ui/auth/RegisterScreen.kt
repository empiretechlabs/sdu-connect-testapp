package com.ng.empiretechlabs.sduconnect.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ng.empiretechlabs.sduconnect.data.DemoRepository
import com.ng.empiretechlabs.sduconnect.data.Models
import com.ng.empiretechlabs.sduconnect.ui.components.AuthField
import com.ng.empiretechlabs.sduconnect.ui.components.BrandTextButton
import com.ng.empiretechlabs.sduconnect.ui.components.PrimaryPillButton
import com.ng.empiretechlabs.sduconnect.ui.components.SduLogo

@Composable
fun RegisterScreen(
    repository: DemoRepository,
    onRegistered: (Models.SessionUser) -> Unit,
    onLogin: () -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SduLogo(size = 64.dp)
        Spacer(Modifier.height(12.dp))
        Text("Create account", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            "Gmail + password — demo skips email codes",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
        )

        Spacer(Modifier.height(36.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AuthField(value = name, onValueChange = { name = it }, placeholder = "Display name")
            AuthField(
                value = email,
                onValueChange = { email = it },
                placeholder = "you@gmail.com",
                keyboardType = KeyboardType.Email,
            )
            AuthField(
                value = password,
                onValueChange = { password = it },
                placeholder = "Password (6+ characters)",
                isPassword = true,
                keyboardType = KeyboardType.Password,
            )
            if (error != null) {
                Text(error!!, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            PrimaryPillButton(
                text = if (loading) "Creating…" else "Sign Up",
                enabled = !loading,
                onClick = {
                    loading = true
                    error = null
                    try {
                        onRegistered(repository.register(email, password, name))
                    } catch (e: IllegalArgumentException) {
                        error = e.message
                    } finally {
                        loading = false
                    }
                },
            )
        }

        Spacer(Modifier.height(28.dp))
        Row {
            Text(
                "Already have an account? ",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
            )
            BrandTextButton("Login", onClick = onLogin)
        }
    }
}
