package id.antasari.p4appnavigation_230104040057.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Chat
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import id.antasari.p4appnavigation_230104040057.nav.Route

/* -------------------- Tabs Enum -------------------- */
sealed class HubTab(val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    data object Dashboard : HubTab("Dashboard", Icons.Outlined.Dashboard)
    data object Messages : HubTab("Messages", Icons.Outlined.Chat)
    data object Profile : HubTab("Profile", Icons.Outlined.AccountCircle)
}

/* -------------------- HubScreen -------------------- */
@Composable
fun HubScreen(nav: NavHostController, tab: HubTab) {
    val selected = tab

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selected is HubTab.Dashboard,
                    onClick = {
                        nav.navigate(Route.HubDashboard.path) {
                            popUpTo(Route.Hub.path) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(HubTab.Dashboard.icon, null) },
                    label = { Text(HubTab.Dashboard.label) }
                )

                NavigationBarItem(
                    selected = selected is HubTab.Messages,
                    onClick = {
                        nav.navigate(Route.HubMessages.path) {
                            popUpTo(Route.Hub.path) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(HubTab.Messages.icon, null) },
                    label = { Text(HubTab.Messages.label) }
                )

                NavigationBarItem(
                    selected = selected is HubTab.Profile,
                    onClick = {
                        nav.navigate(Route.HubProfile.path) {
                            popUpTo(Route.Hub.path) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(HubTab.Profile.icon, null) },
                    label = { Text(HubTab.Profile.label) }
                )
            }
        }
    ) { padding ->
        when (tab) {
            is HubTab.Dashboard -> DashboardTab(Modifier.padding(padding))
            is HubTab.Messages -> MessagesTab(Modifier.padding(padding)) { mid ->
                nav.navigate(Route.HubMsgDetail.of(mid))
            }
            is HubTab.Profile -> ProfileTab(Modifier.padding(padding))
        }
    }
}

/* -------------------- Dashboard Tab -------------------- */
@Composable
private fun DashboardTab(mod: Modifier = Modifier) {
    Column(
        mod.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Dashboard Fragment", style = MaterialTheme.typography.titleMedium)
        Card {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Welcome!", fontWeight = FontWeight.SemiBold)
                Text(
                    "This screen represents a dashboard within one Activity, aggregating key metrics, navigation shortcuts, and recent updates, enabling quick access to core features without switching contexts or launching additional activities."
                )
                Text(
                    "Layar ini merepresentasikan dasbor dalam satu Activity, yang menggabungkan metrik utama, pintasan navigasi, dan pembaruan terbaru, sehingga memungkinkan akses cepat ke fitur inti tanpa beralih konteks atau meluncurkan Activity lain."
                )
            }
        }
    }
}

/* -------------------- Messages Tab -------------------- */
@Composable
private fun MessagesTab(mod: Modifier = Modifier, onOpenDetail: (String) -> Unit) {
    Column(
        mod.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Messages Fragment", style = MaterialTheme.typography.titleMedium)

        // item 1
        ElevatedCard(Modifier.fillMaxWidth().clickable { onOpenDetail("1") }) {
            ListItem(
                leadingContent = { Icon(Icons.Outlined.Chat, null) },
                headlineContent = { Text("Android System") },
                supportingContent = { Text("Welcome to Navigation Lab! Tap to open message details.") },
                trailingContent = { Text("2m") }
            )
        }

        // item 2
        ElevatedCard(Modifier.fillMaxWidth().clickable { onOpenDetail("2") }) {
            ListItem(
                leadingContent = { Icon(Icons.Outlined.Chat, null) },
                headlineContent = { Text("Compose Tips") },
                supportingContent = { Text("Use Scaffold with TopAppBar and NavigationBar for app structure.") },
                trailingContent = { Text("1h") }
            )
        }
    }
}

/* -------------------- Message Detail Screen -------------------- */
@Composable
fun MessageDetailScreen(id: String, onBack: () -> Unit, mod: Modifier = Modifier) {
    val content = when (id) {
        "1" -> "System: Device setup completed successfully."
        "2" -> "Tips: Use Scaffold + TopAppBar + NavigationBar for clean layouts."
        else -> "Unknown message #$id"
    }

    Column(
        mod.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Message Detail", style = MaterialTheme.typography.titleMedium)
        Card {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(content)
                OutlinedButton(onClick = onBack, modifier = Modifier.align(Alignment.End)) {
                    Text("Back")
                }
            }
        }
    }
}

/* -------------------- Profile Tab -------------------- */
@Composable
private fun ProfileTab(mod: Modifier = Modifier) {
    Column(
        mod.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Profile Fragment", style = MaterialTheme.typography.titleMedium)

        Card {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ElevatedCard {
                    ListItem(
                        leadingContent = { Icon(Icons.Outlined.AccountCircle, null) },
                        headlineContent = { Text("Muhammad Fahrul Bahri") },
                        supportingContent = { Text("Android Navigation Student") }
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AssistChip(onClick = {}, label = { Text("Demos Completed") })
                    AssistChip(onClick = {}, label = { Text("4/4") })
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AssistChip(onClick = {}, label = { Text("Current Level") })
                    AssistChip(onClick = {}, label = { Text("Intermediate") })
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AssistChip(onClick = {}, label = { Text("Programming") })
                    AssistChip(onClick = {}, label = { Text("80%") })
                }
            }
        }
    }
}

/* ------- Util kecil ------- */
@Composable
private fun InfoCard(title: String, bullets: List<String>) {
    Card {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            bullets.forEach { Text("- $it") }
        }
    }
}
