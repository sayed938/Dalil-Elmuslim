package com.sayed.samir.dalil.core.route

sealed class AppRoutes(val route: String) {
    object HomeScreen : AppRoutes("homeScreen")
    object ListeningSuraListScreen : AppRoutes("listeningSuraListScreen")
    object ListeningScreen : AppRoutes("listeningScreen")
    object MoshafListScreen : AppRoutes("moshafListScreen")
    object SuraReadingScreen : AppRoutes("suraReadingScreen")
    object AzkarMainScreen : AppRoutes("azkarMainScreen")
    object AzkarDetailsScreen : AppRoutes("azkarDetailsScreen")
    object HadithBooksScreen : AppRoutes("hadithBooksScreen")
    object HadithChaptersScreen : AppRoutes("hadithChaptersScreen")
    object HadithDetailsScreen : AppRoutes("hadithDetailsScreen")
}