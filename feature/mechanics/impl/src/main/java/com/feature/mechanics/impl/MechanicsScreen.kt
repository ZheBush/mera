package com.feature.mechanics.impl

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.feature.mechanics.api.MechanicsUiState
import com.mera.common.theme.MeraCreamBackground
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraSageCard

@Composable
fun MechanicsScreen(
    state: MechanicsUiState,
    onTogglePauseBeforeOpen: (Boolean) -> Unit,
    onChangePauseDuration: (Int) -> Unit,
    onToggleStopwatch: (Boolean) -> Unit,
    onToggleGrayscale: (Boolean) -> Unit,
    onToggleFeedPause: (Boolean) -> Unit,
    onChangeVideosBetweenPauses: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MeraCreamBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Механики",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Medium,
            color = MeraDarkText
        )

        Text(
            text = "Выберите нужные механики — они работают независимо.",
            style = MaterialTheme.typography.bodyMedium,
            color = MeraMutedText
        )

        MechanicCard(
            icon = Icons.Outlined.Info, // TODO(change icon)
            title = "Пауза перед открытием",
            subtitle = "Перед входом появляется пауза и кнопка «Отменить».",
            checked = state.config.isInterceptorEnabled,
            onCheckedChange = onTogglePauseBeforeOpen,
            footer = {
                StepperRow(
                    label = "Длительность паузы",
                    valueText = "${state.config.interceptorDuration} сек",
                    onDecrement = { onChangePauseDuration(-1) },
                    onIncrement = { onChangePauseDuration(1) }
                )
            }
        )

        MechanicCard(
            icon = Icons.Outlined.Info, // TODO(change icon)
            title = "Секундомер",
            subtitle = "Время показывается в шторке уведомлений.",
            checked = state.config.isTimerEnabled,
            onCheckedChange = onToggleStopwatch,
            footer = {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MeraSageCard.copy(alpha = 0.75f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info, // TODO(change icon)
                            contentDescription = null,
                            tint = MeraForestGreen,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Мера · сейчас",
                                style = MaterialTheme.typography.labelSmall,
                                color = MeraMutedText
                            )
                            Text(
                                text = state.activeStopwatchLabel,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MeraDarkText
                            )
                        }
                        Icon(
                            imageVector = Icons.Outlined.KeyboardArrowDown,
                            contentDescription = null,
                            tint = MeraMutedText
                        )
                    }
                }
            }
        )

        MechanicCard(
            icon = Icons.Outlined.Info, // TODO(change icon)
            title = "Чёрно-белый режим",
            subtitle = "Приложение показывается без цвета.",
            checked = state.config.isGrayscaleEnabled,
            onCheckedChange = onToggleGrayscale
        )

        MechanicCard(
            icon = Icons.Outlined.Info, // TODO(change icon)
            title = "Пауза в ленте",
            subtitle = "После коротких видео лента ждёт вашего решения.",
            checked = false,
            onCheckedChange = onToggleFeedPause,
            footer = {
                StepperRow(
                    label = "Видео между паузами",
                    valueText = "Функция находится в разработке",
                    onDecrement = { onChangeVideosBetweenPauses(-1) },
                    onIncrement = { onChangeVideosBetweenPauses(1) }
                )
            }
        )
    }
}