package com.mera.ui.ui

import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import com.mera.ui.theme.MeraCreamBackground
import com.mera.ui.theme.MeraMutedText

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