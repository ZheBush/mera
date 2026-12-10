package com.mera.feature.interceptor

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mera.common.theme.MeraCreamBackground
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraOutline
import com.mera.common.theme.MeraSageCard
import com.mera.common.theme.MeraWhiteCard
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun InterceptorScreen(
    appName: String,
    triggerKey: Int = 0,
    totalSeconds: Int = 10,
    onCancelClick: () -> Unit,
    onAllowClick: () -> Unit
) {
    val safeTotal = totalSeconds.coerceAtLeast(1)
    var remainingSeconds by remember(appName, safeTotal, triggerKey) {
        mutableIntStateOf(safeTotal)
    }

    LaunchedEffect(appName, safeTotal, triggerKey) {
        remainingSeconds = safeTotal
        while (remainingSeconds > 0) {
            delay(1_000L)
            remainingSeconds--
        }
        onAllowClick()
    }

    val targetProgress = remainingSeconds.toFloat() / safeTotal.toFloat()
    val progress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(durationMillis = 1000, easing = LinearEasing),
        label = "interceptorProgress"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MeraCreamBackground)
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Info, // TODO(change icon)
                contentDescription = null,
                tint = MeraForestGreen,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "мера",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium,
                color = MeraDarkText
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MeraWhiteCard,
            shadowElevation = 1.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info, // TODO(change icon)
                    contentDescription = null,
                    tint = MeraDarkText,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = appName,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MeraDarkText
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Сначала пауза.\nПотом решение.",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Medium,
            color = MeraDarkText,
            textAlign = TextAlign.Center,
            lineHeight = 36.sp
        )

        Spacer(modifier = Modifier.height(36.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(196.dp)
        ) {
            CircularProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxSize(),
                color = MeraForestGreen,
                trackColor = MeraOutline,
                strokeWidth = 8.dp
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = remainingSeconds.toString(),
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Normal,
                    color = MeraDarkText
                )
                Text(
                    text = "секунд",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MeraMutedText
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onCancelClick,
            shape = RoundedCornerShape(28.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MeraForestGreen,
                contentColor = MeraWhiteCard
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Отменить открытие",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MeraSageCard.copy(alpha = 0.7f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info, // TODO(change icon)
                    contentDescription = null,
                    tint = MeraMutedText,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Через $remainingSeconds секунд $appName откроется автоматически, если вы не отмените открытие.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MeraMutedText
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Эту паузу показывает Мера, а не $appName.",
            style = MaterialTheme.typography.bodySmall,
            color = MeraMutedText.copy(alpha = 0.8f),
            textAlign = TextAlign.Center
        )
    }
}