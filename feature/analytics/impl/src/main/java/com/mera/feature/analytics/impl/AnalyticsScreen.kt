package com.mera.feature.analytics.impl

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mera.common.formatDurationRu
import com.mera.common.theme.MeraCreamBackground
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraOutline
import com.mera.common.theme.MeraSageCard
import com.mera.common.theme.MeraWhiteCard
import com.mera.feature.analytics.api.AnalyticsUiState
import com.mera.model.analytics.AnalyticsRange

@Composable
fun AnalyticsScreen(
    state: AnalyticsUiState,
    onSelectRange: (AnalyticsRange) -> Unit,
    modifier: Modifier = Modifier
) {
    val summary = state.summary

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MeraCreamBackground),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Ваше внимание",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontFamily = FontFamily.Serif,
                    fontSize = 32.sp,
                    color = MeraForestGreen
                ),
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { /* TODO: открыть выбор дат */ }
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        text = if (state.range == AnalyticsRange.WEEK) "Последние 7 дней" else "Сегодня",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MeraDarkText
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Outlined.KeyboardArrowDown,
                        contentDescription = null,
                        tint = MeraForestGreen,
                        modifier = Modifier.size(18.dp)
                    )
                }

                RangeSegmentedControl(
                    selected = state.range,
                    onSelect = onSelectRange
                )
            }
        }

        item {
            MainUsageCard(
                summary = summary,
                previousPeriodLabel = if (summary.totalDurationMs > 0L) "прошлая неделя: —" else "пока нет данных за прошлый период"
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricSageCard(
                    title = "Индекс сессий",
                    value = "${summary.sessionsCount}",
                    subtitle = if (summary.sessionsCount == 0) {
                        "Сессий пока нет."
                    } else {
                        "Отказов на паузе: ${summary.canceledCount}"
                    },
                    modifier = Modifier.weight(1f)
                )
                MetricSageCard(
                    title = "Отказы",
                    value = "${summary.canceledCount}",
                    subtitle = "Столько раз вы закрыли приложение на паузе.",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "По приложениям",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MeraDarkText
                )
                Text(
                    text = "Всего ${formatDurationRu(summary.totalDurationMs)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MeraMutedText
                )
            }
        }

        item {
            if (summary.byApp.isEmpty()) {
                Text(
                    text = "Пока нет завершённых сессий. Выберите приложения и откройте одно из них.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MeraMutedText,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    val total = summary.totalDurationMs.coerceAtLeast(1L).toFloat()
                    summary.byApp.forEach { app ->
                        AppUsageRow(
                            app = app,
                            progress = (app.totalDurationMs.toFloat() / total).coerceIn(0f, 1f)
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = "Показатели рассчитаны только для выбранных приложений.",
                style = MaterialTheme.typography.bodySmall,
                color = MeraMutedText,
                modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
            )
        }
    }
}