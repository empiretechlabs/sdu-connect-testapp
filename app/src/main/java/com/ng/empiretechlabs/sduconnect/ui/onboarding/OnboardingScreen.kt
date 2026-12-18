package com.ng.empiretechlabs.sduconnect.ui.onboarding

import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ng.empiretechlabs.sduconnect.ui.components.BrandTextButton
import com.ng.empiretechlabs.sduconnect.ui.components.PrimaryPillButton
import com.ng.empiretechlabs.sduconnect.ui.theme.SduPrimary

private data class OnboardingStep(
    val title: String,
    val body: String,
    val cta: String,
    val artLabel: String,
)

private val steps = listOf(
    OnboardingStep(
        title = "Classmates on campus",
        body = "Open the map to see students around Southern Delta University and start a chat with people nearby.",
        cta = "Continue",
        artLabel = "Campus map",
    ),
    OnboardingStep(
        title = "Faculty & department chats",
        body = "Message your faculty channel and level groups — text, voice notes, photos, and replies in one place.",
        cta = "Next",
        artLabel = "Group chats",
    ),
    OnboardingStep(
        title = "Made for SDU",
        body = "Campus updates behind the bell, admin-verified classmates, and conversations that stay school-focused.",
        cta = "Continue",
        artLabel = "Campus updates",
    ),
    OnboardingStep(
        title = "Your SDU profile",
        body = "Add a clear photo plus your faculty, department, and level so classmates recognize you.",
        cta = "Continue",
        artLabel = "Profile",
    ),
    OnboardingStep(
        title = "Join SDU Connect",
        body = "Create an account with your Gmail, verify your email, and head straight to the dashboard.",
        cta = "Get Started",
        artLabel = "Welcome",
    ),
)

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
    onLogin: () -> Unit,
) {
    var step by remember { mutableIntStateOf(0) }
    val current = steps[step]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(SduPrimary.copy(alpha = 0.30f), Color.Transparent),
                    ),
                ),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = current.artLabel,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Southern Delta University",
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            Text(
                text = current.title,
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                fontSize = 30.sp,
                lineHeight = 34.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = current.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                textAlign = TextAlign.Center,
            )

            Spacer(Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                steps.indices.forEach { i ->
                    val active = i == step
                    val color by animateColorAsState(
                        if (active) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.20f),
                        label = "dot",
                    )
                    Box(
                        modifier = Modifier
                            .width(if (active) 32.dp else 16.dp)
                            .height(3.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(color)
                            .clickable { step = i },
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            PrimaryPillButton(
                text = current.cta,
                onClick = {
                    if (step < steps.lastIndex) step++ else onFinished()
                },
            )

            Spacer(Modifier.height(16.dp))

            Row {
                Text(
                    text = "Already have an account? ",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f),
                )
                BrandTextButton(text = "Login", onClick = onLogin)
            }
        }
    }
}
