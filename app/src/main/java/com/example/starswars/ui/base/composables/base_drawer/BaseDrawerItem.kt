package com.example.starswars.ui.base.composables.base_drawer

import androidx.compose.ui.graphics.vector.ImageVector

class BaseDrawerItem (
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
    ) {}