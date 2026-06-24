package com.bogl.reperandroid.core.navigation

import androidx.navigation.NavController

fun NavController.navigateToHomeClearingLogin() {
    navigate(AppRoute.Home) {
        popUpTo<AppRoute.Login> {
            inclusive = true
        }
    }
}

fun NavController.navigateToOnboarding() {
    navigate(AppRoute.Onboarding)
}

fun NavController.navigateToRepertoire() {
    navigate(AppRoute.Repertoire)
}

fun NavController.navigateToStatistics() {
    navigate(AppRoute.Statistics)
}

fun NavController.navigateToPerformance() {
    navigate(AppRoute.Performance)
}