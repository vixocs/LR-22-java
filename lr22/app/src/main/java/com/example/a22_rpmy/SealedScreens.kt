package com.example.a22_rpmy

sealed class SealedScreens(val route: String) {
    object Main: SealedScreens(route = "main")
    object Second: SealedScreens(route = "second")
}