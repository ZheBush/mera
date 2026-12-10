package com.mera.feature.analytics.impl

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mera.common.theme.MeraCreamBackground
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraOutline
import com.mera.common.theme.MeraSageCard
import com.mera.common.theme.MeraWhiteCard

@Composable
fun AnalyticsScreen() {
    val dailyMinutes = listOf(
        "Пн" to 42,
        "Вт" to 38,
        "Ср" to 45,
        "Чт" to 31,
        "Пт" to 36,
        "Сб" to 34,
        "Вс" to 26
    )
    val maxMinutes = 45f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MeraCreamBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Ваше внимание",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Medium,
            color = MeraDarkText
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "19–25 октября  ⌄",
                style = MaterialTheme.typography.bodyMedium,
                color = MeraDarkText
            )
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MeraSageCard.copy(alpha = 0.6f)
            ) {
                Row(modifier = Modifier.padding(3.dp)) {
                    Surface(
                        shape = RoundedCornerShape(13.dp),
                        color = MeraWhiteCard
                    ) {
                        Text(
                            text = "Неделя",
                            style = MaterialTheme.typography.labelLarge,
                            color = MeraDarkText,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                    Text(
                        text = "Месяц",
                        style = MaterialTheme.typography.labelLarge,
                        color = MeraMutedText,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MeraWhiteCard,
            border = BorderStroke(1.dp, MeraOutline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column {
                        Text(
                            text = "В выбранных приложениях",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MeraMutedText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "4 ч 12 мин",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Normal,
                            color = MeraDarkText
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MeraSageCard
                    ) {
                        Text(
                            text = "−24%",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MeraForestGreen,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    dailyMinutes.forEachIndexed { index, (day, mins) ->
                        val isLast = index == dailyMinutes.lastIndex
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = mins.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MeraMutedText
                            )
                            val barHeight = (mins / maxMinutes * 72f).dp
                            Box(
                                modifier = Modifier
                                    .width(28.dp)
                                    .height(barHeight)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isLast) MeraForestGreen else MeraSageCard)
                            )
                            Text(
                                text = day,
                                style = MaterialTheme.typography.labelSmall,
                                color = MeraMutedText
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Минуты в день · прошлая неделя: 5 ч 30 мин",
                    style = MaterialTheme.typography.bodySmall,
                    color = MeraMutedText
                )
            }
        }

        // Две карточки метрик
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MeraSageCard,
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Индекс сессий",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MeraDarkText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "76 %",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MeraDarkText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "42 входа вместо 55. Прошлая неделя = 100.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MeraMutedText
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MeraSageCard,
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Сэкономлено",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MeraDarkText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "~ 1 ч 18 м",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MeraDarkText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Вы сэкономили больше, чем неделей ранее.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MeraMutedText
                    )
                }
            }
        }

        // Разбивка по приложениям
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MeraWhiteCard,
            border = BorderStroke(1.dp, MeraOutline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "По приложениям",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MeraDarkText
                    )
                    Text(
                        text = "Всего 4 ч 12 мин",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MeraMutedText
                    )
                }

                AppBreakdownRow("TikTok", "2 ч 06 мин", 0.50f)
                AppBreakdownRow("YouTube Shorts", "1 ч 24 мин", 0.33f)
                AppBreakdownRow("Instagram Reels", "42 мин", 0.17f)
            }
        }

        Text(
            text = "Показатели рассчитаны только для выбранных приложений. Сравнение — с 12–18 октября.",
            style = MaterialTheme.typography.bodySmall,
            color = MeraMutedText
        )
    }
}