package com.mujapps.coco.presentation.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun CocoAppNavigation() {

    val mNavController = rememberNavController()

    NavHost(mNavController, startDestination = CoconutAppNavigation.LaunchScreen.name) {
        composable(CoconutAppNavigation.LaunchScreen.name) {

        }

        composable(CoconutAppNavigation.LoginScreen.name) {

        }

        composable(CoconutAppNavigation.RegisterScreen.name) {

        }

        composable(CoconutAppNavigation.HomeScreen.name) {

        }
    }
}