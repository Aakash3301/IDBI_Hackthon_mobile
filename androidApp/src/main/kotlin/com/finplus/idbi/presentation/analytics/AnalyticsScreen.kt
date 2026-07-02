package com.finplus.idbi.presentation.analytics

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.finplus.idbi.data.model.Transaction
import com.finplus.idbi.features.analytics.AnalyticsIntent
import com.finplus.idbi.features.analytics.AnalyticsState
import com.finplus.idbi.navigation.Screen
import com.finplus.idbi.presentation.AnalyticsViewModel
import com.finplus.idbi.presentation.components.FinPlusBottomBar
import com.finplus.idbi.presentation.dashboard.TransactionRow
import com.finplus.idbi.theme.FinPlusTheme
import org.koin.androidx.compose.koinViewModel

@Composable
fun AnalyticsScreen(
    navController: NavController,
    viewModel: AnalyticsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.dispatch(AnalyticsIntent.LoadAnalytics)
    }

    AnalyticsScreenContent(
        navController = navController,
        state = state,
        onFilterChange = { filter -> viewModel.dispatch(AnalyticsIntent.ChangeFilter(filter)) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreenContent(
    navController: NavController,
    state: AnalyticsState,
    onFilterChange: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Profile",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            "FinPulse AI",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Notifications */ }) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        bottomBar = {
            FinPlusBottomBar(navController = navController, currentRoute = Screen.Analytics.route)
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.surface)
        ) {
            if (state.isLoading && state.transactions.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.error != null) {
                Text(
                    text = state.error ?: "",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    item { Spacer(modifier = Modifier.height(4.dp)) }

                    item {
                        AnalyticsHeaderAndTabs(state.activeFilter, onFilterChange)
                    }

                    item {
                        AnalyticsInsightBanner()
                    }

                    item {
                        AnalyticsChartsSection()
                    }

                    item {
                        AnalyticsTopCategories()
                    }

                    // Existing transactions List (Optional, but kept for completeness from previous design if desired. Hide for exact match)
                    if (state.transactions.isNotEmpty()) {
                        item {
                            Text(
                                text = "Recent Analytics Transactions",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        
                        items(state.transactions.filter { it.type == "EXPENSE" }) { transaction ->
                            TransactionRow(transaction)
                        }
                    }

                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }
            }
        }
    }
}

@Composable
fun AnalyticsHeaderAndTabs(activeFilter: String, onFilterChange: (String) -> Unit) {
    Column {
        Text(
            text = "Spending Analytics",
            style = MaterialTheme.typography.headlineSmall, // headline-lg-mobile equivalent
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Custom Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceContainerLow, RoundedCornerShape(12.dp))
                .padding(4.dp)
        ) {
            listOf("Weekly", "Monthly", "Yearly").forEach { filter ->
                val isSelected = activeFilter == filter
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            if (isSelected) MaterialTheme.colorScheme.surface else Color.Transparent
                        )
                        .clickable { onFilterChange(filter) }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = filter,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun AnalyticsInsightBanner() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Outlined.Info,
                contentDescription = "Insights",
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(32.dp).padding(top = 2.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "AI Insight",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "You spent 28% more on shopping this month than your 3-month average.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
fun AnalyticsChartsSection() {
    // Desktop/Tablet would use a Row here, but we will stack them on mobile
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Pie Chart Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Monthly Breakdown",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.align(Alignment.Start)
                )
                Spacer(modifier = Modifier.height(24.dp))

                // Donut Chart
                Box(
                    modifier = Modifier.size(192.dp),
                    contentAlignment = Alignment.Center
                ) {
                    val primaryColor = MaterialTheme.colorScheme.primary
                    val inversePrimary = MaterialTheme.colorScheme.inversePrimary
                    val outlineVariant = MaterialTheme.colorScheme.outlineVariant
                    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant

                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 24.dp.toPx()
                        // Shopping: 45% (0 to 162 deg)
                        drawArc(
                            color = primaryColor,
                            startAngle = -90f,
                            sweepAngle = 162f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth)
                        )
                        // Food: 30% (162 to 270 deg)
                        drawArc(
                            color = inversePrimary,
                            startAngle = 72f,
                            sweepAngle = 108f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth)
                        )
                        // Bills: 15% (270 to 324 deg)
                        drawArc(
                            color = outlineVariant,
                            startAngle = 180f,
                            sweepAngle = 54f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth)
                        )
                        // Other: 10% (324 to 360 deg)
                        drawArc(
                            color = surfaceVariant,
                            startAngle = 234f,
                            sweepAngle = 36f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth)
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Total Spent",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "$4,250",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Legend
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LegendItem("Shopping", MaterialTheme.colorScheme.primary)
                    LegendItem("Food", MaterialTheme.colorScheme.inversePrimary)
                    LegendItem("Bills", MaterialTheme.colorScheme.outlineVariant)
                }
            }
        }

        // Bar Chart Card
        Card(
            modifier = Modifier.fillMaxWidth().height(300.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp)
            ) {
                Text(
                    text = "Weekly Trend",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.weight(1f))

                // Bars
                Row(
                    modifier = Modifier.fillMaxWidth().height(160.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    BarItem(height = 0.4f, label = "Mon", isHighlighted = false)
                    BarItem(height = 0.6f, label = "Tue", isHighlighted = false)
                    BarItem(height = 0.3f, label = "Wed", isHighlighted = false)
                    BarItem(height = 0.8f, label = "Thu", isHighlighted = true)
                    BarItem(height = 0.5f, label = "Fri", isHighlighted = false)
                }
            }
        }
    }
}

@Composable
fun AnalyticsTopCategories() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Top Categories",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(start = 8.dp, end = 8.dp, bottom = 12.dp)
            )

            TopCategoryRow(
                icon = Icons.Outlined.ShoppingCart,
                title = "Shopping",
                transactions = "24 Transactions",
                amount = "$1,912",
                percentage = "45%",
                iconBgColor = MaterialTheme.colorScheme.secondaryContainer,
                iconTintColor = MaterialTheme.colorScheme.onSecondaryContainer,
                percentageColor = MaterialTheme.colorScheme.error
            )
            Divider(color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.padding(horizontal = 8.dp))
            
            TopCategoryRow(
                icon = Icons.Outlined.Place,
                title = "Food & Dining",
                transactions = "18 Transactions",
                amount = "$1,275",
                percentage = "30%",
                iconBgColor = MaterialTheme.colorScheme.tertiaryContainer,
                iconTintColor = MaterialTheme.colorScheme.onTertiaryContainer,
                percentageColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Divider(color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.padding(horizontal = 8.dp))

            TopCategoryRow(
                icon = Icons.Outlined.DateRange,
                title = "Bills & Utilities",
                transactions = "5 Transactions",
                amount = "$637",
                percentage = "15%",
                iconBgColor = MaterialTheme.colorScheme.surfaceVariant,
                iconTintColor = MaterialTheme.colorScheme.onSurfaceVariant,
                percentageColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(
                onClick = { /* View All */ },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("View All Categories", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun LegendItem(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(8.dp).background(color, CircleShape))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun BarItem(height: Float, label: String, isHighlighted: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(40.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(height)
                .background(
                    if (isHighlighted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow,
                    RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                )
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Normal,
            color = if (isHighlighted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun TopCategoryRow(
    icon: ImageVector,
    title: String,
    transactions: String,
    amount: String,
    percentage: String,
    iconBgColor: Color,
    iconTintColor: Color,
    percentageColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(iconBgColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTintColor)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                Text(text = transactions, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(text = amount, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
            Text(text = percentage, style = MaterialTheme.typography.bodyMedium, color = percentageColor)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AnalyticsScreenPreview() {
    FinPlusTheme {
        AnalyticsScreenContent(
            navController = rememberNavController(),
            state = AnalyticsState(
                transactions = listOf(
                    Transaction("1", "Amazon", "Shopping", -120.0, "2023-10-27", "EXPENSE")
                )
            ),
            onFilterChange = {}
        )
    }
}
