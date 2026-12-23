package com.mera.feature.analytics.impl

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mera.common.theme.MeraCreamBackground
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraWhiteCard
import com.mera.model.analytics.AnalyticsRange

@Composable
fun RangeSegmentedControl(
    selected: AnalyticsRange,
    onSelect: (AnalyticsRange) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MeraCreamBackground
    ) {
        Row(modifier = Modifier.padding(3.dp)) {
            AnalyticsRange.entries.forEach { range ->
                val isSelected = range == selected
                Surface(
                    shape = RoundedCornerShape(15.dp),
                    color = if (isSelected) MeraWhiteCard else Color.Transparent,
                    shadowElevation = if (isSelected) 1.dp else 0.dp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(15.dp))
                        .clickable { onSelect(range) }
                ) {
                    Text(
                        text = range.label,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (isSelected) MeraForestGreen else MeraMutedText,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}