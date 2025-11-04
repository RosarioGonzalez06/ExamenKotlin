package com.turingalan.examen.ui.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController


// TODO Implementar Composable(s) con pantalla de busqueda
@Composable
fun BookSearchScreen(
    modifier: Modifier = Modifier,
    onNavigateToResults: () -> Unit,
    navController: NavHostController
) {
    var text by remember { mutableStateOf("")
    }
    Card(
        modifier = modifier
            .fillMaxWidth()
    ) {

            Text(
                text="Turing Bookstore"
            )
            TextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Las cronicas de Narnia") },
                modifier = modifier.fillMaxWidth()
            )
            Text(
                text="Introduce tu búsqueda"
            )
            Button(
                onClick = onNavigateToResults,
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Text(text = "Buscar")
            }

        }
    }


