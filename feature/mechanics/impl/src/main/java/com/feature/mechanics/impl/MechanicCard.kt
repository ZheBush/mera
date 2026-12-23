package com.feature.mechanics.impl

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mera.ui.theme.MeraCreamBackground
import com.mera.ui.theme.MeraDarkText
import com.mera.ui.theme.MeraMutedText
import com.mera.ui.theme.MeraOutline
import com.mera.ui.theme.MeraWhiteCard
import com.mera.ui.ui.MeraSwitch

@Composable
fun MechanicCard(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    footer: (@Composable () -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MeraWhiteCard,
        border = BorderStroke(1.dp, MeraOutline),
        modifier = Modifier.fillMaxWidth().background(MeraCreamBackground)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MeraDarkText,
                    modifier = Modifier.weight(1f)
                )
                MeraSwitch(checked = checked, onCheckedChange = onCheckedChange)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MeraMutedText
            )

            if (footer != null) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    color = MeraOutline
                )
                footer()
            }
        }
    }
}