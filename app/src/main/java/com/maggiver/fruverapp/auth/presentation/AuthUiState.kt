package com.maggiver.fruverapp.auth.presentation

data class AuthUiState(
    val isFetchingArticles: Boolean = false,
    val isSignedIn: Boolean = false,
    val isPremium: Boolean = false,
    val newsItems: List<RegisterItemUiState> = listOf(),
    val userMessages: List<Message> = listOf()
)

data class RegisterItemUiState(
    val title: String,
    val body: String,
    val bookmarked: Boolean = false
)

data class Message(
    val type: String
)