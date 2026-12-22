package com.shrey.otakit.ui.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.shrey.otakit.ui.m3e.LocalAmoledEnabled
import com.shrey.otakit.ui.m3e.PetalPageBackground
import com.shrey.otakit.ui.m3e.SpectraPredictiveBackContainer
import com.shrey.otakit.ui.screens.ArbCheckerScreen
import com.shrey.otakit.ui.screens.DeviceDetailScreen
import com.shrey.otakit.ui.screens.DevicesScreen
import com.shrey.otakit.ui.screens.DownloadsScreen
import com.shrey.otakit.ui.screens.HistoryScreen
import com.shrey.otakit.ui.screens.HomeScreen
import com.shrey.otakit.ui.screens.JsonInspectorScreen
import com.shrey.otakit.ui.screens.LinkResolverScreen
import com.shrey.otakit.ui.screens.ManualQueryScreen
import com.shrey.otakit.ui.screens.PartitionExtractorScreen
import com.shrey.otakit.ui.screens.SettingsScreen
import com.shrey.otakit.ui.screens.ToolsScreen
import com.shrey.otakit.ui.screens.WatchlistScreen
import com.shrey.otakit.ui.screens.WelcomeScreen

object Routes {
    const val WELCOME = "welcome"
    const val HOME = "home_update"
    const val DEVICES = "device_catalog"
    const val TOOLS = "ota_tools"
    const val SETTINGS = "settings"
    const val DEVICE_DETAIL = "device_detail/{deviceId}"
    const val MANUAL_QUERY = "manual_query"
    const val LINK_RESOLVER = "link_resolver"
    const val PARTITION_EXTRACTOR = "partition_extractor"
    const val ARB_CHECKER = "arb_checker"
    const val JSON_INSPECTOR = "json_inspector"
    const val WATCHLIST = "watchlist"
    const val DOWNLOADS = "downloads"
    const val HISTORY = "history"
}

private data class NavTab(val route: String, val label: String, val icon: ImageVector)

private val mainTabs = listOf(
    NavTab(Routes.HOME, "Home", Icons.Rounded.Home),
    NavTab(Routes.DEVICES, "Devices", Icons.Rounded.Devices),
    NavTab(Routes.TOOLS, "Tools", Icons.Rounded.Build),
    NavTab(Routes.SETTINGS, "Settings", Icons.Rounded.Settings),
)

@Composable
fun OtaKitApp(
    dynamicColor: Boolean = true,
    onDynamicColorChange: (Boolean) -> Unit = {},
    amoledDark: Boolean = false,
    onAmoledDarkChange: (Boolean) -> Unit = {},
) {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    var autoCheck by remember { mutableStateOf(true) }
    val showNavBar = currentRoute in mainTabs.map { it.route }

    Box(modifier = Modifier.fillMaxSize()) {
        PetalPageBackground(
            pageKey = currentRoute ?: Routes.HOME,
            modifier = Modifier.fillMaxSize(),
        )
        SpectraPredictiveBackContainer(
            canPop = !showNavBar,
            onBack = { navController.popBackStack() },
            modifier = Modifier.fillMaxSize(),
        ) {
            NavHost(
                navController = navController,
                startDestination = Routes.HOME,
                modifier = Modifier.fillMaxSize(),
                enterTransition = { fadeIn(tween(220)) + slideInHorizontally(tween(240)) { it / 12 } },
                exitTransition = { fadeOut(tween(180)) },
                popEnterTransition = { fadeIn(tween(220)) },
                popExitTransition = { fadeOut(tween(180)) + slideOutHorizontally(tween(220)) { it / 10 } },
            ) {
                composable(Routes.WELCOME) {
                    WelcomeScreen(
                        onGetStarted = {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.WELCOME) { inclusive = true }
                            }
                        },
                    )
                }
                composable(Routes.HOME) {
                    HomeScreen(
                        onOpenWatchlist = { navController.navigate(Routes.WATCHLIST) },
                        onOpenDownloads = { navController.navigate(Routes.DOWNLOADS) },
                        onOpenHistory = { navController.navigate(Routes.HISTORY) },
                        onOpenArbChecker = { navController.navigate(Routes.ARB_CHECKER) },
                    )
                }
                composable(Routes.DEVICES) {
                    DevicesScreen(
                        onOpenDevice = { id ->
                            navController.navigate("device_detail/$id")
                        },
                    )
                }
                composable(Routes.TOOLS) {
                    ToolsScreen(
                        onOpenManualQuery = { navController.navigate(Routes.MANUAL_QUERY) },
                        onOpenLinkResolver = { navController.navigate(Routes.LINK_RESOLVER) },
                        onOpenPartitionExtractor = { navController.navigate(Routes.PARTITION_EXTRACTOR) },
                        onOpenArbChecker = { navController.navigate(Routes.ARB_CHECKER) },
                        onOpenJsonInspector = { navController.navigate(Routes.JSON_INSPECTOR) },
                    )
                }
                composable(Routes.SETTINGS) {
                    SettingsScreen(
                        dynamicColor = dynamicColor,
                        onDynamicColorChange = onDynamicColorChange,
                        amoledDark = amoledDark,
                        onAmoledDarkChange = onAmoledDarkChange,
                        autoCheck = autoCheck,
                        onAutoCheckChange = { autoCheck = it },
                    )
                }
                composable(
                    route = Routes.DEVICE_DETAIL,
                    arguments = listOf(navArgument("deviceId") { type = NavType.StringType }),
                ) { entry ->
                    val id = entry.arguments?.getString("deviceId").orEmpty()
                    DeviceDetailScreen(
                        deviceId = id,
                        onBack = { navController.popBackStack() },
                    )
                }
                composable(Routes.MANUAL_QUERY) { ManualQueryScreen(onBack = { navController.popBackStack() }) }
                composable(Routes.LINK_RESOLVER) { LinkResolverScreen(onBack = { navController.popBackStack() }) }
                composable(Routes.PARTITION_EXTRACTOR) { PartitionExtractorScreen(onBack = { navController.popBackStack() }) }
                composable(Routes.ARB_CHECKER) { ArbCheckerScreen(onBack = { navController.popBackStack() }) }
                composable(Routes.JSON_INSPECTOR) { JsonInspectorScreen(onBack = { navController.popBackStack() }) }
                composable(Routes.WATCHLIST) { WatchlistScreen(onBack = { navController.popBackStack() }) }
                composable(Routes.DOWNLOADS) { DownloadsScreen(onBack = { navController.popBackStack() }) }
                composable(Routes.HISTORY) { HistoryScreen(onBack = { navController.popBackStack() }) }
            }
        }
        AnimatedVisibility(
            visible = showNavBar,
            enter = slideInVertically(tween(220)) { it } + fadeIn(tween(200)),
            exit = slideOutVertically(tween(180)) { it } + fadeOut(tween(160)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
        ) {
            SpectraPillNavBar(
                currentRoute = currentRoute,
                onSelect = { route ->
                    if (currentRoute != route) {
                        navController.navigate(route) {
                            popUpTo(Routes.HOME) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
            )
        }
    }
}

@Composable
private fun SpectraPillNavBar(
    currentRoute: String?,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    val amoled = LocalAmoledEnabled.current
    val pillBg = if (amoled) Color.Black else scheme.background

    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = scheme.primary,
        shadowElevation = 6.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            mainTabs.forEach { tab ->
                val selected = currentRoute == tab.route
                Row(
                    modifier = Modifier
                        .height(44.dp)
                        .clip(CircleShape)
                        .background(if (selected) pillBg else Color.Transparent)
                        .clickable { onSelect(tab.route) }
                        .padding(horizontal = if (selected) 16.dp else 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        imageVector = tab.icon,
                        contentDescription = tab.label,
                        tint = if (selected) scheme.primary else scheme.onPrimary,
                        modifier = Modifier.size(20.dp),
                    )
                    if (selected) {
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = scheme.primary,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}
