package com.mera.common.ui

import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import com.mera.common.theme.MeraCreamBackground
import com.mera.common.theme.MeraMutedText

@Composable
fun MeraSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = SwitchDefaults.colors(
            uncheckedBorderColor = MeraMutedText,
            uncheckedTrackColor = MeraCreamBackground,
            uncheckedThumbColor = MeraMutedText
        )
    )
}