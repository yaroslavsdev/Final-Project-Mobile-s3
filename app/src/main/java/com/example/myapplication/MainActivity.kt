package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.ui.screens.CommonViewModel
import com.example.myapplication.ui.screens.editSet.EditSetScreen
import com.example.myapplication.ui.screens.main.MainScreen
import com.example.myapplication.ui.screens.showResult.ShowResultScreen
import com.example.myapplication.ui.theme.BackgroundColor
import com.example.myapplication.ui.theme.MyApplicationTheme

sealed class Routes(val route: String) {
    object Main : Routes("main")
    object Edit : Routes("edit")
    object ShowResult : Routes("showResult")
}

@Composable
fun MainApplication() {
    val navController = rememberNavController()
    val commonViewModel: CommonViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.Main.route
    ) {
        composable(Routes.Main.route) {
            MainScreen(
                onItemClicked = { id ->
                    navController.navigate(Routes.Edit.route + "/$id")
                },
                onCreateClicked = {
                    commonViewModel.createNewSet { newId ->
                        navController.navigate(Routes.Edit.route + "/$newId")
                    }
                },
                viewModel = commonViewModel
            )
        }

        composable(
            Routes.Edit.route + "/{cardId}",
            arguments = listOf(navArgument("cardId") { type = NavType.IntType })
        ) { stackEntry ->
            val cardId = stackEntry.arguments?.getInt("cardId") ?: 0
            EditSetScreen(
                cardId = cardId,
                onBackClicked = { navController.popBackStack() },
                onRandomClicked = { navController.navigate(Routes.ShowResult.route + "/$cardId") },
                viewModel = commonViewModel
            )
        }

        composable(
            Routes.ShowResult.route + "/{cardId}",
            arguments = listOf(navArgument("cardId") { type = NavType.IntType })
        ) { stackEntry ->
            val cardId = stackEntry.arguments?.getInt("cardId") ?: 0
            ShowResultScreen(
                cardId = cardId,
                onBackToList = {
                    navController.popBackStack(Routes.Main.route, inclusive = false)
                },
                viewModel = commonViewModel
            )
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = BackgroundColor) {
                    MainApplication()
                }
            }
        }
    }
}