package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

data class CategoryItemInfo(
    val name: String,
    val icon: ImageVector,
    val emoji: String,
    val description: String
)

val CATEGORY_ITEMS = listOf(
    CategoryItemInfo(
        name = "Fire Fighting Equipment",
        icon = Icons.Default.LocalFireDepartment,
        emoji = "🔥",
        description = "Extinguishers, Hose Reels, Blankets & Hydrants"
    ),
    CategoryItemInfo(
        name = "Fire Alarm & Detection Systems",
        icon = Icons.Default.NotificationsActive,
        emoji = "🚨",
        description = "Smoke Detectors, Control Panels & Break Glass"
    ),
    CategoryItemInfo(
        name = "PPE & Safety Gear",
        icon = Icons.Default.Shield,
        emoji = "🦺",
        description = "Helmets, Gloves, Safety Vests & Harnesses"
    ),
    CategoryItemInfo(
        name = "Road Safety Products",
        icon = Icons.Default.Traffic,
        emoji = "🚧",
        description = "Traffic Cones, Convex Mirrors & Speed Humps"
    ),
    CategoryItemInfo(
        name = "Industrial Safety Equipment",
        icon = Icons.Default.PrecisionManufacturing,
        emoji = "🏭",
        description = "Emergency Eyewash, Gas Monitors & Heat Suits"
    )
)

@Composable
fun CategoryCard(
    categoryInfo: CategoryItemInfo,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BssCardLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .testTag("category_card_${categoryInfo.name.replace(" ", "_")}")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Icon Badge
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(BssRedPrimary, BssRedDark)
                        )
                    )
            ) {
                Text(
                    text = categoryInfo.emoji,
                    fontSize = 24.sp
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = categoryInfo.name,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    ),
                    color = BssTextDark
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = categoryInfo.description,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.sp,
                        color = BssTextMuted
                    )
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = BssRedPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
