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
import com.ng.empiretechlabs.sduconnect.ui.theme.SduBrand

@Composable
fun LoginScreen(
    repository: DemoRepository,
    onLoggedIn: (Models.SessionUser) -> Unit,
    onRegister: () -> Unit,
) {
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
        Text("SDU Connect", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            "Welcome back",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
        )

        Spacer(Modifier.height(40.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            AuthField(
                value = email,
                onValueChange = { email = it },
                placeholder = "you@gmail.com",
                keyboardType = KeyboardType.Email,
            )
            AuthField(
                value = password,
                onValueChange = { password = it },
                placeholder = "Password",
                isPassword = true,
                keyboardType = KeyboardType.Password,
            )
            Text(
                text = "Forgot password?",
                color = SduBrand,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.End),
            )
            if (error != null) {
                Text(error!!, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            PrimaryPillButton(
                text = if (loading) "Logging in…" else "Login",
                enabled = !loading,
                onClick = {
                    loading = true
                    error = null
                    try {
                        onLoggedIn(repository.login(email, password))
                    } catch (e: IllegalArgumentException) {
                        error = e.message
                    } finally {
                        loading = false
                    }
                },
            )
        }

        Spacer(Modifier.height(32.dp))
        Text(
            "Demo mode — any Gmail + password works offline",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f),
        )
        Spacer(Modifier.height(24.dp))
        Row {
            Text(
                "Don't have an account? ",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
            )
            BrandTextButton("Sign Up", onClick = onRegister)
        }
    }
}
