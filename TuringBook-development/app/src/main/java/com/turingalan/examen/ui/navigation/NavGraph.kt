package com.turingalan.examen.ui.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.turingalan.examen.destinations
import com.turingalan.examen.ui.detail.BookDetailScreen
//import com.turingalan.examen.ui.results.BookResultsScreen
import com.turingalan.examen.ui.search.BookSearchScreen
import com.turingalan.examen.ui.search.BookSearchViewModel

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun NavGraph() {
    val viewModel: BookSearchViewModel = hiltViewModel()
    val navController = rememberNavController()
    Scaffold(
        modifier = Modifier.fillMaxSize(),

        ) { innerPadding ->
        NavHost(navController= navController, startDestination = destinations.Search){
            val hostModifier= Modifier.consumeWindowInsets(innerPadding).padding(innerPadding)
            composable <destinations.Search>{
                BookSearchScreen(
                    modifier = hostModifier,
                    onNavigateToResults = {navController.navigate(destinations.Results)},
                    navController = navController
                )
            }
            composable <destinations.Detail>{
                BookDetailScreen(
                    modifier = hostModifier,
                    onCancel = {navController.popBackStack()},
                    navController = navController
                )
            }
            //composable <destinations.Results>{
           //     BookResultsScreen(
            //        modifier = hostModifier,
            //        onCancel = { navController.popBackStack() },
            //        navController= navController)
            //}
        }
    }
}