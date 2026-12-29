package com.sayed.samir.dalil.moslm

import androidx.media3.session.MediaController
import androidx.navigation.NavArgument
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.google.common.util.concurrent.ListenableFuture
import com.sayed.samir.dalil.azkar_feature.ui.AzkarDetailsScreen
import com.sayed.samir.dalil.azkar_feature.ui.AzkarMainScreen
import com.sayed.samir.dalil.core.route.AppRoutes
import com.sayed.samir.dalil.feature_hadith.ui.HadithBooksScreen
import com.sayed.samir.dalil.feature_hadith.ui.HadithChapterCustom
import com.sayed.samir.dalil.feature_hadith.ui.HadithChapterScreen
import com.sayed.samir.dalil.feature_hadith.ui.HadithDetailsScreen
import com.sayed.samir.dalil.feature_home.HomeScreen
import com.sayed.samir.dalil.feature_listening.ui.ListeningScreen
import com.sayed.samir.dalil.feature_listening.ui.ListeningSuraListScreen
import com.sayed.samir.dalil.feature_moshaf.ui.MoshafListScreen
import com.sayed.samir.dalil.feature_moshaf.ui.SuraReadingScreen


fun NavGraphBuilder.appNavigationGraph(
    navController: NavController,
    media: ListenableFuture<MediaController>
) {

    composable(
        AppRoutes.HomeScreen.route
    ) {
        HomeScreen(navController)
    }
    composable(
        AppRoutes.ListeningSuraListScreen.route
    ) {
        ListeningSuraListScreen(navController, media)
    }
    composable(
        route = AppRoutes.ListeningScreen.route + "/{suraNum}/{readerName}/{server}",
        arguments = listOf(
            navArgument("suraNum") {
                type = NavType.IntType
            },
            navArgument("readerName") {
                type = NavType.StringType
            }, navArgument("server") {
                type = NavType.StringType
            }
        )
    ) {
        ListeningScreen(navController, media)
    }
    composable(
        AppRoutes.MoshafListScreen.route
    ) {
        MoshafListScreen(navController)
    }
    composable(
        route = AppRoutes.SuraReadingScreen.route + "/{suraReadNum}",
        arguments = listOf(navArgument("suraReadNum") {
            type =
                NavType.IntType
        })
    ) {
        SuraReadingScreen(navController)
    }
    composable(
        AppRoutes.AzkarMainScreen.route
    ) {
        AzkarMainScreen(navController)
    }
    composable(
        AppRoutes.AzkarDetailsScreen.route + "/{zekrType}",
        arguments = listOf(navArgument("zekrType") {
            type = NavType.IntType
        })
    ) {
        AzkarDetailsScreen(navController)
    }
    composable(
        AppRoutes.HadithBooksScreen.route
    ) {
        HadithBooksScreen(navController)
    }
    composable(
        route = AppRoutes.HadithChaptersScreen.route + "/{bookNum}",
        arguments = listOf(
            navArgument("bookNum") { type = NavType.IntType })
    ) {
        HadithChapterScreen(navController)
    }
    composable(
        route = AppRoutes.HadithDetailsScreen.route + "/{chapterName}/{chapterId}/{bookSlug}",
        arguments = listOf(
            navArgument("chapterName") { type = NavType.StringType },
            navArgument("chapterId") {type = NavType.IntType},
            navArgument("bookSlug") {type = NavType.StringType})
    ) {
        HadithDetailsScreen(navController)
    }

}
