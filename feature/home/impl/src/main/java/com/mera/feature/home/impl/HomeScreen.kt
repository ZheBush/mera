package com.mera.feature.home.impl

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mera.common.theme.MeraCreamBackground
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraOutline
import com.mera.common.theme.MeraSageCard
import com.mera.common.theme.MeraWhiteCard

@Composable
fun HomeScreen(
    isEnabled: Boolean,
    monitoredAppsCount: Int,
    onToggleEnabled: (Boolean) -> Unit,
    onOpenMethodsInfo: () -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onOpenOverlaySettings: () -> Unit,
    onOpenAppDetailsSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MeraCreamBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Info, // TODO(add app icon)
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

        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MeraWhiteCard,
            border = BorderStroke(1.dp, MeraOutline),
            modifier = Modifier.fillMaxWidth().background(MeraCreamBackground)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(if (isEnabled) MeraForestGreen else MeraMutedText)
                    )
                    Text(
                        text = if (isEnabled) "МЕРА ВКЛЮЧЕНА" else "МЕРА ВЫКЛЮЧЕНА",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MeraMutedText
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                PowerSwitch(
                    checked = isEnabled,
                    onCheckedChange = onToggleEnabled
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = if (isEnabled) "Работает в фоне" else "Нажмите для запуска",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium,
                    color = MeraDarkText
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isEnabled) {
                        "Выбранные механики действуют в $monitoredAppsCount приложениях. Нажмите, чтобы выключить."
                    } else {
                        "Контроль на паузе. Включите, чтобы применять механики в выбранных приложениях."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MeraMutedText,
                    textAlign = TextAlign.Center
                )
            }
        }

        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MeraWhiteCard,
            border = BorderStroke(1.dp, MeraOutline),
            modifier = Modifier.fillMaxWidth().background(MeraCreamBackground)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = MeraDarkText,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Выдайте права:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MeraDarkText
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedButton(
                    onClick = onOpenAccessibilitySettings,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MeraForestGreen.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Включить Accessibility Service")
                }

                Spacer(modifier = Modifier.height(4.dp))

                OutlinedButton(
                    onClick = onOpenOverlaySettings,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MeraForestGreen.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Разрешить оверлеи (Экран отмены)")
                }

                Spacer(modifier = Modifier.height(4.dp))

                OutlinedButton(
                    onClick = onOpenAppDetailsSettings,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MeraForestGreen.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Настройки уведомлений и батареи")
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MeraWhiteCard,
            border = BorderStroke(1.dp, MeraOutline),
            modifier = Modifier.fillMaxWidth().background(MeraCreamBackground)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = MeraDarkText,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Важно",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MeraDarkText
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Мы никак не ограничиваем использование приложений. Мы влияем на механизмы, вызывающие привыкание, используя методы с доказанной эффективностью.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MeraMutedText
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedButton(
                    onClick = onOpenMethodsInfo,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MeraForestGreen.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Подробнее о методах",
                        color = MeraDarkText,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}