package com.feature.mechanics.impl

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraOutline

@Composable
fun StepperRow(
    label: String,
    valueText: String,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MeraMutedText
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "−",
                style = MaterialTheme.typography.titleLarge,
                color = MeraMutedText,
                modifier = Modifier
                    .clickable(onClick = onDecrement)
                    .padding(horizontal = 4.dp)
            )
            Text(
                text = valueText,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = MeraDarkText
            )
            Text(
                text = "+",
                style = MaterialTheme.typography.titleLarge,
                color = MeraMutedText,
                modifier = Modifier
                    .clickable(onClick = onIncrement)
                    .padding(horizontal = 4.dp)
            )
        }
    }
}

@Composable
fun MeraSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = SwitchDefaults.colors(
            checkedThumbColor = Color.White,
            checkedTrackColor = MeraForestGreen,
            uncheckedThumbColor = Color.White,
            uncheckedTrackColor = MeraOutline,
            uncheckedBorderColor = Color.Transparent
        )
    )
}