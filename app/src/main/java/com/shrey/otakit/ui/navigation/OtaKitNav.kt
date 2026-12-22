package com.shrey.otakit.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.shrey.otakit.ui.m3e.PetalPageBackground
import com.shrey.otakit.ui.m3e.SpectraFloatingNavBar
import com.shrey.otakit.ui.screens.DeviceDetailScreen
import com.shrey.otakit.ui.screens.DevicesScreen
import com.shrey.otakit.ui.screens.HomeScreen
import com.shrey.otakit.ui.screens.SettingsScreen
import com.shrey.otakit.ui.screens.ToolsScreen
import com.shrey.otakit.ui.screens.WelcomeScreen

object Routes {
    const val WELCOME = "welcome"
    const val HOME = "home_update"
    const val DEVICES = "device_catalog"
    const val TOOLS = "ota_tools"
    const val SETTINGS = "settings"
    const val DEVICE_DETAIL = "device_detail/{deviceId}"
}

@Composable
fun OtaKitApp() {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    var dynamicColor by remember { mutableStateOf(true) }
    var amoledDark by remember { mutableStateOf(false) }
    var autoCheck by remember { mutableStateOf(true) }

    val showNavBar = currentRoute in setOf(Routes.HOME, Routes.DEVICES, Routes.TOOLS, Routes.SETTINGS)

    Box(modifier = Modifier.fillMaxSize()) {
        PetalPageBackground(
            pageKey = currentRoute ?: Routes.HOME,
            modifier = Modifier.fillMaxSize(),
        )
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.fillMaxSize(),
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
                HomeScreen()
            }
            composable(Routes.DEVICES) {
                DevicesScreen(
                    onOpenDevice = { id ->
                        navController.navigate("device_detail/$id")
                    },
                )
            }
            composable(Routes.TOOLS) {
                ToolsScreen()
            }
            composable(Routes.SETTINGS) {
                SettingsScreen(
                    dynamicColor = dynamicColor,
                    onDynamicColorChange = { dynamicColor = it },
                    amoledDark = amoledDark,
                    onAmoledDarkChange = { amoledDark = it },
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
        }
        if (showNavBar) {
            SpectraFloatingNavBar(
                currentRoute = currentRoute,
                detailTitle = null,
                searchActive = false,
                showLabels = true,
                onNavigateHome = { navController.navigate(Routes.HOME) { launchSingleTop = true } },
                onNavigateFlows = { navController.navigate(Routes.DEVICES) { launchSingleTop = true } },
                onNavigateProfiles = { navController.navigate(Routes.TOOLS) { launchSingleTop = true } },
                onNavigateNotifications = { navController.navigate(Routes.SETTINGS) { launchSingleTop = true } },
                onNavigateSettings = { navController.navigate(Routes.SETTINGS) { launchSingleTop = true } },
                onBack = { navController.popBackStack() },
                onSearch = { navController.navigate(Routes.DEVICES) { launchSingleTop = true } },
                onAi = { navController.navigate(Routes.TOOLS) { launchSingleTop = true } },
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }
    }
}
