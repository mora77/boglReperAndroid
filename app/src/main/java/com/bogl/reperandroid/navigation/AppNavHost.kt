package com.bogl.reperandroid.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bogl.reperandroid.core.navigation.AppRoute
import com.bogl.reperandroid.core.navigation.navigateToHomeClearingLogin
import com.bogl.reperandroid.core.navigation.navigateToOnboarding
import com.bogl.reperandroid.core.navigation.navigateToPerformance
import com.bogl.reperandroid.core.navigation.navigateToRepertoire
import com.bogl.reperandroid.core.navigation.navigateToStatistics
import com.bogl.reperandroid.feature.auth.presentation.LoginRoute
import com.bogl.reperandroid.feature.home.presentation.HomeRoute
import com.bogl.reperandroid.feature.onboarding.presentation.OnboardingRoute
import com.bogl.reperandroid.feature.performance.presentation.PerformanceRoute
import com.bogl.reperandroid.feature.repertoire.presentation.RepertoireRoute
import com.bogl.reperandroid.feature.statistics.presentation.StatisticsRoute

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Login
    ) {
        composable<AppRoute.Login> {
            LoginRoute(
                onLoginSuccess = navController::navigateToHomeClearingLogin,
                onRegisterGroupClick = navController::navigateToOnboarding
            )
        }

        composable<AppRoute.Onboarding> {
            OnboardingRoute(
                onFinishClick = navController::navigateToHomeClearingLogin
            )
        }

        composable<AppRoute.Home> {
            HomeRoute(
                onRepertoireClick = navController::navigateToRepertoire,
                onStatisticsClick = navController::navigateToStatistics,
                onPerformanceClick = navController::navigateToPerformance
            )
        }

        composable<AppRoute.Repertoire> {
            RepertoireRoute(
                onBackClick = navController::popBackStack
            )
        }

        composable<AppRoute.Statistics> {
            StatisticsRoute(
                onBackClick = navController::popBackStack
            )
        }

        composable<AppRoute.Performance> {
            PerformanceRoute(
                onBackClick = navController::popBackStack
            )
        }
    }
}