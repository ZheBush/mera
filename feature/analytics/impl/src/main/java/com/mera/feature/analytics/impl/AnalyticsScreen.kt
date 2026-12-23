package com.mera.feature.analytics.impl

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import com.mera.common.formatDurationRu
import com.mera.ui.theme.MeraCreamBackground
import com.mera.ui.theme.MeraDarkText
import com.mera.ui.theme.MeraForestGreen
import com.mera.ui.theme.MeraMutedText
import com.mera.feature.analytics.api.AnalyticsUiState
import com.mera.ui.R
import java.time.LocalDate

@Composable
fun AnalyticsScreen(
    state: AnalyticsUiState,
    modifier: Modifier = Modifier
) {
    val summary = state.summary
    val today = LocalDate.now()
    val weekDays = (6L downTo 0L).map { offset -> today.minusDays(offset).toEpochDay() }
    val totalsByDay = summary.dailyTotalsMs.toMap()
    val weeklyDailyTotals = weekDays.map { day -> day to (totalsByDay[day] ?: 0L) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MeraCreamBackground),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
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
                    text = "аналитика",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Medium,
                    color = MeraDarkText
                )
            }
        }

        item {
            MainUsageCard(
                summary = summary.copy(dailyTotalsMs = weeklyDailyTotals),
                previousPeriodLabel = if (summary.totalDurationMs > 0L) {
                    "прошлая неделя: —"
                } else {
                    "пока нет данных за прошлый период"
                }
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