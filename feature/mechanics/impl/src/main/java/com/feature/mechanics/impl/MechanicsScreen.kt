package com.feature.mechanics.impl

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.feature.mechanics.api.MechanicsUiState
import com.mera.ui.R
import com.mera.ui.theme.MeraCreamBackground
import com.mera.ui.theme.MeraDarkText
import com.mera.ui.theme.MeraForestGreen
import com.mera.ui.theme.MeraMutedText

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
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.main_icon),
                contentDescription = "Мера",
                tint = MeraForestGreen,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "механики",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium,
                color = MeraDarkText
            )
        }

        Text(
            text = "Выберите нужные механики — они работают независимо.",
            style = MaterialTheme.typography.bodyMedium,
            color = MeraMutedText
        )

        MechanicCard(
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
            title = "Секундомер",
            subtitle = "Время показывается в шторке уведомлений.",
            checked = state.config.isTimerEnabled,
            onCheckedChange = onToggleStopwatch,
        )

        MechanicCard(
            title = "Чёрно-белый режим",
            subtitle = "Приложение показывается без цвета.",
            checked = state.config.isGrayscaleEnabled,
            onCheckedChange = onToggleGrayscale
        )

        MechanicCard(
            title = "Пауза в ленте",
            subtitle = "Функция находится в разработке",
            checked = false,
            onCheckedChange = onToggleFeedPause,
        )
    }
}