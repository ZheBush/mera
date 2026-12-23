package com.mera.feature.analytics.impl

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mera.common.formatDurationRu
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraSageCard
import com.mera.common.theme.MeraWhiteCard
import com.mera.model.analytics.AnalyticsSummary

@Composable
fun MainUsageCard(
    summary: AnalyticsSummary,
    previousPeriodLabel: String
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MeraWhiteCard,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = "В выбранных приложениях",
                        style = MaterialTheme.typography.bodySmall,
                        color = MeraMutedText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = formatDurationRu(summary.totalDurationMs),
                        style = MaterialTheme.typography.displaySmall.copy(
                            fontFamily = FontFamily.Serif,
                            fontSize = 34.sp,
                            color = MeraDarkText
                        )
                    )
                }

                if (summary.canceledCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MeraSageCard
                    ) {
                        Text(
                            text = "−${summary.canceledCount} вх.",
                            style = MaterialTheme.typography.labelMedium,
                            color = MeraForestGreen,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            DailyBarChart(
                dailyTotalsMs = summary.dailyTotalsMs,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Минуты в день · $previousPeriodLabel",
                style = MaterialTheme.typography.bodySmall,
                color = MeraMutedText
            )
        }
    }
}