package com.mera.feature.analytics.impl

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraSageCard
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun DailyBarChart(
    dailyTotalsMs: List<Pair<Long, Long>>,
    modifier: Modifier = Modifier
) {
    if (dailyTotalsMs.isEmpty()) return

    val maxMinutes = dailyTotalsMs
        .maxOfOrNull { it.second / 60_000L }
        ?.coerceAtLeast(1L) ?: 1L

    Row(
        modifier = modifier.height(128.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        dailyTotalsMs.forEachIndexed { index, (epochDay, durationMs) ->
            val minutes = durationMs / 60_000L
            val fraction = (minutes.toFloat() / maxMinutes.toFloat()).coerceIn(0.08f, 1f)
            val isToday = index == dailyTotalsMs.lastIndex
            val dayLabel = LocalDate.ofEpochDay(epochDay)
                .dayOfWeek
                .getDisplayName(TextStyle.SHORT, Locale("ru"))
                .replaceFirstChar { it.uppercaseChar() }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = minutes.toString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MeraMutedText
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height((76f * fraction).dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isToday) MeraForestGreen else MeraSageCard)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = dayLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isToday) MeraDarkText else MeraMutedText,
                    fontWeight = if (isToday) FontWeight.SemiBold else FontWeight.Normal
                )
            }
        }
    }
}