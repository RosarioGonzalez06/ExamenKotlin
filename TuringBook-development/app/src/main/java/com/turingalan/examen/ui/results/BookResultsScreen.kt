package com.turingalan.examen.ui.results

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.turingalan.examen.data.model.Book

@Composable
fun BookResultsItem(
    title: String,
    author: String,
    editorial:String,
    bookId: Long,
    modifier: Modifier = Modifier,
    onNavigateToDetail: (Long) -> Unit,
    navController: NavHostController
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                enabled = true,
                onClick = { onNavigateToDetail(bookId)
                })
    ) {
        Row(
            modifier = modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge)
            Text(text = author, style = MaterialTheme.typography.bodyLarge)
            Text(text = editorial, style = MaterialTheme.typography.bodyLarge)
        }
    }
}


//@Composable
//fun BookResultsScreen(
//    viewModel: TaskListViewModel = hiltViewModel(),
//    onNavigateToDetail: (Long) -> Unit,
//    onNavigateToCreate: () -> Unit,
 //   modifier: Modifier,
 //   navController: NavHostController,
 //   onCancel: () -> Unit,
//) {
 //   val uiState by viewModel.uiState.collectAsState()
 //   val currentBackStackEntry = navController.currentBackStackEntry
  //  val savedStateHandle = currentBackStackEntry?.savedStateHandle


 //   when (uiState) {
  //      is BookUiState.Initial -> {}
  //      is BookUiState.Loading -> {
  //          Column(
//modifier = modifier.fillMaxSize(),
   //             verticalArrangement = Arrangement.Center,
   //             horizontalAlignment = Alignment.CenterHorizontally
   //         ) {
    //            CircularProgressIndicator()
     //       }
    //    }
   //     is BookUiState.Success -> {
    //        val books = (uiState as BookUiState.Success).books


           // Column(
            //    modifier = modifier.fillMaxSize()
            //) {

                //LazyColumn(
               //     modifier = modifier
                 //       .fillMaxSize()
               // ) {
                 //   items(books, key = { it.id }) { task ->
                 //       BookResultsItem(
                 //           title = book.title,
                  //          author = book.author,
                  //          editorial = book.editorial,
                  //          bookId = task.id,
                   //         onNavigateToDetail = onNavigateToDetail
                   //     )
                  //  }


                //}
                //Button(
                //    onClick = onCancel(),
                //    modifier = Modifier
                //        .padding(16.dp)
                //        .align(Alignment.CenterHorizontally)
               // ) {
               //     Text("Volver a la busqueda")
               // }

     //       }
     //   }
   // }
//}
