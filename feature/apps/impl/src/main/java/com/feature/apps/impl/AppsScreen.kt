package com.feature.apps.impl

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
fun AppsScreen() {
    val items = remember {
        listOf( // TODO(change app icons)
            MockAppItem("tiktok", "TikTok", "Короткие видео", Icons.Outlined.Info, true),
            MockAppItem("shorts", "YouTube Shorts", "Короткие видео", Icons.Outlined.Info, true),
            MockAppItem("insta", "Instagram", "Reels и лента", Icons.Outlined.Info, true),
            MockAppItem("vk", "VK", "VK клипы и лента", Icons.Outlined.Info, false),
            MockAppItem("reddit", "Reddit", "Лента", Icons.Outlined.Info, false)
        )
    }
    val selectedIds = remember {
        mutableStateListOf<String>().apply {
            addAll(items.filter { it.initiallySelected }.map { it.id })
        }
    }
    var query by remember { mutableStateOf("") }

    val filtered = items.filter {
        query.isBlank() ||
                it.title.contains(query, ignoreCase = true) ||
                it.category.contains(query, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MeraCreamBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Приложения",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Medium,
            color = MeraDarkText
        )

        Text(
            text = "Выберите, где нужна Мера. Остальные приложения останутся без изменений.",
            style = MaterialTheme.typography.bodyMedium,
            color = MeraMutedText
        )

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Найти приложение", color = MeraMutedText) },
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null, tint = MeraMutedText) },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MeraSageCard.copy(alpha = 0.6f),
                unfocusedContainerColor = MeraSageCard.copy(alpha = 0.6f),
                focusedBorderColor = MeraForestGreen,
                unfocusedBorderColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "На устройстве",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MeraDarkText
            )
            Text(
                text = "Выбрано ${selectedIds.size} из ${items.size}",
                style = MaterialTheme.typography.bodyMedium,
                color = MeraMutedText
            )
        }

        filtered.forEach { app ->
            val isSelected = app.id in selectedIds
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MeraWhiteCard,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (isSelected) MeraForestGreen.copy(alpha = 0.45f) else MeraOutline
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        if (isSelected) selectedIds.remove(app.id) else selectedIds.add(app.id)
                    }
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MeraSageCard.copy(alpha = 0.75f),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = app.icon,
                            contentDescription = null,
                            tint = MeraDarkText,
                            modifier = Modifier.padding(11.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = app.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MeraDarkText
                        )
                        Text(
                            text = app.category,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MeraMutedText
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isSelected) MeraForestGreen else Color.Transparent,
                        border = BorderStroke(
                            width = 1.5.dp,
                            color = if (isSelected) MeraForestGreen else MeraOutline
                        ),
                        modifier = Modifier.size(24.dp)
                    ) {
                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Outlined.Check,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.padding(4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}