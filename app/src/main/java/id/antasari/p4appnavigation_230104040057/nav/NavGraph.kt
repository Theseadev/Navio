package id.antasari.p4appnavigation_230104040057.nav

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import androidx.navigation.navArgument
import id.antasari.p4appnavigation_230104040057.R
import id.antasari.p4appnavigation_230104040057.screens.*
import java.net.URLDecoder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val nav = rememberNavController()

    // 🌙 State untuk dark mode
    var isDarkMode by remember { mutableStateOf(false) }

    // 🎨 Skema warna biru muda (light) dan biru tua (dark)
    val lightColors = lightColorScheme(
        primary = Color(0xFF2196F3),    // Biru muda
        onPrimary = Color.White,
        secondary = Color(0xFF03A9F4),
        background = Color(0xFFF5F5F5), // Latar belakang terang
        surface = Color(0xFFCCCCCC),    // <<-- CARD abu-abu lebih gelap
        onSurface = Color(0xFF000000)
    )

    val darkColors = darkColorScheme(
        primary = Color(0xFF0D47A1),    // Biru tua
        onPrimary = Color.White,
        secondary = Color(0xFF1976D2),
        background = Color(0xFF121212),
        surface = Color(0xFF1E1E1E),
        onSurface = Color.White
    )

    // 🌈 Terapkan tema sesuai mode
    MaterialTheme(
        colorScheme = if (isDarkMode) darkColors else lightColors
    ) {
        Scaffold(
            topBar = {
                TopBar(
                    nav = nav,
                    canNavigateBack = nav.previousBackStackEntry != null,
                    onBack = { nav.popBackStack() },
                    isDarkMode = isDarkMode,
                    onToggleTheme = { isDarkMode = !isDarkMode }
                )
            }
        ) { padding ->
            NavHost(
                modifier = Modifier.padding(padding),
                navController = nav,
                startDestination = Route.Home.path
            ) {
                // 🏠 Home
                composable(Route.Home.path) { HomeScreen(nav) }

                // 🔹 Activity A → Activity B
                composable(Route.ActivityA.path) {
                    ActivityAScreen(onOpen = { nav.navigate(Route.ActivityB.path) })
                }
                composable(Route.ActivityB.path) { ActivityBScreen() }

                // 🔹 Activity C → Activity D
                composable(Route.ActivityC.path) {
                    ActivityCScreen(
                        onSend = { name, nim ->
                            nav.navigate(Route.ActivityD.make(name, nim))
                        }
                    )
                }
                composable(
                    route = Route.ActivityD.path,
                    arguments = listOf(
                        navArgument("name") { type = NavType.StringType },
                        navArgument("studentId") { type = NavType.StringType }
                    )
                ) { backStack ->
                    val name = URLDecoder.decode(backStack.arguments?.getString("name") ?: "", "utf-8")
                    val nim = URLDecoder.decode(backStack.arguments?.getString("studentId") ?: "", "utf-8")
                    ActivityDScreen(name = name, nim = nim, onResend = { nav.popBackStack() })
                }

                // 🔹 Step navigation
                composable(Route.Step1.path) {
                    StepScreen(
                        step = 1,
                        onNext = { nav.navigate(Route.Step2.path) },
                        onClearToHome = {
                            nav.navigate(Route.Home.path) {
                                popUpTo(Route.Home.path) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    )
                }
                composable(Route.Step2.path) {
                    StepScreen(
                        step = 2,
                        onNext = { nav.navigate(Route.Step3.path) },
                        onClearToHome = {
                            nav.navigate(Route.Home.path) {
                                popUpTo(Route.Home.path) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    )
                }
                composable(Route.Step3.path) {
                    StepScreen(
                        step = 3,
                        onNext = null,
                        onClearToHome = {
                            nav.navigate(Route.Home.path) {
                                popUpTo(Route.Home.path) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    )
                }

                // 🧩 HUB (Nested Graph)
                navigation(startDestination = Route.HubDashboard.path, route = Route.Hub.path) {
                    composable(Route.HubDashboard.path) { HubScreen(nav, HubTab.Dashboard) }
                    composable(Route.HubMessages.path) { HubScreen(nav, HubTab.Messages) }
                    composable(Route.HubProfile.path) { HubScreen(nav, HubTab.Profile) }
                    composable(
                        route = Route.HubMsgDetail.path,
                        arguments = listOf(navArgument("id") { type = NavType.StringType })
                    ) { backStack ->
                        val id = backStack.arguments?.getString("id").orEmpty()
                        MessageDetailScreen(id = id, onBack = { nav.popBackStack() })
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBar(
    nav: NavHostController,
    canNavigateBack: Boolean,
    onBack: () -> Unit,
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit
) {
    val routeNow = nav.currentBackStackEntryAsState().value?.destination?.route.orEmpty()
    val isHome = routeNow == Route.Home.path

    TopAppBar(
        title = {
            if (isHome) {
                // Logo + teks "Navio"
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(R.drawable.ic_navio),
                        contentDescription = "Navio",
                        tint = Color.White
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.app_name),
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            } else {
                Text(
                    text = currentTitle(nav),
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            }
        },
        actions = {
            // 🌞 / 🌙 tombol toggle tema
            IconButton(onClick = onToggleTheme) {
                Icon(
                    painter = painterResource(
                        if (isDarkMode) R.drawable.ic_moon else R.drawable.ic_sun
                    ),
                    contentDescription = if (isDarkMode) "Dark Mode" else "Light Mode",
                    tint = Color.White
                )
            }
        }
    )
}

@Composable
private fun currentTitle(nav: NavHostController): String {
    val route = nav.currentBackStackEntryAsState().value?.destination?.route ?: ""
    return when {
        route.startsWith("hub/messages/detail") -> "Message Detail"
        route.startsWith("hub/messages") -> "Messages Fragment"
        route.startsWith("hub/profile") -> "Profile Fragment"
        route.startsWith("hub/dashboard") -> "Dashboard Fragment"
        route.startsWith("hub") -> "Activity + Fragment Hub"
        route.startsWith("activity_d") -> "Activity D - Data Display"
        route == Route.ActivityC.path -> "Activity C - Send Data"
        route == Route.ActivityA.path -> "Activity A"
        route == Route.ActivityB.path -> "Launched by Intent"
        route == Route.Step1.path -> "Step 1 of 3"
        route == Route.Step2.path -> "Step 2 of 3"
        route == Route.Step3.path -> "Step 3 of 3"
        else -> "Navio"
    }
}
