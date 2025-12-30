package com.example.chesstracker.navigation

import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.serialization.Serializable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.chesstracker.data.Game
import com.example.chesstracker.ui.view.Game
import com.example.chesstracker.ui.view.SearchScreen
import com.example.chesstracker.ui.view.SpecificOpenings
import com.example.chesstracker.ui.viewmodel.SearchViewModel


object Routes {
    const val HOME = "home"
    const val OPENING_GAMES = "opening_games"
    const val GAME_VIEW = "game_view"


}


@Composable
fun NavHost(navController: NavHostController
){
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ){
        composable(Routes.HOME) {
            SearchScreen(navController)
        }
        composable("${Routes.OPENING_GAMES}/{mode}/{opening}/{username}") { backStackEntry ->
            val mode = backStackEntry.arguments!!.getString("mode")!!
            val opening = backStackEntry.arguments!!.getString("opening")!!
            val username = backStackEntry.arguments!!.getString("username")!!

            println(mode + opening)
            val viewModel: SearchViewModel = viewModel()
            viewModel.search(username)
            SpecificOpenings(
                navController = navController,
                viewModel = viewModel,
                mode = mode,
                opening = opening
            )
        }
        composable(
            "${Routes.GAME_VIEW}/{pgn}"
        ) { backStackEntry ->
            val pgn = backStackEntry.arguments?.getString("pgn") ?: ""

            Game(
                navController = navController,
                pgn = pgn
            )
        }
    }

}