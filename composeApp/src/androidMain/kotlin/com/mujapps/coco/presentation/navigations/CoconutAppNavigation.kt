package com.mujapps.coco.presentation.navigations

enum class CoconutAppNavigation {
    LaunchScreen,
    LoginScreen,
    HomeScreen,
    RegisterScreen;

    companion object Companion {
        fun fromRoute(route: String): CoconutAppNavigation = when (route.substringBefore("/")) {
            LaunchScreen.name -> LaunchScreen
            LoginScreen.name -> LoginScreen
            HomeScreen.name -> HomeScreen
            RegisterScreen.name -> RegisterScreen
            else -> {
                throw IllegalArgumentException("Route Exception")
            }
        }
    }
}