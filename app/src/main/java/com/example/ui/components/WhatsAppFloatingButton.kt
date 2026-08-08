package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BssWhatsAppGreen

@Composable
fun WhatsAppFloatingButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ExtendedFloatingActionButton(
        onClick = onClick,
        containerColor = BssWhatsAppGreen,
        contentColor = Color.White,
        shape = CircleShape,
        elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 6.dp),
        icon = {
            Icon(
                imageVector = Icons.Default.Chat,
                contentDescription = "WhatsApp Contact",
                modifier = Modifier.size(20.dp)
            )
        },
        text = {
            Text(
                text = "WhatsApp",
                fontSize = 13.sp,
                fontWeight = FontWeight.ExtraBold
            )
        },
        modifier = modifier.testTag("floating_whatsapp_button")
    )
}
