package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CategoryCard
import com.example.ui.components.CATEGORY_ITEMS
import com.example.ui.theme.BssBgLight
import com.example.ui.theme.BssTextDark
import com.example.ui.theme.BssTextMuted

@Composable
fun CategoriesScreen(
    onCategoryClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BssBgLight)
            .padding(16.dp)
    ) {
        Text(
            text = "Product Categories",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp
            ),
            color = BssTextDark
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Browse certified industrial & fire safety equipment by category",
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 13.sp,
                color = BssTextMuted
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(CATEGORY_ITEMS) { category ->
                CategoryCard(
                    categoryInfo = category,
                    onClick = { onCategoryClick(category.name) }
                )
            }
        }
    }
}
