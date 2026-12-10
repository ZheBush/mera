package com.feature.apps.impl

import androidx.compose.ui.graphics.vector.ImageVector

data class MockAppItem(
    val id: String,
    val title: String,
    val category: String,
    val icon: ImageVector,
    val initiallySelected: Boolean
)