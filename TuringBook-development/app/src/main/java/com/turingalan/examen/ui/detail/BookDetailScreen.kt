package com.turingalan.examen.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun BookDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: BookDetailViewModel = hiltViewModel(),
    onCancel: () -> Unit,
    navController: NavHostController

) {
    val uiState by viewModel.uiState.collectAsState()

    var text by remember {
        mutableStateOf("")
    }
    Card(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Row(
            modifier = modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = uiState.title,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = uiState.author,
                style = MaterialTheme.typography.headlineMedium
            )
        }
        Card(
            modifier = modifier
                .fillMaxWidth()
        ) {
            Row(
                modifier = modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = uiState.editorial,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = uiState.isbn,
                    style = MaterialTheme.typography.headlineMedium
                )
            }
            Card(
                modifier = modifier
                    .fillMaxWidth()
            ) {
                Row(
                    modifier = modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = uiState.publicationYear,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = uiState.editionYear,
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
                Button(onClick = onCancel) {
                    Text("Volver a resultado")
                }

            }


        }
    }
}