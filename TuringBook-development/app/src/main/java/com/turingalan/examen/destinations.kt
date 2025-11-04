package com.turingalan.examen

import kotlinx.serialization.Serializable
@Serializable
sealed class destinations (val route: String) {
    @Serializable
    object Search: destinations("BookSearchScreen")
    @Serializable
    object Results: destinations("BookResultsScreen")
    @Serializable
    data class Detail (val id:Long): destinations("BookDetailScreen/$id")
}