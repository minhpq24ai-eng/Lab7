package com.example.lab7

data class Message(
    val text: String = "",
    val user: String = "Anonymous",
    val timestamp: Long = System.currentTimeMillis()
)
