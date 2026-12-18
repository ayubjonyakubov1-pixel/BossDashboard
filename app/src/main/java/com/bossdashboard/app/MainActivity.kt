package com.bossdashboard.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bossdashboard.app.ui.theme.BossDashboardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BossDashboardTheme { DashboardScreen() } }
    }
}

@Composable
private fun DashboardScreen() {
    var selectedPeriod by remember { mutableStateOf("Today") }
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.Dashboard, null) }, label = { Text(stringResource(R.string.home)) })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Inventory2, null) }, label = { Text(stringResource(R.string.stock)) })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.PointOfSale, null) }, label = { Text(stringResource(R.string.sales)) })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Assessment, null) }, label = { Text(stringResource(R.string.reports)) })
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text(stringResource(R.string.brand_title), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    Text(stringResource(R.string.business_overview), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                }
                IconButton(onClick = {}) { Icon(Icons.Default.NotificationsNone, contentDescription = "Notifications") }
            }
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                listOf(stringResource(R.string.today), stringResource(R.string.week), stringResource(R.string.month)).forEachIndexed { index, period ->
                    SegmentedButton(
                        selected = selectedPeriod == period,
                        onClick = { selectedPeriod = period },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = 3)
                    ) { Text(period) }
                }
            }
            Text(stringResource(R.string.key_indicators), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                KpiCard(stringResource(R.string.revenue), "12,500,000", "UZS", "+12.5%", Modifier.weight(1f))
                KpiCard(stringResource(R.string.expenses), "4,200,000", "UZS", "This period", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                KpiCard(stringResource(R.string.gross_profit), "3,850,000", "UZS", "Estimated", Modifier.weight(1f))
                KpiCard(stringResource(R.string.orders), "248", "orders", "+8.2%", Modifier.weight(1f))
            }
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(stringResource(R.string.business_alerts), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    AlertLine(Icons.Default.WarningAmber, stringResource(R.string.low_stock), stringResource(R.string.low_stock_detail))
                    HorizontalDivider()
                    AlertLine(Icons.Default.Payments, stringResource(R.string.overdue_payments), stringResource(R.string.overdue_detail))
                    HorizontalDivider()
                    AlertLine(Icons.Default.Inventory, stringResource(R.string.stock_review), stringResource(R.string.stock_review_detail))
                }
            }
            Text(stringResource(R.string.recent_activity), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            ElevatedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(stringResource(R.string.no_transactions), style = MaterialTheme.typography.bodyLarge)
                    Text(stringResource(R.string.add_products_hint), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Text(stringResource(R.string.demo_disclaimer), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun KpiCard(title: String, value: String, unit: String, trend: String, modifier: Modifier = Modifier) {
    ElevatedCard(modifier) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(unit, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(trend, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun AlertLine(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, detail: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
        Column {
            Text(title, fontWeight = FontWeight.Medium)
            Text(detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
