package com.bogl.reperandroid.core.navigation

import kotlinx.serialization.Serializable

sealed interface AppRoute {

    @Serializable
    data object Login: AppRoute

    @Serializable
    data object Home : AppRoute

    @Serializable
    data object Repertoire : AppRoute

    @Serializable
    data object Onboarding : AppRoute

    @Serializable
    data object Statistics : AppRoute

    @Serializable
    data object Performance : AppRoute
}